<script setup lang="ts">
//ref:https://jasonwatmore.com/vue-3-http-post-request-examples?utm_source=chatgpt.com
// ref: https://w3collective.com/fetch-display-api-data-vue/?utm_source=chatgpt.com

import { ref } from 'vue'
import type { PostCreateDto, PostResponseDto } from '@/dto/post.dto'

const product = ref<PostResponseDto | null>(null)
const title = ref('')
const content = ref('')
const publishedBy = ref('')

async function send() {
  const payload = { title: title.value, content: content.value, publishedBy: 'admin' }

  const requestOptions = {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  }

  const res = await fetch('http://localhost:8080/api/posts', requestOptions)
  if (res.ok) {
    product.value = await res.json()
  }
}
</script>

// v-if to check if the data exists
// v-else to display the data and hide the loading text once the data has been fetched.
<template>
  <label>Titel</label>
  <input v-model="title" />

  <label>Inhoud</label>
  <textarea v-model="content"></textarea>

  <button @click="send">Verstuur</button>

  <p v-if="product"> opgeslagen ID: {{ product.idPost }}</p>

  <div v-if="product">
    <h3>{{ product.title }}</h3>
    <p>{{ product.content }}</p>
  </div>
</template>

<style scoped>
.form-container {
  background: dodgerblue;
  padding: 9rem;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  gap: 1rem;
  margin-left: 100px;

}
label {
  color: black;
}

input {
  width: 400px;

}
button{
  background: deepskyblue;
  color: white;
  border: none;
  padding: 0.7rem;
  border-radius: 8px;
  cursor: pointer;
  font-weight: bold;
}

button:hover {
  background:#1c6ed6;
}

</style>
