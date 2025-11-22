<script lang="ts">
import {defineComponent, ref, onMounted, watch} from 'vue'
import {CommentService} from '@/service/commentService'
import type {ExistingCommentDto} from '@/dto/response/existingCommentDto.ts'
import { SessionService } from '@/service/sessionService'

export default defineComponent({
  name: 'CommentList',
  props: {
    postId: {
      type: Number,
      required: false,
      default: undefined
    }
  },
  setup(props) {
    const commentService = new CommentService()
    const comments = ref<ExistingCommentDto[]>([])
    const userRole = ref<string | null> (null)

    const handleCommentAction = (comment: ExistingCommentDto) => {
      console.log("Button clicked for:", comment)
    }
    const currentPage = ref(0)
    const totalPages = ref(0)
    const pageSize = 10
    const isLoading = ref(false)

    const loadComments = async (page: number) => {
      if (props.postId == null) return

      isLoading.value = true;
      try {
        const response = await commentService.getComments(
          props.postId,
          page,
          pageSize,
          'publishingDate',
          'DESC'
        )
        comments.value = response.content
        totalPages.value = response.totalPages
        currentPage.value = page
      } catch (error) {
        console.error('Failed to load comments:', error)
        comments.value = []
        totalPages.value = 0
      } finally {
        isLoading.value = false
      }
    }

    const handlePageChange = (newPage: number) => {
      if (newPage >= 0 && newPage < totalPages.value) {
        loadComments(newPage)
      }
    }

    const formatDate = (date: string) => {
      return new Date(date).toLocaleDateString()
    }

    onMounted(() => {
      userRole.value = SessionService.getUserRole()
      loadComments(0)
    })

    watch(() => props.postId, () => {
      loadComments(0)
    })

    return {
      comments,
      userRole,
      handleCommentAction,
      currentPage,
      totalPages,
      handlePageChange,
      formatDate,
      isLoading
    }
  }
})
</script>

<template>
  <div class="comments-section">
    <h3>Comments</h3>

    <!-- Loading State -->
    <div v-if="isLoading" class="loading">
      Loading comments...
    </div>

    <!-- Error State -->
    <div v-else-if="!postId" class="error">
      Unable to load comments
    </div>

    <!-- Comments List -->
    <div v-else class="comments-list">
      <div v-if="comments.length === 0" class="no-comments">
        No comments yet
      </div>
      <div v-else v-for="comment in comments" :key="comment.commentId" class="comment">
        <div class="comment-header">
          <span class="author">{{ comment.username }}</span>
          <span class="date">{{ formatDate(comment.publishingDate.toString()) }}</span>
        </div>
        <div class="comment-content">{{ comment.commentContent }}</div>
        <div class="comment-actions">
          <button
            v-if="userRole === `admin`"
            @click="handleCommentAction(comment)">Delete</button>
        </div>
      </div>
    </div>

    <!-- Pagination Controls -->
    <div class="pagination-controls" v-if="totalPages > 1">
      <button
        :disabled="currentPage === 0"
        @click="handlePageChange(currentPage - 1)"
      >
        Previous
      </button>

      <span class="page-info">
        Page {{ currentPage + 1 }} of {{ totalPages }}
      </span>

      <button
        :disabled="currentPage >= totalPages - 1"
        @click="handlePageChange(currentPage + 1)"
      >
        Next
      </button>
    </div>
  </div>
</template>

<style scoped>
.comments-section {
  margin: 20px 0;
}

.comments-list {
  margin-bottom: 20px;
}

.comment {
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 10px;
  margin: 10px;
  background-color: #dce3f7;
}

.comment-header {
  margin-bottom: 5px;
  display: flex;
  justify-content: space-between;
  color: #666;
  font-size: 0.9em;
}

.pagination-controls {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
}

.pagination-controls button {
  padding: 5px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: white;
  cursor: pointer;
}

.pagination-controls button:disabled {
  background: #f5f5f5;
  cursor: not-allowed;
}

.page-info {
  color: #666;
}
</style>
