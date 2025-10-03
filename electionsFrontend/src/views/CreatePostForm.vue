<script setup lang="ts">
//ref:https://jasonwatmore.com/vue-3-http-post-request-examples?utm_source=chatgpt.com
import { ref } from 'vue'
import type {PostCreateDto} from "@/dto/post.dto.ts";

const title = ref('')
const content = ref('')

// value
const product = ref<PostCreateDto | null>(null)
const requestOptions = {
  method: 'POST',
  headers:{'content-type': 'application/json'},
  body: JSON.stringify(<PostCreateDto>{
    title: 'mijn eerste post',
    content: 'dit is de inhoud'
  })
}

// fetch when the components loades
fetch('http://localhost:8080/api/posts', requestOptions)
  .then(response => response.json())
  .then(data => product.value = data)


</script>

<template>
<div class="form-container">
  <label for="titel">Titel</label>
  <input id="title" type="text" placeholder="titel invoeren.."/>

  <label for="content">Inhoud</label>
  <textarea id="content" placeholder="Inhoud invoer"></textarea>
  <!-- the btn -->
  <!-- @click="verstuur" -->
  <button >Verstuur</button>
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
