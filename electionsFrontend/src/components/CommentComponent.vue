<script lang="ts">
import { defineComponent, ref, onMounted, watch } from 'vue'
import { CommentService } from '@/service/commentService'
import type { ExistingCommentDto } from '@/dto/response/existingCommentDto'
import { SessionService } from '@/service/sessionService'
import ReportComponent from '@/components/ReportComponent.vue'

export default defineComponent({
  name: 'CommentList',
  components: { ReportComponent },
  props: {
    postId: {
      type: Number,
      required: false,
      default: undefined,
    },
    commentId: {
      type: Number,
      required: false,
      default: undefined,
    },
  },
  setup(props) {
    const commentService = new CommentService()

    const comments = ref<ExistingCommentDto[]>([])
    const userRole = ref<string | null>(null)

    const currentPage = ref(0)
    const totalPages = ref(0)
    const pageSize = 10
    const isLoading = ref(false)
    const errorMessage = ref('')

    const reportingCommentId = ref<number | null>(null)

    const openReportDialog = (comment: ExistingCommentDto) => {
      reportingCommentId.value = comment.commentId
    }

    const loadComments = async (page: number) => {
      if (props.postId == null) return
      isLoading.value = true

      try {
        const response = await commentService.getComments(
          props.postId,
          page,
          pageSize,
          'publishingDate',
          'DESC',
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

    const deleteComment = async (comment: ExistingCommentDto) => {
      const success = await commentService.deleteComment(comment.commentId, comment)
      if (success) loadComments(currentPage.value)
    const deleteComment = async (comment: ExistingCommentDto) => {
      try {
        const success = await commentService.deleteComment(comment.commentId)

        if (success) {
          loadComments(currentPage.value)
        } else {
          errorMessage.value = 'Failed to delete comment.'
        }
      } catch (error) {
        errorMessage.value = 'An error occurred while deleting your comment.'
        console.error('Error deleting comment: ', error)
      }
    }

    const formatDate = (date: string) => new Date(date).toLocaleDateString()

    onMounted(() => {
      userRole.value = SessionService.getUserRole()
      loadComments(0)
    })

    watch(
      () => props.postId,
      () => loadComments(0),
    )

    return {
      comments,
      userRole,
      currentPage,
      totalPages,
      isLoading,
      errorMessage,

      reportingCommentId,
      openReportDialog,

      deleteComment,
      formatDate,
      loadComments,
    }
  },
})
</script>

<template>
  <div class="comments-section">
    <h3>Comments</h3>

    <!-- Loading State -->
    <div v-if="isLoading" class="loading">Loading comments...</div>

    <!-- Error State -->
    <div v-else-if="!postId" class="error">Unable to load comments</div>

    <!-- Comments List -->
    <div v-else class="comments-list">
      <div v-if="comments.length === 0" class="no-comments">No comments yet</div>

      <div v-for="comment in comments" :key="comment.commentId" class="comment">
        <div class="comment-header">
          <span class="author">{{ comment.username }}</span>
          <span class="date">
            {{ formatDate(comment.publishingDate.toString()) }}
          </span>

          <div class="comment-buttons">
            <button
              v-if="
                userRole === 'admin' &&
                comment.commentContent !== 'Comment has been deleted by an admin'
              "
              @click="deleteComment(comment)"
            >
              Delete
            </button>

            <button
              v-if="
                userRole !== 'admin' &&
                comment.commentContent !== 'Comment has been deleted by an admin'
              "
              @click="openReportDialog(comment)"
            >
              Rapporteer
            </button>
          </div>
        </div>

        <div class="comment-content">
          {{ comment.commentContent }}
        </div>

        <!-- 🔽 Report dialog extracted -->
        <ReportComponent
          v-if="reportingCommentId === comment.commentId"
          :comment-id="comment.commentId"
          @close="reportingCommentId = null"
        />
      </div>
    </div>

    <!-- Pagination Controls -->
    <div class="pagination-controls" v-if="totalPages > 1">
      <button :disabled="currentPage === 0" @click="loadComments(currentPage - 1)">Previous</button>

      <span class="page-info"> Page {{ currentPage + 1 }} of {{ totalPages }} </span>

      <button :disabled="currentPage >= totalPages - 1" @click="loadComments(currentPage + 1)">
        Next
      </button>
    </div>
  </div>
</template>

<style scoped>
.comment {
  border: 1px solid #ddd;
  border-radius: 8px;
  padding: 10px;
  margin: 10px;
  background-color: #0058a8;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  color: white;
}

.comment-content {
  color: white;
}


@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(-4px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

</style>
