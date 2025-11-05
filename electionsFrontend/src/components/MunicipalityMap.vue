<template>
  <div>
    <div ref="chartContainer" style="height: 700px"></div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import * as Highcharts from 'highcharts'
import  "highcharts/modules/map"

// Initialize the map module
// MapModule(Highcharts)/



Highcharts.setOptions({
  lang: {
    // Ensure valid number formatting
    numericSymbols: null,  // optional: disables "k", "M", etc.
    decimalPoint: '.',
    thousandsSep: ',',
    // Optional: force a specific locale for formatting numbers
    // Highcharts will fall back to the browser locale if not provided
  }
})

export default defineComponent({
  setup() {
    const chartContainer = ref<HTMLDivElement | null>(null)

    onMounted(async () => {
      if (!chartContainer.value) return

      // fetch the GeoJSON dynamically
      const response = await fetch(new URL('../assets/townships.geojson', import.meta.url))
      const mapData = await response.json()
      mapData.features.forEach(f => f.id = f.properties.code)
      const allData = mapData.features.map(feature => ({
        code: feature.properties.code,        // must match your joinBy key
        value: Math.floor(Math.random() * 100) // or real data for each municipality
      }))

      Highcharts.mapChart(chartContainer.value, {
        chart: { map: mapData },
        title: { text: 'Municipalities of the Netherlands' },
        mapNavigation: { enabled: true },
        // colorAxis: { min: 0 },
        series: [
          {
            name: 'Municipalities',
            mapData,

            // joinBy: 'id',
            // allAreas: true,
            // data: [
            //   { code: '0106', value: '1' }  // your “Assen” feature code
            // ],
            joinBy: ['code', 'code'],
            allAreas: true,
            data: allData,
            borderColor: '#333',
            color: '#e0e0e0',
            states: {
              hover: {
                color: '#a4edba',
                borderColor: 'gray',
                brightness: 0.1,
              },
            },
            dataLabels: {
              enabled: false,
              format: '{point.properties.name}',
},
              tooltip: {
                pointFormat: '{point.properties.name}: test'
              }
          }
        ]
      })
    })
  // console.log(module:"../highcharts")
    return { chartContainer }
  }
})
</script>
