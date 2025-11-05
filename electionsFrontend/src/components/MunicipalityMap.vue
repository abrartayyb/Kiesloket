<template>
  <div>
    <div ref="chartContainer" style="height: 700px"></div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import * as Highcharts from 'highcharts'
import MapModule from 'highcharts/modules/map'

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

      // Dummy parties
      const parties = ['Party A', 'Party B', 'Party C', 'Party D']
      const partyColors: Record<string, string> = {
        'Party A': '#1f77b4',
        'Party B': '#ff7f0e',
        'Party C': '#2ca02c',
        'Party D': '#d62728',
      }

      // Generate dummy dataset
      const allData = mapData.features.map(feature => {
        const biggestParty = parties[Math.floor(Math.random() * parties.length)]
        const votes = Math.floor(Math.random() * 50000) + 1000
        return {
          code: feature.properties.code,
          name: feature.properties.name,
          biggestParty,
          value: votes,
          color: partyColors[biggestParty]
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
