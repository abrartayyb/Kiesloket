<template>
  <div class="page">
    <navbar />
    <main class="container forum-overview">
      <div class="board">Forum Overview</div>
      <RouterLink to="/post" class="btn">Posten</RouterLink>
      <br>
      <br>
      <div class="questionboard">
        <input type="text" v-model="input" placeholder="Zoek voor een post..." class="search-input" />

        <div class="item error" v-if="input.length > 2 && filteredPosts.length === 0">
          <p>No results found!</p>
        </div>

        <div v-if="posts.length === 0 && !input">Loading posts...</div>

        <div class="post" id="post">
          <router-link
            v-for="post in paginatedPosts"
            :key="post.postId"
            :to="`/posts/${post.postId}`"
            class="post-link"
          >
            <ForumCard :post="post" />
          </router-link>
        </div>

        <div class="pagination">
          <button @click="goToPage(currentPage - 1)" :disabled="currentPage === 1">Vorige</button>

          <button
            v-for="page in totalPages"
            :key="page"
            @click="goToPage(page)"
            :class="{ active: page === currentPage }"
          >
            {{ page }}
          </button>

          <button @click="goToPage(currentPage + 1)" :disabled="currentPage === totalPages">
            Volgende
          </button>
        </div>
      </div>
    </main>

    <footer class="site-footer">© 2025 Kiesloket. Alle rechten voorbehouden.</footer>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, computed, onMounted, watch } from 'vue'
import ForumCard from '@/components/ForumCard.vue'
import Navbar from '@/components/icons/Navbar.vue'

export default defineComponent({
  name: 'ForumOverviewView',
  components: { Navbar, ForumCard },
  setup() {
    /**
     * Pagination of forumoverview page, dictates how many posts are displayed per page based on filter and rounds it up.
     */
    const posts = ref<{ postId: number; title: string; content: string; publishedBy: string;
      publishingDate: string; }[]>([])
    const currentPage = ref(1)
    const postsPerPage = 8

    const paginatedPosts = computed(() => {
      const start = (currentPage.value - 1) * postsPerPage
      const end = start + postsPerPage
      return filteredPosts.value.slice(start, end)
    })

    const totalPages = computed(() => {
      return Math.ceil(filteredPosts.value.length / postsPerPage)
    })

    const goToPage = (page: number) => {
      if (page >= 1 && page <= totalPages.value) {
        currentPage.value = page
      }
    }

    /**
     * Script for search function in the forum overview, filters the posts and is not case-sensitive.
     */
    const input = ref('')

    watch(input, () => {
      currentPage.value = 1
    })

    const filteredPosts = computed(() => {
      if (input.value.length <= 2) return posts.value
      const search = input.value.toLowerCase()
      return posts.value.filter((post) => {
        const title = post.title?.toLowerCase() ?? ''
        const content = post.content?.toLowerCase() ?? ''
        return title.includes(search) || content.includes(search)
      })
    })

    /**
     * Get allAllPosts API request sends a request  to the backend to get post values in json format.
     */
    async function getAllPosts() {
      try {
        const res = await fetch('http://localhost:8080/api/GetAllPost')
        if (!res.ok) {
          console.error('Fetch failed with status:', res.status)
          return
        }

        const data = await res.json()
        console.log('Fetched posts:', data)
        posts.value = data
      } catch (error) {
        console.error('Fetch error:', error)
      }
    }

    onMounted(() => {
      getAllPosts()
    })

    return {
      posts,
      paginatedPosts,
      currentPage,
      totalPages,
      goToPage,
      input,
      filteredPosts,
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

.nav a {
  text-decoration: none;
  opacity: 0.9;
  color: inherit;
}

.container {
  width: 100%;
  max-width: 1100px;
  margin: 0 auto;
  padding: 2rem 1.25rem;
  box-sizing: border-box;
}

.site-footer {
  border-top: 1px solid #e9ecef;
  padding: 1rem 1.25rem;
  text-align: center;
}

.board {
  font-size: 1.5rem;
  font-weight: bold;
  margin-bottom: 1rem;
}

.questionboard {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  min-height: 60vh;
}
.post-link {
  text-decoration: none;
  color: inherit;
  display: block;
}
.pagination {
  display: flex;
  gap: 0.5rem;
  margin-top: 2rem;
  justify-content: center;
  flex-wrap: wrap;
}

.pagination button {
  padding: 0.5rem 1rem;
  border: 1px solid #ccc;
  background: #f8f9fa;
  cursor: pointer;
  border-radius: 4px;
  transition: background 0.2s;
}

.pagination button:hover:not(:disabled) {
  background: #e2e6ea;
}

.pagination button.active {
  font-weight: bold;
  background: #dee2e6;
}

.pagination button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
