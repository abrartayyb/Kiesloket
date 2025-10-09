import { createRouter, createWebHistory } from 'vue-router'
import { h } from 'vue'

// Lazy-loaded views
const HomeView = () => import('../views/HomeView.vue')
const PartyPage = () => import('../views/PartypageView.vue')
const AboutView = () => import('../views/AboutView.vue')
const ForumOverviewView = () => import('../views/ForumOverviewView.vue')
const PostCard = () => import('../components/PostCard.vue')


// Define routes
const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
  },
  {
    path: '/partijen',
    name: 'partypage',
    component: PartyPage,
  },
  {
    path: '/about',
    name: 'about',
    component: AboutView, // or use: component: Simple('Profiel') if AboutView not ready
  },
  {
    path: '/forumOverview',
    name: 'forumOverview',
    component: ForumOverviewView,
  },
  {
    path: '/post',
    name: 'createPostForm',
    component: PostCard,
  }
]

// Create and export router
export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior: () => ({ top: 0 }),
import { h } from 'vue'

const routes = [
  { path: '/', name: 'home', component: HomeView },
  { path: '/about', name: 'about', component: Simple('Profiel') },
  {
    path: '/forumOverview',
    name: 'forumOverview',
    component: () =>  import('../views/ForumOverviewView.vue')
    },
  {
    path: '/posts/:id',
    name: 'PostDetail',
    component: () => import('@/views/PostDetailView.vue')
  },

  {path: '/form-container',
    name: 'form-container', component: () => import('../views/CreatePostForm.vue'),
  },
]


export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior: () => ({ top: 0 }),
})

export default router
