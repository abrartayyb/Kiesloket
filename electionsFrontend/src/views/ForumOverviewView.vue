<template>
  <div class="page">
    <!-- Header -->
    <header class="site-header">
      <a href="/" class="brand">Kiesloket</a>
      <nav class="nav">
        <a href="/">Home</a>
        <a href="/over">Over</a>
        <a href="/contact">Contact</a>
      </nav>
    </header>

    <!-- Main Content -->
    <main class="container forum-overview">
      <div class="board">Forum Overview</div>
      <div class="questionboard">
        <div class="post" id="post">
          <router-link
            v-for="post in posts"
            :key="post.id"
            :to="`/posts/${post.id}`"
            class="post-link"
          >
            <PostCard :post="post" />
          </router-link>
        </div>
      </div>
    </main>

    <!-- Footer -->
    <footer class="site-footer">
      © 2025 Kiesloket. Alle rechten voorbehouden.
    </footer>
  </div>
</template>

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

<style scoped>
.page {
  min-height: 100svh;
  display: grid;
  grid-template-rows: auto 1fr auto;
}

.site-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 1rem 1.25rem;
  border-bottom: 1px solid #e9ecef;
}

.brand {
  font-weight: 700;
  text-decoration: none;
  font-size: 1.25rem;
  color: inherit;
}

.nav {
  display: flex;
  gap: 0.75rem;
  margin-left: 800px; /* Optional: adjust if too rigid */
}

.nav a {
  text-decoration: none;
  opacity: 0.9;
  color: inherit;
}

.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 2rem 1.25rem;
}

.site-footer {
  border-top: 1px solid #e9ecef;
  padding: 1rem 1.25rem;
  text-align: center;
}

.logo {
  max-width: 110px;
  margin: auto;
  padding: 2rem 1.25rem;
  position: absolute;
  left: 0;
  top: 0;
  bottom: 745px;
}

/* Content-specific styles */
.board {
  font-size: 1.5rem;
  font-weight: bold;
  margin-bottom: 1rem;
}

.questionboard {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}
.post-link {
  text-decoration: none;
  color: inherit;
  display: block;
}
</style>
