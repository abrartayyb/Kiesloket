import type {NewCommentDto} from '@/dto/request/newCommentDto'
import type {PaginationRequest, CommentPaginationResponse} from '@/dto/paginationDto.ts'
import {authenticatedFetch} from "@/service/sessionService.ts";

export class CommentService {
  private baseUrl = 'http://localhost:8080'

  /**
   * Get comments and assign each comment to the component values
   * Implement pagination logic using the pagination dto
   */
  async getComments(
    postId: number,
    page = 0,
    size = 10,
    sortField = 'publishingDate',
    direction: 'ASC' | 'DESC' = 'DESC',
  ): Promise<CommentPaginationResponse> {
    const params = new URLSearchParams({
      page: page.toString(),
      size: size.toString(),
      sortField,
      direction
    })

    const response = await fetch(`${this.baseUrl}/api/comments/${postId}?${params}`)
    if (!response.ok) {
      throw new Error('Failed to fetch comments')
    }

    return response.json()
  }

  /**
   * Create a new comment
   * Should also call on the get comments function after comment has been submitted to show the new comment
   */
  async createComment(postId: number, comment: NewCommentDto): Promise<boolean> {
    const response = await authenticatedFetch(`${this.baseUrl}/api/addComment/${postId}`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(comment)
    })

    return response.ok
  }
}
