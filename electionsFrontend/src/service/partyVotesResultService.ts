import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
//ref:https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API/Using_Fetch
export async function getPartyVotesResult(
): Promise<partyVotesResultResponseDto[]> {
  try {
    const res = await fetch(
      `http://localhost:8081/elections/TK2023/constituencyResult?folderName=TK2023-Partial`
    )
    if(!res.ok){
      throw new Error(`Could not fetch party votes from API`);
    }
    //
    return res.ok ? ((await res.json()) as partyVotesResultResponseDto[]) : [];
  } catch(error){
    console.error('fetch error');
    return [];

  }


}

