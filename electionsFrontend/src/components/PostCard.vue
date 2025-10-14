<script setup lang="ts">

import {ref} from 'vue'
import type {PostResponseDto} from '@/dto/post.dto'

/**
 *  ref: https://w3collective.com/fetch-display-api-data-vue/
 *  ref:https://jasonwatmore.com/vue-3-http-post-request-examples
 *  ref: https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API/Using_Fetch
 *Simple form that binds title and content with v-model.
 *On click, it POSTs the data to [http://localhost:8080/api/createPost](http://localhost:8080/api/createPost) as JSON and waits for the response.
 *If successful, it saves the returned post in `product` and shows the saved ID, title, and content.
 * @author: Abrar
 */


const title = ref('')
const content = ref('')
const statusMsg = ref('')

async function send() {
  statusMsg.value = '' // make empty
  const payload = {title: title.value, content: content.value, publishedBy: 'admin'}

  try {
    const res = await fetch('http://localhost:8080/api/createPost', {
      method: 'POST',
      headers: {'Content-Type': 'application/json'},
      body: JSON.stringify(payload)
    })

    if (res.ok) {
      statusMsg.value = 'Post is opgeslagen.'
      title.value = ''
      content.value = ''
    }
  } catch {
    statusMsg.value = 'Geen verbinding met de server.'
  }
}

</script>
// v-if to check if the data exists
// v-else to display the data and hide the loading text once the data has been fetched.
// v-model binds the form element and the state(two way databinding).

<template>
  <h1 class="title">Kiesloket - Nieuwe Post</h1>


  <div class="form-container">
    <label>Titel:</label>
    <input v-model="title"/>
    <label>Inhoud:

    </label>

    <textarea v-model="content">

  </textarea>

    <button @click="send">Verstuur</button>

    <p v-if="statusMsg">{{ statusMsg }}</p>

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
  max-width: 700px;
  margin: 0 auto;

}

label {
  color: black;
  font-size: 1.4rem;

}

input {
  width: 400px;
  height: 35px;
  font-family: Arial;

}

textarea {
  font-family: Arial;
  height: 50px;
}

button {
  background: #070707;
  color: #faf8f8;
  border: none;
  padding: 0.7rem;
  border-radius: 8px;
  cursor: pointer;
  font-weight: bold;
}

button:hover {
  background: #1c6ed6;
}

.title {
  max-width: 1100px;
  margin: 2rem auto 1rem;
}
</style>

