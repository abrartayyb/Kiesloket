<script setup lang="ts">
import { computed } from 'vue'
import { Bar } from 'vue-chartjs'
import {
  Chart as ChartJS,
  BarElement,
  CategoryScale,
  LinearScale,
  Tooltip,
  Legend,
  type ChartData,
  type ChartOptions
} from 'chart.js'
import type { PartyResultDto } from '@/dto/response/partyResultDto'

ChartJS.register(BarElement, CategoryScale, LinearScale, Tooltip, Legend)

const props = defineProps<{
  data: PartyResultDto[]
  title?: string
  horizontal?: boolean
  showPercentages?: boolean
}>()

const chartData = computed<ChartData<'bar'>>(() => {
  const sortedData = [...props.data].sort((a, b) => b.totalPartyVotes - a.totalPartyVotes)
  
  return {
    labels: sortedData.map(party => party.partyName),
    datasets: [
      {
        label: props.showPercentages ? 'Vote Percentage (%)' : 'Total Votes',
        data: sortedData.map(party => 
          props.showPercentages ? party.votePercentage : party.totalPartyVotes
        ),
        backgroundColor: '#0058A8',
        borderColor: '#003d73',
        borderWidth: 1,
        borderRadius: 4
      }
    ]
  }
})

const chartOptions = computed<ChartOptions<'bar'>>(() => ({
  indexAxis: props.horizontal ? 'y' : 'x',
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      display: false
    },
    tooltip: {
      callbacks: {
        label: (context) => {
          const party = props.data.find(p => p.partyName === context.label)
          if (props.showPercentages) {
            return `${party?.votePercentage.toFixed(2)}% (${party?.totalPartyVotes.toLocaleString()} votes)`
          }
          return `${(context.parsed.y ?? 0).toLocaleString()} votes (${party?.votePercentage.toFixed(2)}%)`
        }
      }
    },
    title: {
      display: !!props.title,
      text: props.title,
      font: {
        size: 18,
        weight: 'bold'
      }
    }
  },
  scales: {
    y: {
      beginAtZero: true,
      ticks: {
        callback: (value) => {
          if (props.showPercentages) {
            return `${value}%`
          }
          return value.toLocaleString()
        }
      }
    }
  }
}))
</script>

<template>
  <div class="chart-container">
    <Bar :data="chartData" :options="chartOptions" />
  </div>
</template>

<style scoped>
.chart-container {
  position: relative;
  height: 400px;
  width: 100%;
}
</style>
