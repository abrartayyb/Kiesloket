<script setup lang="ts">
defineProps<{
  post: {
    postId: number;
    title: string;
    content: string;
    publishedBy: string;
    publishingDate: string;
  }

}>()
</script>

<template>
  <div class="post">
    <h3>{{ post.title }}</h3>
    <p>{{ post.content }}</p>
    <p> {{post.publishingDate.slice(0, 10)}}</p>
  </div>
</template>

<style scoped></style>
