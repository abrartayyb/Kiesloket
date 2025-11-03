<template>
  <div>
    <div ref="chartContainer" style="height: 700px;"></div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import * as Highcharts from 'highcharts'
import  "highcharts/modules/map"

// Initialize the map module
// MapModule(Highcharts)/

export default defineComponent({
  setup() {
    const chartContainer = ref<HTMLDivElement | null>(null)

    onMounted(async () => {
      if (!chartContainer.value) return

      // fetch the GeoJSON dynamically
      const response = await fetch(new URL('../assets/townships.geojson', import.meta.url))
      const mapData = await response.json()

      Highcharts.mapChart(chartContainer.value, {
        chart: { map: mapData },
        title: { text: 'Municipalities of the Netherlands' },
        mapNavigation: { enabled: true },
        colorAxis: { min: 0 },
        series: [
          {
            name: 'Municipalities',
            data: [], // you can later bind data by code
            joinBy: ['code', 'code'], // mapData property 'code' matches data 'code'
            dataLabels: {
              enabled: true,
              format: '{point.properties.name}',
            }
          }
        ]
      })
    })

    return { chartContainer }
  }
})
</script>
