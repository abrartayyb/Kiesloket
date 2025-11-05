
export interface MunicipalityMap {
  municipalityId: number
  votes: string
  biggestParty: string

}
export async function getMunicipalityMapDetails(municipalityId: number): Promise<MunicipalityMap | null> {
  try {
    const res = await fetch(`http://localhost:8080/api/municipalityMap`)

    if (!res.ok) {
      console.error('Fetch failed with status:', res.status)
      return null
    }
    const data = await res.json()
    console.log('Fetched post details from service', data)
    return data
  } catch (error) {
    console.error('Fetch error:', error)
    return null
  }
}
