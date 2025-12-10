<template>
  <div>
    <div ref="chartContainer" style="height: 700px"></div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import * as Highcharts from 'highcharts'
import {  type Feature } from "geojson";

import  MapModule  from 'highcharts/modules/map'
import {
  getMunicipalityMapDetails,
  type MunicipalityMapService,
} from '@/service/municipalityMapService'
import MunicipalityMap from '@/components/MunicipalityMap.vue'

// MapModule(Highcharts) // initialize map module
Highcharts.setOptions({
  myCustomOption: undefined,
  lang: {
    numericSymbols: undefined,
    decimalPoint: '.',
    thousandsSep: ',',
    locale: 'nl-NL',
  },
})

export default defineComponent({
  setup() {
    const chartContainer = ref<HTMLDivElement | null>(null)

    onMounted(async () => {
      if (!chartContainer.value) return

      // fetch GeoJSON
      const response = await fetch(new URL('../assets/townships.geojson', import.meta.url))
      const mapData = await response.json()
      mapData.features.forEach((f: Feature) => {

        if (!f.properties) return;

        f.id = f.properties.code;

      });

      const backendData: MunicipalityMapService[] | null = await getMunicipalityMapDetails()
      if (!backendData) return

      const partyList = ['VVD', 'NSC', 'GL/PvdA', 'PVV (Partij voor de Vrijheid)', 'SGP']
      const partyColors: Record<string, string> = {
        VVD: '#e8c825',
        NSC: '#ff7f0e',
        'GL/PvdA': '#2ca02c',
        'PVV (Partij voor de Vrijheid)': '#d62728',
        SGP: '#931aa8',
      }

      const partyIndex: Record<string, number> = {}
      partyList.forEach((p, i) => (partyIndex[p] = i + 1))

      const allData = mapData.features.map((feature: Feature) => {
        const municipality = backendData.find((m) => m.code === feature.properties.code)
        const biggestParty = municipality?.biggestParty || 'Unknown'
        const votes = municipality?.votes || 0
        return {
          code: feature.properties?.code,
          name: feature.properties?.name,
          biggestParty,
          value: partyIndex[biggestParty] || 0,
          votes,
        }
      })

      Highcharts.mapChart(chartContainer.value, {
        chart: { map: mapData },
        title: { text: 'Gemeenten van Nederland' },
        mapNavigation: { enabled: true },
        colorAxis: {
          dataClasses: partyList.map((p) => ({
            from: partyIndex[p],
            to: partyIndex[p],
            color: partyColors[p],
            name: p,
          })),
        },
        series: [
          {
            name: 'Gemeente',
            mapData,
            joinBy: ['code', 'code'],
            allAreas: true,
            data: allData,
            color: '#0058A8',
            borderColor: '#233',
            states: { hover: { brightness: 0.1 } },
            dataLabels: { enabled: false },
            tooltip: {
              pointFormatter: function () {
                return (
                  `<b>${this.name}</b><br>` +
                  `Grootste partij: ${this.biggestParty}<br>` +
                  `Stemmen: ${this.votes}`
                )
              },
            },
          },
        ],
      })
    })

    return { chartContainer }
  },
})
</script>
