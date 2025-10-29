import type {partyVotesResultRequestDto} from "@/dto/request/partyVotesResultRequestDto.ts";
// ref:https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Global_Objects/encodeURIComponent
//The encodeURIComponent() function encodes a URI by replacing each instance of certain characters by one, two, three, or
// four escape sequences representing the UTF-8 encoding of the character, save url way.
export async function fetchPartyVotesResult(
  electionId = 'TK2023',
  folderName = 'TK2023-Partial'
): Promise<partyVotesResultRequestDto[]> {
  const res = await fetch(
    `http://localhost:8081/elections/${encodeURIComponent(electionId)}/constituencyResult?folderName=${encodeURIComponent(folderName)}`
  )
  return res.ok ? ((await res.json()) as partyVotesResultRequestDto[]) : []

}

