<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { PostResponseDto } from '@/dto/response/postResponseDto'
import { createPost, getPostCards } from '@/service/postCardService'


const posts = ref<PostResponseDto[]>([]);
const product = ref<PostResponseDto | null>(null);
const title = ref("");
const content = ref("");
const success = ref<boolean | null>(null);
const errorMessage = ref("");

// Load existing posts
onMounted(async () => {
  try {
    posts.value = await getPostCards();
  } catch (err) {
    console.error("Error loading posts:", err);
  }
});

async function send() {
  try {
    product.value = await createPost(title.value, content.value, "admin");

    success.value = true;
    errorMessage.value = "";
  } catch (err: any) {
    success.value = false;
    errorMessage.value = err.message || "Post niet opgeslagen.";
  }
}
</script>

<template>
  <h1 class="title">Kiesloket - Nieuwe Post</h1>
  <br />

  <div class="form-container">
    <label>Titel:</label>
    <input v-model="title" />

    <label>Inhoud:</label>
    <textarea v-model="content"></textarea>

    <button @click="send">Verstuur</button>

    <p v-if="success === true" class="success">Post opgeslagen!</p>
    <p v-if="success === false" class="error">{{ errorMessage }}</p>
  </div>
</template>


<style scoped>
.form-container {
  background: #0058A8;
  padding: 6rem;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  gap: 1rem;
  max-width: 900px;
  margin: 0 auto;
  margin-bottom: 10rem;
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
  max-width: 900px;
  margin: 2rem auto 1rem;
}
</style>
