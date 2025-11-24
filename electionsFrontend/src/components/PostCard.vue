<script setup lang="ts">

import {ref} from 'vue'
import type {PostResponseDto} from '@/dto/post.dto'
import {authenticatedFetch} from "@/service/sessionService.ts";

/**
 *  ref: https://w3collective.com/fetch-display-api-data-vue/
 *  ref:https://jasonwatmore.com/vue-3-http-post-request-examples
 *  Simple form that binds title and content with v-model.
 *  On click, it POSTs the data to [http://localhost:8080/api/createPost](http://localhost:8080/api/createPost) as JSON and waits for the response.
 *  If successful, it saves the returned post in `product` and shows the saved ID, title, and content.
 *  @author: Abrar
 */


const product = ref<PostResponseDto | null>(null)
const title = ref('')
const content = ref('')
const success = ref<boolean | null>(null)
const errorMessage = ref('')

async function send() {
  const payload = {title: title.value, content: content.value, publishedBy: 'admin'}

  const requestOptions = {
    method: 'POST',
    headers: {'Content-Type': 'application/json'},
    body: JSON.stringify(payload)
  }

  try {
    const res = await authenticatedFetch("http://localhost:8080/api/createPost", requestOptions)
    if (res.ok) {
      product.value = await res.json()
      success.value = true
      errorMessage.value = ''
    } else {
      success.value = false
      // Try to parse error message from backend
      try {
        const errorData = await res.json()
        if (errorData && typeof errorData === 'object' && 'message' in errorData && typeof errorData.message === 'string') {
          errorMessage.value = errorData.message
        } else if (typeof errorData === 'string') {
          errorMessage.value = errorData
        } else {
          errorMessage.value = 'Post niet opgeslagen.'
        }
      } catch {
        errorMessage.value = 'Post niet opgeslagen.'
      }
    }
  } catch {
    success.value = false
    errorMessage.value = 'Network error. Please check your connection.'
  }
}

</script>
// v-if to check if the data exists
// v-else to display the data and hide the loading text once the data has been fetched.
// v-model binds the form element and the state(two way databinding).

<template>
  <h1 class="title">Kiesloket - Nieuwe Post</h1>
  <br>
  <div class="form-container">
    <label>Titel:</label>
    <input v-model="title"/>
    <label>Inhoud:

    </label>

    <textarea v-model="content">

  </textarea>

    <button @click="send">Verstuur</button>

    <p v-if="success === true" class="success">Post opgeslagen!</p>
    <p v-else-if="success === false" class="error">{{ errorMessage || 'Post niet opgeslagen.' }}</p>

  </div>
</template>


<style scoped>
.form-container {
  background: dodgerblue;
  padding: 6rem;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  gap: 1rem;
  margin-left: 220px;
  margin-right: 220px;
}

label {
  color: black;
  font-size: 1.4rem;
}

input {
  width: 100%;
  max-width: 900px;
  padding: 0.6rem;
  font-family: Arial, sans-serif;
  font-size: 1rem;
  border-radius: 6px;
  border: 1px solid #ccc;
}

textarea {
  width: 100%;
  max-width: 900px;
  height: 120px;
  font-family: Arial, sans-serif;
  border-radius: 6px;
  border: 1px solid #ccc;
  padding: 0.6rem;
  font-size: 1rem;
}

button {
  background: #070707;
  color: #faf8f8;
  border: none;
  padding: 0.7rem;
  border-radius: 8px;
  cursor: pointer;
  font-weight: bold;
  width: 200px;
  align-self: center;
}

button:hover {
  background: #1c6ed6;
}

.title {
  padding-left: 220px;
}
</style>

