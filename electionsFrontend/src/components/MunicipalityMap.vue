<template>
  <div>
    <div ref="chartContainer" style="height: 700px"></div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import * as Highcharts from 'highcharts'
import MapModule from 'highcharts/modules/map'
import { getMunicipalityMapDetails } from '@/service/municipalityMapService'


// MapModule(Highcharts) // initialize map module
Highcharts.setOptions({
  lang: {
    numericSymbols: null,
    decimalPoint: '.',
    thousandsSep: ',',
    locale: 'nl-NL'
  }
})

export default defineComponent({
  setup() {
    const chartContainer = ref<HTMLDivElement | null>(null)

    onMounted(async () => {
      if (!chartContainer.value) return

      // fetch GeoJSON
      const response = await fetch(new URL('../assets/townships.geojson', import.meta.url))
      const mapData = await response.json()
      mapData.features.forEach(f => f.id = f.properties.code)
      const backendData: MunicipalityMap[] | null = await getMunicipalityMapDetails()
      if (!backendData) return

// Define colors for parties
      const partyColors: Record<string, string> = {
        'VVD': '#1f77b4',
        'CDA': '#ff7f0e',
        'PvdA': '#2ca02c',
        'D66': '#d62728',
        // add more parties as needed
      }

// Map backend data to Highcharts format
      const allData = mapData.features.map(feature => {
        const municipality = backendData.find(m => m.code === feature.properties.code)
        const biggestParty = municipality?.biggestParty || 'Unknown'
        const votes = municipality?.votes || 0

        return {
          code: feature.properties.code,
          name: feature.properties.name,
          biggestParty,
          value: votes,
          color: partyColors[biggestParty] || '#ccc'
        }
      })


      Highcharts.mapChart(chartContainer.value, {
        chart: { map: mapData },
        title: { text: 'Municipalities of the Netherlands' },
        mapNavigation: { enabled: true },
        legend: {
          title: {text: 'Biggest Party'},
          layout: 'vertical',
          align: 'right',
          verticalAlign: 'middle'
        },
        series: [
          {
            name: 'Municipalities',
            mapData,
            joinBy: ['code', 'code'],
            allAreas: true,
            data: allData,
            borderColor: '#333',
            states: {
              hover: { brightness: 0.1, borderColor: 'gray' },
            },
            dataLabels: { enabled: false },
            tooltip: {
              pointFormatter: function () {
                return `<b>${this.name}</b><br>` +
                  `Biggest party: ${this.biggestParty}<br>` +
                  `Votes: ${this.value}`
              }
            }
          }
        ]
      })
    })

    return { chartContainer }
  }
})
</script>
