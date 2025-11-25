import {API_CONFIG} from '@/config/api'

export async function loadAllTopThree(electionId: string) {
  try {
    const response = await fetch(
      `${API_CONFIG.XMLPARSER_URL}/api/constituencies/${electionId}/home`
    );

    if (!response.ok) {
      throw new Error(response.statusText);
    }

    return await response.json();

  } catch (error) {
    console.error('fetch error', error);
    return {};
  }
}
