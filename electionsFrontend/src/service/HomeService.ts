import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";

export async function loadAllTopThree( electionId: string):
  Promise<Record<string, partyVotesResultResponseDto[]>> {
  try {
    const response = await fetch(`http://localhost:8080/api/constituencies/${electionId}/home`);

    if (!response.ok) {
      throw new Error(response.statusText);
    }
    return response.json(); // map<string, top3[]
  } catch (error) {
    console.error('fetch error', error);
    return {};
  }
}
