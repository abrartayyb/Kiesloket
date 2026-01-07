<script setup lang="ts">
import { computed } from 'vue'
import { Pie } from 'vue-chartjs'
import {
  Chart as ChartJS,
  ArcElement,
  Tooltip,
  Legend,
  type ChartData,
  type ChartOptions
} from 'chart.js'
import type { PartyResultDto } from '@/dto/response/partyResultDto'

ChartJS.register(ArcElement, Tooltip, Legend)

const props = defineProps<{
  data: PartyResultDto[]
  title?: string
  showPercentages?: boolean
}>()

// Generate distinct colors for each party
const generateColors = (count: number) => {
  const baseColors = [
    '#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0', '#9966FF',
    '#FF9F40', '#E7E9ED', '#4BC0C0', '#FF6384', '#C9CBCF',
    '#36A2EB', '#FFCE56', '#9966FF', '#FF9F40', '#8E44AD'
  ]
  
  // Repeat colors if more parties than colors
  return Array.from({ length: count }, (_, i) => baseColors[i % baseColors.length])
}

const chartData = computed<ChartData<'pie'>>(() => {
  const sortedData = [...props.data].sort((a, b) => b.totalPartyVotes - a.totalPartyVotes)
  
  return {
    labels: sortedData.map(party => party.partyName),
    datasets: [
      {
        label: 'Votes',
        data: sortedData.map(party => party.totalPartyVotes),
        backgroundColor: generateColors(sortedData.length),
        borderColor: '#fff',
        borderWidth: 2
      }
    ]
  }
})

const chartOptions = computed<ChartOptions<'pie'>>(() => ({
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      position: 'right',
      labels: {
        padding: 15,
        font: {
          size: 12
        },
        generateLabels: (chart) => {
          const data = chart.data
          if (data.labels && data.datasets.length) {
            return data.labels.map((label, i) => {
              const dataset = data.datasets[0]
              const value = dataset.data[i] as number
              const party = props.data.find(p => p.partyName === label)
              const percentage = party?.votePercentage?.toFixed(1) || '0.0'
              
              return {
                text: props.showPercentages 
                  ? `${label} (${percentage}%)`
                  : `${label} (${value.toLocaleString()})`,
                fillStyle: (dataset.backgroundColor as string[])[i],
                hidden: false,
                index: i
              }
            })
          }
          return []
        }
      }
    },
    tooltip: {
      callbacks: {
        label: (context) => {
          const label = context.label || ''
          const value = context.parsed
          const party = props.data.find(p => p.partyName === label)
          const percentage = party?.votePercentage?.toFixed(2) || '0'
          
          return `${label}: ${value.toLocaleString()} votes (${percentage}%)`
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
  }
}))
</script>

<template>
  <div class="chart-container">
    <Pie :data="chartData" :options="chartOptions" />
  </div>
</template>

<style scoped>
.chart-container {
  position: relative;
  height: 400px;
  width: 100%;
}
</style>
