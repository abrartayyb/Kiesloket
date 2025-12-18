import type {ExistingCommentDto} from './response/existingCommentDto'
import type {PartyResultDto} from "@/dto/response/PartyResultDto.ts";
import type {CandidateResultDto} from "@/dto/response/candidateResultDto.ts";

export interface PaginationRequest {
  page: number
  size: number
  sortField?: string
  direction?: 'ASC' | 'DESC'
}

export interface PaginationResponse<T> {
  content: T[]
  totalPages: number
  totalElements: number
  size: number
  number: number
  empty: boolean
}

// Specific type for comments pagination -- if implemented in multiple instances, create a new export for that instance
export type CommentPaginationResponse = PaginationResponse<ExistingCommentDto>;
export type PartyResultPaginationResponse = PaginationResponse<PartyResultDto>;
export type CandidateResultPaginationResponse = PaginationResponse<CandidateResultDto>;

