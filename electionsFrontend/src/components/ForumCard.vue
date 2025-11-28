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
    <h3 class="title">{{ post.title }}</h3>
    <p class="date"> Gepost op: {{post.publishingDate.slice(0, 10)}}</p>
    <p class="author"> Gepubliceerd door: {{post.publishedBy}}</p>
  </div>
</template>

<style>
.title {
  font-weight: bold;
  font-size: 1.5rem;
}

.post {
  background: #0058A8;
  color: white;
  border-radius: 36px;
  padding: 1rem;
  margin: 1%;
  box-shadow: 0 8px 24px rgba(0, 0, 0, .08);
}

.post * {
  color: white !important;
}

.title {
  margin: auto;
  margin-top: 1%;
  text-align: center;
}

.date {
  margin: auto;
  margin-top: 2%;
  text-align: center;
}

.author {
  margin: auto;
  text-align: center;
  margin-bottom: 1%;
}

.post:hover {
  transform: translateY(-1px);
}

</style>
