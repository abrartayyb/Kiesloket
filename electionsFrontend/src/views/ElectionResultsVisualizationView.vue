<script setup lang="ts">
import { ref, onMounted, computed, watch } from 'vue'
import PartyPieChart from '@/components/charts/PartyPieChart.vue'
import PartyBarChart from '@/components/charts/PartyBarChart.vue'
import CandidateBarChart from '@/components/charts/CandidateBarChart.vue'
import { 
  getPartyResults, 
  getCandidateResults, 
  getAvailableElections,
  getConstituencies,
  getMunicipalities,
  getPollingStations
} from '@/service/electionResultsService'
import type { PartyResultDto } from '@/dto/response/partyResultDto'
import type { CandidateResultDto } from '@/dto/response/candidateResultDto'
import type { AvailableElectionDto } from '@/dto/response/availableElectionDto'
import type { LocationDto } from '@/dto/locationDto'

const selectedElection = ref('')
const availableElections = ref<AvailableElectionDto[]>([])
const dataLevel = ref<'national' | 'constituency' | 'municipality' | 'pollingStation'>('national')
const location = ref('')
const resultType = ref<'party' | 'candidate'>('party')
const chartType = ref<'pie' | 'bar'>('bar')
const showPercentages = ref(false)

const availableConstituencies = ref<LocationDto[]>([])
const availableMunicipalities = ref<LocationDto[]>([])
const availablePollingStations = ref<LocationDto[]>([])

const partyResults = ref<PartyResultDto[]>([])
const candidateResults = ref<CandidateResultDto[]>([])
const loading = ref(false)
const error = ref<string | null>(null)

const showCandidateResults = computed(() => {
  // Candidate results not available for constituency level
  return dataLevel.value !== 'constituency'
})

const isCandidateOptionAvailable = computed(() => {
  return showCandidateResults.value
})

const isLocationRequired = computed(() => {
  return dataLevel.value !== 'national'
})

const isLocationSelected = computed(() => {
  return !isLocationRequired.value || (location.value !== null && location.value !== undefined && location.value !== '')
})

const loadLocations = async () => {
  if (!selectedElection.value) return
  
  try {
    // Load locations based on data level
    if (dataLevel.value === 'constituency') {
      availableConstituencies.value = await getConstituencies(selectedElection.value)
    } else if (dataLevel.value === 'municipality') {
      availableMunicipalities.value = await getMunicipalities(selectedElection.value)
    } else if (dataLevel.value === 'pollingStation') {
      availablePollingStations.value = await getPollingStations(selectedElection.value)
    }
  } catch (err) {
    console.error('Error loading locations:', err)
  }
}

const loadResults = async () => {
  if (!selectedElection.value) {
    // Don't load if no election is selected
    return
  }

  // Don't load if location is required but not selected
  if (isLocationRequired.value && !location.value) {
    partyResults.value = []
    candidateResults.value = []
    return
  }

  loading.value = true
  error.value = null

  try {
    if (resultType.value === 'party') {
      // Load party results
      const partyData = await getPartyResults(
        selectedElection.value,
        dataLevel.value,
        location.value || undefined
      )
      partyResults.value = partyData || []
      candidateResults.value = [] // Clear candidate results
    } else {
      // Load candidate results if available for this data level
      if (showCandidateResults.value) {
        const candidateData = await getCandidateResults(
          selectedElection.value,
          dataLevel.value as 'national' | 'municipality' | 'pollingStation',
          location.value || undefined
        )
        candidateResults.value = candidateData || []
        partyResults.value = [] // Clear party results
      } else {
        candidateResults.value = []
      }
    }
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Failed to load results'
    console.error('Error loading results:', err)
    // Reset results on error
    partyResults.value = []
    candidateResults.value = []
  } finally {
    loading.value = false
  }
}

const loadAvailableElections = async () => {
  try {
    availableElections.value = await getAvailableElections()
    
    // Set the most recent election as default if available
    if (availableElections.value.length > 0) {
      selectedElection.value = availableElections.value[0].electionId
    }
  } catch (err) {
    console.error('Error loading available elections:', err)
    error.value = 'Failed to load available elections'
  }
}

// Watch for changes and reload data
watch([selectedElection, dataLevel, location, resultType], () => {
  loadResults()
})

// Watch for election or dataLevel change to reload locations
watch([selectedElection, dataLevel], () => {
  // Reset location when data level changes
  location.value = ''
  
  // If switching to constituency level and candidate is selected, switch to party
  if (dataLevel.value === 'constituency' && resultType.value === 'candidate') {
    resultType.value = 'party'
  }
  
  // Load locations for the new data level
  if (dataLevel.value !== 'national') {
    loadLocations()
  }
})

onMounted(async () => {
  await loadAvailableElections()
  // loadResults will be triggered by the watch on selectedElection
})

// Filter out uncounted and invalid votes for main display
const validPartyResults = computed(() => {
  return partyResults.value.filter(party => 
    !party.rejectedReason && !party.uncountedReason
  )
})

// Get uncounted and invalid votes separately
const specialVotes = computed(() => {
  return partyResults.value.filter(party => 
    party.rejectedReason || party.uncountedReason
  )
})

const totalVotes = computed(() => {
  return validPartyResults.value.reduce((sum, party) => sum + party.totalPartyVotes, 0)
})

const topParty = computed(() => {
  if (validPartyResults.value.length === 0) return null
  return validPartyResults.value.reduce((top, party) => 
    party.totalPartyVotes > top.totalPartyVotes ? party : top
  )
})
</script>

<template>
  <div class="results-view">
    <div class="container">
      <h1>Election Results Visualization</h1>

      <!-- Controls -->
      <div class="controls-panel">
        <div class="control-group">
          <label for="election">Election:</label>
          <select id="election" v-model="selectedElection" :disabled="availableElections.length === 0">
            <option value="" disabled>{{ availableElections.length === 0 ? 'Loading elections...' : 'Select an election' }}</option>
            <option 
              v-for="election in availableElections" 
              :key="election.electionId" 
              :value="election.electionId"
            >
              {{ election.electionName }} ({{ new Date(election.electionDate).toLocaleDateString() }})
            </option>
          </select>
        </div>

        <div class="control-group">
          <label for="dataLevel">Data Level:</label>
          <select id="dataLevel" v-model="dataLevel">
            <option value="national">National</option>
            <option value="constituency">Constituency</option>
            <option value="municipality">Municipality</option>
            <option value="pollingStation">Polling Station</option>
          </select>
        </div>

        <div class="control-group" v-if="dataLevel === 'constituency'">
          <label for="constituency">Constituency:</label>
          <select 
            id="constituency" 
            v-model="location"
            :disabled="availableConstituencies.length === 0"
          >
            <option value="" disabled>
              {{ availableConstituencies.length === 0 ? 'Loading constituencies...' : 'Select a constituency' }}
            </option>
            <option 
              v-for="constituency in availableConstituencies" 
              :key="constituency.id" 
              :value="constituency.name"
            >
              {{ constituency.name }}
            </option>
          </select>
        </div>

        <div class="control-group" v-if="dataLevel === 'municipality'">
          <label for="municipality">Municipality:</label>
          <select 
            id="municipality" 
            v-model="location"
            :disabled="availableMunicipalities.length === 0"
          >
            <option value="" disabled>
              {{ availableMunicipalities.length === 0 ? 'Loading municipalities...' : 'Select a municipality' }}
            </option>
            <option 
              v-for="municipality in availableMunicipalities" 
              :key="municipality.id" 
              :value="municipality.id"
            >
              {{ municipality.name }}
            </option>
          </select>
        </div>

        <div class="control-group" v-if="dataLevel === 'pollingStation'">
          <label for="pollingStation">Polling Station:</label>
          <select 
            id="pollingStation" 
            v-model="location"
            :disabled="availablePollingStations.length === 0"
          >
            <option value="" disabled>
              {{ availablePollingStations.length === 0 ? 'Loading polling stations...' : 'Select a polling station' }}
            </option>
            <option 
              v-for="pollingStation in availablePollingStations" 
              :key="pollingStation.name" 
              :value="pollingStation.name"
            >
              {{ pollingStation.name }}
            </option>
          </select>
        </div>

        <div class="control-group">
          <label for="resultType">Result Type:</label>
          <select id="resultType" v-model="resultType" :disabled="!isCandidateOptionAvailable">
            <option value="party">Party Results</option>
            <option value="candidate" :disabled="!isCandidateOptionAvailable">
              Candidate Results{{ !isCandidateOptionAvailable ? ' (Not available for constituency)' : '' }}
            </option>
          </select>
        </div>

        <div class="control-group">
          <label for="chartType">Chart Type:</label>
          <select id="chartType" v-model="chartType">
            <option value="pie">Pie Chart</option>
            <option value="bar">Bar Chart</option>
          </select>
        </div>

        <div class="control-group checkbox-group">
          <input 
            id="showPercentages" 
            v-model="showPercentages" 
            type="checkbox"
          />
          <label for="showPercentages">Show Percentages</label>
        </div>

        <button 
          class="refresh-btn" 
          @click="loadResults"
          :disabled="loading"
        >
          {{ loading ? 'Loading...' : 'Refresh' }}
        </button>
      </div>

      <!-- Error Display -->
      <div v-if="error" class="error-message">
        <strong>Error:</strong> {{ error }}
      </div>

      <!-- Loading State -->
      <div v-if="loading" class="loading-message">
        Loading election results...
      </div>

      <!-- Location Selection Prompt -->
      <div v-else-if="isLocationRequired && !isLocationSelected" class="info-message">
        <div class="info-icon">ℹ️</div>
        <div>
          <strong>Select a Location</strong>
          <p>Please select a {{ dataLevel === 'constituency' ? 'constituency' : dataLevel === 'municipality' ? 'municipality' : 'polling station' }} from the dropdown above to view results.</p>
        </div>
      </div>

      <!-- Results Display -->
      <div v-else-if="partyResults.length > 0 || candidateResults.length > 0" class="results-container">
        <!-- Summary Stats for Party Results -->
        <div v-if="resultType === 'party' && partyResults.length > 0" class="stats-panel">
          <div class="stat-card">
            <h3>Total Votes</h3>
            <p class="stat-value">{{ totalVotes.toLocaleString() }}</p>
          </div>
          <div class="stat-card" v-if="topParty">
            <h3>Leading Party</h3>
            <p class="stat-value">{{ topParty.partyName }}</p>
            <p class="stat-detail">{{ topParty.votePercentage.toFixed(2) }}%</p>
          </div>
          <div class="stat-card">
            <h3>Total Parties</h3>
            <p class="stat-value">{{ validPartyResults.length }}</p>
          </div>
        </div>

        <!-- Summary Stats for Candidate Results -->
        <div v-if="resultType === 'candidate' && candidateResults.length > 0" class="stats-panel">
          <div class="stat-card">
            <h3>Total Candidates</h3>
            <p class="stat-value">{{ candidateResults.length }}</p>
          </div>
          <div class="stat-card" v-if="candidateResults.length > 0">
            <h3>Top Candidate</h3>
            <p class="stat-value">{{ candidateResults[0].candidateName }}</p>
            <p class="stat-detail">{{ candidateResults[0].votePercentage.toFixed(2) }}%</p>
          </div>
          <div class="stat-card">
            <h3>Total Votes</h3>
            <p class="stat-value">{{ candidateResults.reduce((sum, c) => sum + c.candidateVotes, 0).toLocaleString() }}</p>
          </div>
        </div>

        <!-- Party Results Chart -->
        <section v-if="resultType === 'party' && validPartyResults.length > 0" class="chart-section">
          <h2>Party Results</h2>
          <div class="chart-wrapper">
            <PartyPieChart 
              v-if="chartType === 'pie'"
              :data="validPartyResults"
              :title="`${selectedElection} - ${dataLevel} Party Results`"
              :show-percentages="showPercentages"
            />
            <PartyBarChart 
              v-else
              :data="validPartyResults"
              :title="`${selectedElection} - ${dataLevel} Party Results`"
              :show-percentages="showPercentages"
              :horizontal="false"
            />
          </div>
        </section>

        <!-- Candidate Results Chart -->
        <section v-if="resultType === 'candidate' && candidateResults.length > 0" class="chart-section">
          <h2>Top Candidates (Top 20)</h2>
          <div class="chart-wrapper">
            <CandidateBarChart 
              :data="candidateResults"
              :title="`${selectedElection} - Top Candidates`"
              :horizontal="true"
              :top-n="20"
            />
          </div>
        </section>

        <!-- Data Table -->
        <section class="table-section" v-if="resultType === 'party' && validPartyResults.length > 0">
          <h2>Detailed Party Results</h2>
          <table class="results-table">
            <thead>
              <tr>
                <th>Rank</th>
                <th>Party Name</th>
                <th>Total Votes</th>
                <th>Percentage</th>
                <th v-if="dataLevel !== 'national'">Location</th>
              </tr>
            </thead>
            <tbody>
              <tr 
                v-for="(party, index) in validPartyResults" 
                :key="party.partyId"
                :class="{ 'top-party': index === 0 }"
              >
                <td>{{ index + 1 }}</td>
                <td class="party-name">{{ party.partyName }}</td>
                <td>{{ party.totalPartyVotes.toLocaleString() }}</td>
                <td>
                  <div class="percentage-bar">
                    <div 
                      class="percentage-fill" 
                      :style="{ width: `${party.votePercentage}%` }"
                    ></div>
                    <span class="percentage-text">{{ party.votePercentage.toFixed(2) }}%</span>
                  </div>
                </td>
                <td v-if="dataLevel !== 'national'">{{ party.location || '-' }}</td>
              </tr>
            </tbody>
          </table>
        </section>

        <!-- Special Votes Section (Uncounted/Invalid/Blanco) -->
        <section class="table-section special-votes-section" v-if="resultType === 'party' && specialVotes.length > 0">
          <h2>Other Votes (Rejected/Uncounted)</h2>
          <p class="section-note">These votes are excluded from the percentage calculations and charts above.</p>
          <table class="results-table">
            <thead>
              <tr>
                <th>Type</th>
                <th>Reason</th>
                <th>Total Votes</th>
                <th v-if="dataLevel !== 'national'">Location</th>
              </tr>
            </thead>
            <tbody>
              <tr 
                v-for="vote in specialVotes" 
                :key="vote.partyId"
                class="special-vote-row"
              >
                <td>
                  <span v-if="vote.rejectedReason" class="vote-type rejected">Rejected</span>
                  <span v-else-if="vote.uncountedReason" class="vote-type uncounted">Uncounted</span>
                </td>
                <td class="party-name">{{ vote.partyName }}</td>
                <td>{{ vote.totalPartyVotes.toLocaleString() }}</td>
                <td v-if="dataLevel !== 'national'">{{ vote.location || '-' }}</td>
              </tr>
            </tbody>
          </table>
        </section>

        <!-- Candidate Data Table -->
        <section class="table-section" v-if="resultType === 'candidate' && candidateResults.length > 0">
          <h2>Detailed Candidate Results</h2>
          <table class="results-table">
            <thead>
              <tr>
                <th>Rank</th>
                <th>Candidate Name</th>
                <th>Party</th>
                <th>Total Votes</th>
                <th>Percentage</th>
                <th v-if="dataLevel !== 'national'">Location</th>
              </tr>
            </thead>
            <tbody>
              <tr 
                v-for="(candidate, index) in candidateResults" 
                :key="candidate.candidateId"
                :class="{ 'top-party': index === 0 }"
              >
                <td>{{ index + 1 }}</td>
                <td class="party-name">{{ candidate.candidateName }}</td>
                <td>{{ candidate.party }}</td>
                <td>{{ candidate.candidateVotes.toLocaleString() }}</td>
                <td>
                  <div class="percentage-bar">
                    <div 
                      class="percentage-fill" 
                      :style="{ width: `${candidate.votePercentage}%` }"
                    ></div>
                    <span class="percentage-text">{{ candidate.votePercentage.toFixed(2) }}%</span>
                  </div>
                </td>
                <td v-if="dataLevel !== 'national'">{{ candidate.location || '-' }}</td>
              </tr>
            </tbody>
          </table>
        </section>
      </div>

      <!-- No Results -->
      <div v-else class="no-results">
        No results found for the selected criteria.
      </div>
    </div>
  </div>
</template>

<style scoped>
.results-view {
  min-height: 100vh;
  background: #f5f7fa;
  padding: 20px;
}

.container {
  max-width: 1400px;
  margin: 0 auto;
}

h1 {
  color: #0058A8;
  margin-bottom: 30px;
  font-size: 2.5rem;
}

/* Controls Panel */
.controls-panel {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 30px;
  align-items: flex-end;
}

.control-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
  min-width: 150px;
}

.checkbox-group {
  flex-direction: row;
  align-items: center;
}

.checkbox-group input {
  width: auto;
  margin-right: 8px;
}

label {
  font-weight: 600;
  font-size: 14px;
  color: #333;
}

select, input[type="text"] {
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  transition: border-color 0.2s;
}

select:focus, input[type="text"]:focus {
  outline: none;
  border-color: #0058A8;
}

.refresh-btn {
  padding: 10px 24px;
  background: #0058A8;
  color: white;
  border: none;
  border-radius: 6px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
  height: fit-content;
}

.refresh-btn:hover:not(:disabled) {
  background: #003d73;
}

.refresh-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* Messages */
.error-message {
  background: #fee;
  color: #c33;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 20px;
  border: 1px solid #fcc;
}

.loading-message {
  text-align: center;
  padding: 40px;
  font-size: 18px;
  color: #666;
}

.no-results {
  text-align: center;
  padding: 60px;
  font-size: 18px;
  color: #999;
  background: white;
  border-radius: 12px;
}

.info-message {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 30px;
  background: #e7f3ff;
  border: 2px solid #0058A8;
  border-radius: 12px;
  font-size: 16px;
  color: #333;
  margin: 20px 0;
}

.info-icon {
  font-size: 32px;
  flex-shrink: 0;
}

.info-message strong {
  display: block;
  color: #0058A8;
  font-size: 18px;
  margin-bottom: 8px;
}

.info-message p {
  margin: 0;
  color: #555;
}

/* Stats Panel */
.stats-panel {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.stat-card h3 {
  margin: 0 0 10px 0;
  color: #666;
  font-size: 14px;
  text-transform: uppercase;
  font-weight: 600;
}

.stat-value {
  font-size: 2rem;
  font-weight: bold;
  color: #0058A8;
  margin: 0;
}

.stat-detail {
  font-size: 1rem;
  color: #666;
  margin: 5px 0 0 0;
}

/* Chart Sections */
.chart-section {
  background: white;
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.chart-section h2 {
  margin: 0 0 20px 0;
  color: #0058A8;
  font-size: 1.5rem;
}

.chart-wrapper {
  min-height: 400px;
}

/* Table Section */
.table-section {
  background: white;
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.table-section h2 {
  margin: 0 0 20px 0;
  color: #0058A8;
  font-size: 1.5rem;
}

.results-table {
  width: 100%;
  border-collapse: collapse;
}

.results-table th,
.results-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.results-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
  position: sticky;
  top: 0;
}

.results-table tbody tr:hover {
  background: #f8f9fa;
}

.results-table .top-party {
  background: #e6f2ff;
  font-weight: 600;
}

.party-name {
  font-weight: 500;
  color: #0058A8;
}

/* Percentage Bar */
.percentage-bar {
  position: relative;
  background: #e9ecef;
  border-radius: 4px;
  height: 24px;
  overflow: hidden;
  min-width: 120px;
}

.percentage-fill {
  position: absolute;
  top: 0;
  left: 0;
  height: 100%;
  background: linear-gradient(90deg, #0058A8, #00a8ff);
  transition: width 0.3s ease;
}

.percentage-text {
  position: relative;
  z-index: 1;
  font-size: 12px;
  font-weight: 600;
  line-height: 24px;
  padding: 0 8px;
  color: #333;
}

/* Special Votes Section */
.special-votes-section {
  margin-top: 30px;
  border-top: 2px solid #dee2e6;
  padding-top: 20px;
}

.special-votes-section h2 {
  color: #6c757d;
  font-size: 1.4rem;
}

.section-note {
  color: #6c757d;
  font-size: 0.9rem;
  margin-bottom: 15px;
  font-style: italic;
}

.special-vote-row {
  opacity: 0.85;
}

.special-vote-row:hover {
  opacity: 1;
}

.special-vote-row .party-name {
  color: #6c757d;
}

.vote-type {
  display: inline-block;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 0.85rem;
  font-weight: 600;
  text-transform: uppercase;
}

.vote-type.rejected {
  background-color: #fff3cd;
  color: #856404;
  border: 1px solid #ffc107;
}

.vote-type.uncounted {
  background-color: #d1ecf1;
  color: #0c5460;
  border: 1px solid #17a2b8;
}

/* Responsive Design */
@media (max-width: 768px) {
  .controls-panel {
    flex-direction: column;
  }

  .control-group {
    width: 100%;
  }

  .stats-panel {
    grid-template-columns: 1fr;
  }

  h1 {
    font-size: 1.8rem;
  }
}
</style>
