<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getPostDetail } from '@/service/forumService.ts'

const route = useRoute()
const postId = route.params.id as string

const title = ref('')
const content = ref('')
const publishingDate = ref('')
const publishedBy = ref ('')


onMounted(async () => {
  const data = await getPostDetail(postId)
  if (data) {
    title.value = data.title
    content.value = data.content
    publishingDate.value = data.publishingDate
    publishedBy.value = data.publishedBy
  }
})
</script>

<template>
  <div class="post">
    <h3 class="title">{{ title }}</h3>
    <p>{{ content }}</p>
    <p> {{publishingDate.slice(0, 10)}}</p>
    <p> {{publishedBy}}</p>
  </div>
</template>

<style scoped></style>
