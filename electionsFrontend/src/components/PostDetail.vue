<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getPostDetail } from '@/service/forumService.ts'

const route = useRoute()
const postId = route.params.id as string

const title = ref('')
const content = ref('')
const publishedAt = ref('')
const publishedBy = ref('')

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
  <div class="post-container">
    <div class = detail-container>
      <h3 class="title">{{ title }}</h3>
      <p class="content">{{ content }}</p>
      <p class="date">Post datum: {{ publishedAt.slice(0, 10) }}</p>
      <p class="author">Gepubliceerd door: {{ publishedBy }}</p>
    </div>
  </div>
</template>

<style scoped>

.post-container{
  height:100%;
  width:100%;


}
.detail-container{

  margin: 2%;
  margin-top: 1%;
  background: dodgerblue;
  color: white;
  border-radius: 16px;
  padding: 2rem;
  box-shadow: 0 8px 24px rgba(0, 0, 0, .08);  border: solid;
  //border-width: thin;

  //width: 60%;
}

.title{
margin: auto;
  margin-top: 1%;
  text-align: center;

}

.content{

  margin: auto;
  margin-top: 2%;
  text-align: center;
}

.date{
margin: auto;
  margin-top: 2%;
  text-align: center;
}

.author{
margin: auto;
  text-align: center;
  margin-bottom: 1%;
}


</style>
