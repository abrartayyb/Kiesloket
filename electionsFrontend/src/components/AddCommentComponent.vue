<script setup lang="ts">
import {ref} from 'vue'
import {CommentService} from '@/service/commentService'
import {SessionService} from '@/service/sessionService'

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

    const success = await commentService.createComment(
      props.postId,
      {commentContent: commentContent.value.trim()},
    )

    if (success) {
      commentContent.value = ''
      // Emit an event to notify parent that a new comment was added
      emit('commentAdded')
    } else {
      errorMessage.value = 'Failed to post comment.'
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
    <div v-if="SessionService.getToken()" class="commentContainer">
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
  background-color: #007bff;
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
  color: #007bff;
  text-decoration: none;
}

.login-prompt a:hover {
  text-decoration: underline;
}
</style>
