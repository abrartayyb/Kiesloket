<script setup lang="ts">
import { useRoute } from 'vue-router'
const route = useRoute()
const postId = route.params.id
</script>

<template>
  <div class="container">
    <h1>Post #{{ postId }}</h1>
    <p>This is the detail page for post {{ postId }}.</p>
  </div>
</template>

