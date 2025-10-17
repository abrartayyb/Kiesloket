<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getPostDetail } from '@/service/forumService.ts'

const route = useRoute()
const postId = route.params.id as string

const title = ref('')
const content = ref('')
const publishedAt = ref('')
const publishedBy = ref ('')


onMounted(async () => {
  const data = await getPostDetail(postId)
  if (data) {
    title.value = data.title
    content.value = data.content
    publishedAt.value = data.publishedAt
    publishedBy.value = data.publishedBy
  }
})
</script>

<template>
  <div class="post">
    <h3 class="title">{{ title }}</h3>
    <p> {{ content }}</p>
    <p> Post datum: {{publishedAt.slice(0, 10)}}</p>
    <p> Gepubliceerd door: {{publishedBy}}</p>
  </div>
</template>

<style scoped>

</style>
