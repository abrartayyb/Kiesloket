<script setup lang="ts">
import {ref, computed} from 'vue'
import {CommentService} from '@/service/commentService'
import {SessionService, authenticatedFetch} from '@/service/sessionService'
import {API_CONFIG} from '@/config/api'

const props = defineProps<{
  postId: number
}>()

const emit = defineEmits<{
  (e: 'commentAdded'): void
}>()

const commentContent = ref('')
const errorMessage = ref('')
const isSubmitting = ref(false)

const commentService = new CommentService()
const sessionService = new SessionService()

const isLoggedIn = computed(() => !!SessionService.getToken())

const submitComment = async () => {
  if (!commentContent.value.trim()) {
    errorMessage.value = 'Please enter a comment'
    return
  }

  const token = SessionService.getToken()
  if (!token) {
    errorMessage.value = 'Please log in to comment'
    return
  }

  try {
    isSubmitting.value = true
    errorMessage.value = ''

    const response = await authenticatedFetch(`${API_CONFIG.BACKEND_URL}/api/addComment/${props.postId}`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({commentContent: commentContent.value.trim()})
    })

    if (response.ok) {
      commentContent.value = ''
      emit('commentAdded')
    } else {
      // Parse backend error response
      try {
        const errorData = await response.json()
        if (errorData && typeof errorData === 'object' && 'message' in errorData && typeof errorData.message === 'string') {
          errorMessage.value = errorData.message
        } else if (typeof errorData === 'string') {
          errorMessage.value = errorData
        } else {
          errorMessage.value = 'Failed to post comment.'
        }
      } catch {
        errorMessage.value = 'Failed to post comment.'
      }
    }
  } catch (error) {
    errorMessage.value = 'An error occurred while posting your comment.'
    console.error('Error posting comment: ', error)
  } finally {
    isSubmitting.value = false
  }
}
</script>

<template>
  <div class="add-comment-section">
    <h3>Contribute to the discussion!</h3>
    <div v-if="isLoggedIn" class="commentContainer">
      <p v-if="errorMessage" class="errorMessage">{{ errorMessage }}</p>
      <textarea
        v-model="commentContent"
        class="commentContent"
        placeholder="Write your comment here..."
        :disabled="isSubmitting"
      ></textarea>
      <button
        class="submitComment"
        @click="submitComment"
        :disabled="isSubmitting"
      >
        {{ isSubmitting ? 'Submitting...' : 'Submit' }}
      </button>
    </div>
    <div v-else class="login-prompt">
      <p>Please
        <router-link to="/login">log in</router-link>
        to comment.
      </p>
    </div>
  </div>
</template>

<style scoped>
.add-comment-section {
  margin: 20px 0;
}

.commentContainer {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 10px;
  margin: 10px;
}

.commentContent {
  width: 100%;
  min-height: 100px;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  resize: vertical;
}

.errorMessage {
  color: #dc3545;
  margin: 0;
  font-size: 0.9em;
}

.submitComment {
  align-self: flex-end;
  padding: 8px 16px;
  background-color: #0058A8;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.2s;
}

.submitComment:hover:not(:disabled) {
  background-color: #0056b3;
}

.submitComment:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.login-prompt {
  text-align: center;
  padding: 1rem;
  background-color: #f8f9fa;
  border-radius: 4px;
  border: 1px solid #ddd;
}

.login-prompt a {
  color: #0058A8;
  text-decoration: none;
}

.login-prompt a:hover {
  text-decoration: underline;
}
</style>
