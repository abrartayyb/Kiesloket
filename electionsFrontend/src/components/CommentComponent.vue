<script lang="ts">
import { defineComponent, ref, onMounted, watch } from 'vue'
import { CommentService } from '@/service/commentService'
import type { ExistingCommentDto } from '@/dto/response/existingCommentDto'
import { SessionService } from '@/service/sessionService'
import { ReportService } from '@/service/reportService'

type ReportReason =
  | 'SPAM'
  | 'HARASSMENT'
  | 'COPYRIGHT'
  | 'INAPPROPRIATE'
  | 'SELFPROMOTION'
  | 'OTHER'

export default defineComponent({
  name: 'CommentList',
  props: {
    postId: {
      type: Number,
      required: false,
      default: undefined,
    },
  },
  setup(props) {
    const commentService = new CommentService()
    const reportService = new ReportService()

    const comments = ref<ExistingCommentDto[]>([])
    const userRole = ref<string | null>(null)

    const currentPage = ref(0)
    const totalPages = ref(0)
    const pageSize = 10
    const isLoading = ref(false)
    const errorMessage = ref('')

    /* ---------------- REPORT STATE ---------------- */
    const reportingCommentId = ref<number | null>(null)
    const selectedReason = ref<ReportReason | ''>('')
    const reportContent = ref('')

    const reportReasons: ReportReason[] = [
      'SPAM',
      'HARASSMENT',
      'COPYRIGHT',
      'INAPPROPRIATE',
      'SELFPROMOTION',
      'OTHER',
    ]

    /* ---------------- COMMENTS ---------------- */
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
    }

    /* ---------------- REPORTING ---------------- */
    const openReportDialog = (comment: ExistingCommentDto) => {
      reportingCommentId.value = comment.commentId
      selectedReason.value = ''
      reportContent.value = ''
    }

    const submitReport = async () => {
      if (!reportingCommentId.value || !selectedReason.value) return

      const success = await reportService.createReport(
        reportingCommentId.value,
        {
          reportReason: selectedReason.value,
          reportContent: reportContent.value,
        },
      )

      if (success) {
        reportingCommentId.value = null
      } else {
        errorMessage.value = 'Failed to submit report.'
      }
    }
    const cancelReport = () => {
      reportingCommentId.value = null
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

    watch(
      () => props.postId,
      () => {
        loadComments(0)
      },
    )

    return {
      comments,
      userRole,
      currentPage,
      totalPages,
      handlePageChange,
      formatDate,
      deleteComment,
      isLoading,
      errorMessage,

      reportingCommentId,
      selectedReason,
      reportContent,
      reportReasons,
      openReportDialog,
      submitReport,
      cancelReport,
    }
  },
})
</script>

<template>
  <div class="comments-section">
    <h3>Comments</h3>

    <div v-if="isLoading" class="loading">Loading comments...</div>
    <div v-else-if="!postId" class="error">Unable to load comments</div>

    <div v-else class="comments-list">
      <div v-if="comments.length === 0" class="no-comments">
        No comments yet
      </div>

      <div
        v-else
        v-for="comment in comments"
        :key="comment.commentId"
        class="comment"
      >
        <div class="comment-header">
          <span class="author">{{ comment.username }}</span>
          <span class="date">
            {{ formatDate(comment.publishingDate.toString()) }}
          </span>

          <div class="comment-buttons">
            <button
              v-if="userRole === 'admin'
                && comment.commentContent !== 'Comment has been deleted by an admin'"
              @click="deleteComment(comment)"
              class="deleteButton"
            >
              Delete
            </button>

            <button
              v-if="userRole !== 'admin'
                && comment.commentContent !== 'Comment has been deleted by an admin'"
              @click="openReportDialog(comment)"
              class="reportButton"
            >
              Report
            </button>
          </div>
        </div>

        <div class="comment-content">
          {{ comment.commentContent }}
        </div>

        <div
          v-if="reportingCommentId === comment.commentId"
          class="report-dialog"
        >
          <div class="dialog-box">
            <h4>Report Comment</h4>

            <label>
              Reason:
              <br>
              <select v-model="selectedReason">
                <option disabled value="">Select a reason</option>
                <option
                  v-for="reason in reportReasons"
                  :key="reason"
                  :value="reason"
                >
                  {{ reason }}
                </option>
              </select>
            </label>

            <label>
              <br>
              Additional details (optional):
              <br>
              <textarea v-model="reportContent" maxlength="300" />
            </label>

            <div class="dialog-actions">
              <button class="submitReport" @click="submitReport">Submit</button>
              <button class="submitReport" @click="cancelReport">Cancel</button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="pagination-controls" v-if="totalPages > 1">
      <button
        :disabled="currentPage === 0"
        @click="loadComments(currentPage - 1)"
      >
        Previous
      </button>

      <span class="page-info">
        Page {{ currentPage + 1 }} of {{ totalPages }}
      </span>

      <button
        :disabled="currentPage >= totalPages - 1"
        @click="loadComments(currentPage + 1)"
      >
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
  background-color: #0058A8;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  color: white;
}

.comment-content {
  color: white;
}

.report-dialog {
  margin-top: 10px;
  animation: fadeIn 0.2s ease-in-out;
}

.dialog-box {
  background: white;
  padding: 10px;
  border-radius: 6px;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(-4px); }
  to { opacity: 1; transform: translateY(0); }
}
.submitReport {
  align-self: flex-end;
  padding: 8px ;
  margin: 6px;
  background-color: #0058A8;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.2s;
}
</style>
