import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
import {API_CONFIG} from '@/config/api'

//ref:https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API/Using_Fetch


export async function getPartyVotesResult(
  electionId: string
): Promise<partyVotesResultResponseDto[]> {
  try {
    const res = await fetch(`${API_CONFIG.XMLPARSER_URL}/api/constituencies/${electionId}`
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


export async function getPartyVotesByContestName(
  electionId: string,
  contestName: string
): Promise<partyVotesResultResponseDto[]> {
  try {
    const res = await fetch(
      `${API_CONFIG.XMLPARSER_URL}/api/constituencies/${electionId}/contestName?contestName=${contestName}`
    );    if(!res.ok){
      throw new Error(`Could not fetch party votes from API`);
    }
    return res.ok ?((await res.json()) as partyVotesResultResponseDto[]) : [];
  } catch(error){
    console.error('fetch error');
    return [];
  }

}

