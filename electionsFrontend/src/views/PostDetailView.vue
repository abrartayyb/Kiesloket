<script setup lang="ts">
import { useRoute } from 'vue-router'
import PostDetail from '@/components/PostDetail.vue'
const route = useRoute()
const postId = route.params.id
</script>

<template>
  <div class="container">
    <h1>Post #{{ postId }}</h1>
    <p>This is the detail page for post {{ postId }}.</p>
  </div>
  <post-detail/>
</template>

