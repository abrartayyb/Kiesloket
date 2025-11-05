import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
//ref:https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API/Using_Fetch

const BASE_URL = "http://localhost:8081";
export async function getPartyVotesResult(
  electionId: string
): Promise<partyVotesResultResponseDto[]> {
  try {
    const res = await fetch(`${BASE_URL}/api/constituencies/${electionId}`
    );
    if(!res.ok){
      throw new Error(`Could not fetch party votes from API`);
    }

    return res.ok ? ((await res.json()) as partyVotesResultResponseDto[]) : [];
  } catch(error){
    console.error('fetch error');
    return [];

  }


}

