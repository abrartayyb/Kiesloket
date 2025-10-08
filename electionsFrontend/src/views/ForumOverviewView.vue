<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue'
import PostCard from '@/components/PostCard.vue'

export default defineComponent({
  name: 'ForumOverviewView',
  components: { PostCard },
  setup() {
    const posts = ref<{ id: number; title: string; body: string }[]>([])

    onMounted(() => {
      posts.value = [
        {
          id: 1,
          title: `Wat vinden jullie van de lijsttrekkers in Noord-Holland?`,
          body: `Ik vind de lijsttrekkers in Noord-Holland erg interessant.`,
        },

        {
          id: 2,
          title: `Wat vinden jullie van de lijsttrekkers in Noord-Holland?`,
          body: `Ik vind de lijsttrekkers in Noord-Holland erg interessant.`,
        },
      ]
    })

    return {
      posts,
    }
  },
})
</script>

<template>
  <div>
    <div id="contentbox">
      <div class="content" id="content">
        <div class="board">Forum Overview</div>
        <div class="questionboard">
          <div class="post" id="post">
            <PostCard v-for="post in posts" :key="post.id" :post="post" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped></style>
