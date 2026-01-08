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
import type { CandidateResultDto } from '@/dto/response/candidateResultDto'

ChartJS.register(BarElement, CategoryScale, LinearScale, Tooltip, Legend)

const props = defineProps<{
  data: CandidateResultDto[]
  title?: string
  horizontal?: boolean
  topN?: number
}>()

const chartData = computed<ChartData<'bar'>>(() => {
  let sortedData = [...props.data].sort((a, b) => (b.candidateVotes || 0) - (a.candidateVotes || 0))
  
  // Optionally limit to top N candidates
  if (props.topN && props.topN > 0) {
    sortedData = sortedData.slice(0, props.topN)
  }
  
  return {
    labels: sortedData.map(candidate => candidate.candidateName),
    datasets: [
      {
        label: 'Votes',
        data: sortedData.map(candidate => candidate.candidateVotes || 0),
        backgroundColor: '#FF6B35',
        borderColor: '#E05028',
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
          const candidate = props.data.find(c => c.candidateName === context.label)
          return [
            `${(context.parsed.y ?? 0).toLocaleString()} votes`,
            `${candidate?.votePercentage.toFixed(2)}%`,
            `Party: ${candidate?.party}`
          ]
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
        callback: (value) => value.toLocaleString()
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
