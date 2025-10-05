<script setup lang="ts">


import { ref, onMounted } from 'vue'
import type { PostResponseDto } from '@/dto/post.dto'

const posts = ref<PostResponseDto[] | null>(null)

async function getAllPosts() {
  const res = await fetch('http://localhost:8080/api/GetAllPost')
  if (res.ok) {
    posts.value = await res.json()
  } else {
    console.error('Failed to fetch posts')
  }
}

onMounted(() => {
  getAllPosts()
})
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
