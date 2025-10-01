<script setup lang="ts">
defineProps<{
  post: {
    id: number
    title: string
    body: string
  }
}>()
</script>

<template>
  <div class="post">
    <h3>{{ post.title }}</h3>
    <p>{{ post.body }}</p>
  </div>
</template>

<style scoped></style>
