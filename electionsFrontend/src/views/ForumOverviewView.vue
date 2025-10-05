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
            v-for="post in paginatedPosts"
            :key="post.id"
            :to="`/posts/${post.id}`"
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

    <!-- Footer -->
    <footer class="site-footer">© 2025 Kiesloket. Alle rechten voorbehouden.</footer>
  </div>
</template>

<script lang="ts">
import { computed, defineComponent, onMounted, ref } from 'vue'
import ForumCard from '@/components/ForumCard.vue';

export default defineComponent({
  name: 'ForumOverviewView',
  components: { ForumCard },
  setup() {
    const posts = ref<{ id: number; title: string; body: string }[]>([])
    const currentPage = ref(1)
    const postsPerPage = 11

    const paginatedPosts = computed(() => {
      const start = (currentPage.value - 1) * postsPerPage
      const end = start + postsPerPage
      return posts.value.slice(start, end)
    })

    const totalPages = computed(() => {
      return Math.ceil(posts.value.length / postsPerPage)
    })

    const goToPage = (page: number) => {
      if (page >= 1 && page <= totalPages.value) {
        currentPage.value = page
      }
    }

    onMounted(() => {
      posts.value = [
        {
          id: 1,
          title: `Wat vinden jullie van de lijsttrekkers in Noord-Holland?`,
          body: `Ik vind de lijsttrekkers in Noord-Holland erg interessant.`,
        },
        {
          id: 2,
          title: `Zijn de verkiezingsbeloftes realistisch?`,
          body: `Sommige partijen maken beloftes die lastig uit te voeren zijn.`,
        },
        {
          id: 3,
          title: `Moeten we stemmen op landelijke of lokale thema’s?`,
          body: `Ik twijfel of ik moet stemmen op basis van landelijke onderwerpen of lokale.`,
        },
        {
          id: 4,
          title: `Welke partij is het meest transparant?`,
          body: `Transparantie is belangrijk voor mij. Wat denken jullie?`,
        },
        {
          id: 5,
          title: `Verkiezingen en jongeren: hoe betrekken we ze meer?`,
          body: `Ik zie weinig jongeren die echt betrokken zijn.`,
        },
        {
          id: 6,
          title: `Waarom stemt bijna niemand blanco?`,
          body: `Is blanco stemmen zonde of juist krachtig?`,
        },
        {
          id: 7,
          title: `Wat vinden jullie van digitale stemmen?`,
          body: `Zouden we via DigiD moeten kunnen stemmen?`,
        },
        {
          id: 8,
          title: `Is stemwijzer betrouwbaar genoeg?`,
          body: `Ik twijfel soms aan de resultaten van de stemwijzer.`,
        },
        {
          id: 9,
          title: `Regionale partijen vs landelijke partijen`,
          body: `Welke hebben jullie voorkeur?`,
        },
        {
          id: 10,
          title: `Is opkomstplicht een goed idee?`,
          body: `Moeten we mensen verplichten om te stemmen?`,
        },
      ]
    })


    return {
      posts,
      paginatedPosts,
      currentPage,
      totalPages,
      goToPage,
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
