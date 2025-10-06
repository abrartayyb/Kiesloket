<script setup lang="ts">

import PostCard from "@/components/PostCard.vue";
</script>

<template>
<div class="form-container">
  <h1>Kiesloket - Nieuwe Post</h1>
 <PostCard/>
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
