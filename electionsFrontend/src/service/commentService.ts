import type {NewCommentDto} from '@/dto/request/newCommentDto'
import type {PaginationRequest, CommentPaginationResponse} from '@/dto/paginationDto.ts'
import {authenticatedFetch} from "@/service/sessionService.ts";
import {API_CONFIG} from '@/config/api'
import { ExistingCommentDto } from '../dto/response/existingCommentDto'

export class CommentService {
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
    try {
      const params = new URLSearchParams({
        page: page.toString(),
        size: size.toString(),
        sortField,
        direction,
      })

      const response = await fetch(`${API_CONFIG.BACKEND_URL}/api/comments/${postId}?${params}`)
      if (!response.ok) {
        const errorText = await response.text()
        throw new Error(`Failed to fetch comments: ${response.status} - ${errorText}`)
      }

      return response.json()
    } catch (error) {
      console.error('Error fetching comments:', error)
      throw error
    }
  }

  /**
   * Create a new comment
   * Should also call on the get comments function after comment has been submitted to show the new comment
   */
  async createComment(postId: number, comment: NewCommentDto): Promise<boolean> {
    const response = await authenticatedFetch(
      `${API_CONFIG.BACKEND_URL}/api/addComment/${postId}`,
      {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(comment),
      },
    )
    return response.ok
  }

  /**
   * Delete a comment
   * Replaces the content with deleted by admin
   */
  async deleteComment(commentId: number): Promise<boolean> {
    const response = await authenticatedFetch(
      `${API_CONFIG.BACKEND_URL}/api/deleteComment/${commentId}`,
      {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          commentContent: "Comment has been deleted by an admin",
        }),
      },
    )
    return response.ok
  }
}
