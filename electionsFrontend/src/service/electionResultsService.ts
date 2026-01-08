import { API_CONFIG } from '@/config/api'
import type { PartyResultDto } from '@/dto/response/partyResultDto'
import type { CandidateResultDto } from '@/dto/response/candidateResultDto'
import type { AvailableElectionDto } from '@/dto/response/availableElectionDto'
import type { LocationDto } from '@/dto/locationDto'

export interface ElectionResultsResponse {
  content: PartyResultDto[] | CandidateResultDto[]
  totalPages: number
  totalElements: number
  size: number
  page: number
  empty: boolean
}

/**
 * Fetch available elections from the backend
 */
export async function getAvailableElections(): Promise<AvailableElectionDto[]> {
  try {
    const response = await fetch(`${API_CONFIG.BACKEND_URL}/api/availableElections`)
    
    if (!response.ok) {
      throw new Error(`Failed to fetch available elections: ${response.statusText}`)
    }

    return await response.json()
  } catch (error) {
    console.error('Error fetching available elections:', error)
    throw error
  }
}

/**
 * Fetch party voting results by data level (national, constituency, municipality, pollingStation)
 * @param electionId
 * @param dataLevel - "national", "constituency", "municipality", or "pollingStation"
 * @param location - Optional location name (required for non-national levels)
 */
export async function getPartyResults(
  electionId: string,
  dataLevel: 'national' | 'constituency' | 'municipality' | 'pollingStation' = 'national',
  location?: string
): Promise<PartyResultDto[]> {
  try {
    let url = `${API_CONFIG.BACKEND_URL}/api/partyResults?electionId=${electionId}&dataLevel=${dataLevel}`
    
    if (location) {
      url += `&location=${encodeURIComponent(location)}`
    }

    const response = await fetch(url)
    
    if (!response.ok) {
      throw new Error(`Failed to fetch party results: ${response.statusText}`)
    }

    const data: ElectionResultsResponse = await response.json()
    return data.content as PartyResultDto[]
  } catch (error) {
    console.error('Error fetching party results:', error)
    throw error
  }
}

/**
 * Fetch candidate voting results by data level
 * Note: Candidate votes are NOT available for constituency level
 * @param electionId
 * @param dataLevel "national", "municipality", or "pollingStation"
 * @param location - Optional location name (required for non-national levels)
 */
export async function getCandidateResults(
  electionId: string,
  dataLevel: 'national' | 'municipality' | 'pollingStation' = 'national',
  location?: string
): Promise<CandidateResultDto[]> {
  try {
    let url = `${API_CONFIG.BACKEND_URL}/api/candidateResults?electionId=${electionId}&dataLevel=${dataLevel}`
    
    if (location) {
      url += `&location=${encodeURIComponent(location)}`
    }

    const response = await fetch(url)
    
    if (!response.ok) {
      throw new Error(`Failed to fetch candidate results: ${response.statusText}`)
    }

    const data: ElectionResultsResponse = await response.json()
    return data.content as CandidateResultDto[]
  } catch (error) {
    console.error('Error fetching candidate results:', error)
    throw error
  }
}

/**
 * Fetch constituencies for a specific election
 * @param electionId
 */
export async function getConstituencies(electionId: string): Promise<LocationDto[]> {
  try {
    const response = await fetch(
      `${API_CONFIG.BACKEND_URL}/api/constituencies?electionId=${electionId}`
    )
    
    if (!response.ok) {
      throw new Error(`Failed to fetch constituencies: ${response.statusText}`)
    }

    return await response.json()
  } catch (error) {
    console.error('Error fetching constituencies:', error)
    throw error
  }
}

/**
 * Fetch municipalities for a specific election
 * @param electionId
 */
export async function getMunicipalities(electionId: string): Promise<LocationDto[]> {
  try {
    const response = await fetch(
      `${API_CONFIG.BACKEND_URL}/api/municipalities?electionId=${electionId}`
    )
    
    if (!response.ok) {
      throw new Error(`Failed to fetch municipalities: ${response.statusText}`)
    }

    return await response.json()
  } catch (error) {
    console.error('Error fetching municipalities:', error)
    throw error
  }
}

/**
 * Fetch polling stations for a specific election
 * @param electionId
 */
export async function getPollingStations(electionId: string): Promise<LocationDto[]> {
  try {
    const response = await fetch(
      `${API_CONFIG.BACKEND_URL}/api/pollingStations?electionId=${electionId}`
    )
    
    if (!response.ok) {
      throw new Error(`Failed to fetch polling stations: ${response.statusText}`)
    }

    return await response.json()
  } catch (error) {
    console.error('Error fetching polling stations:', error)
    throw error
  }
}
