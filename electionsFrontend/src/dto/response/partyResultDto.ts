export interface VisualizationMetadata {
  color?: string
  abbreviation?: string
  seats?: number
  trend?: 'up' | 'down' | 'stable'
  trendPercentage?: number
}

export interface PartyResultDto {
  partyId: number
  partyName: string
  totalPartyVotes: number
  location: string | null
  votePercentage: number
  visualizationMetadata?: VisualizationMetadata
  rejectedReason?: string
  uncountedReason?: string
}
