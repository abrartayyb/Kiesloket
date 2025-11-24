export async function loadAllTopThree(electionId: string) {
  try {
    const response = await fetch(
      `http://localhost:8081/api/constituencies/${electionId}/home`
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
