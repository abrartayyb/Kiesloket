export interface CandidateResultDto {
  candidateId: string
  candidateName: string
  party: string
  candidateVotes: number
  location: string | null
  // Percentage of total candidate votes within current data level
  votePercentage: number
}
