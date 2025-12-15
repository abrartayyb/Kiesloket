import type { MunicipalityMapDto } from '@/dto/municipalityMapDto.ts'
import { API_CONFIG } from '@/config/api.ts'

export async function getMunicipalityMapDetails(): Promise<MunicipalityMapDto[] | null> {
  try {
    const res = await fetch(`${API_CONFIG.XMLPARSER_URL}/api/municipalityPartyResult/biggestParty`)

    if (!res.ok) {
      console.error('Fetch failed with status:', res.status)
      return null
    }

    const data: MunicipalityMapDto[] = await res.json()
    console.log('Fetched municipality details from service', data)
    return data
  } catch (error) {
    console.error('Fetch error:', error)
    return null
  }
}
