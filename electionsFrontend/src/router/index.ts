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
})
