export interface MunicipalityMapService {
  code: string
  name: string
  biggestParty: string
  votes: number
}

export async function getMunicipalityMapDetails(): Promise<MunicipalityMapService[] | null> {
  try {
    const res = await fetch(`http://localhost:8081/api/municipalityPartyResult/biggestParty`)

    if (!res.ok) {
      console.error('Fetch failed with status:', res.status)
      return null
    }

    const data: MunicipalityMapService[] = await res.json()
    console.log('Fetched municipality details from service', data)
    return data
  } catch (error) {
    console.error('Fetch error:', error)
    return null
  }
}
