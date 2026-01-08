import {createRouter, createWebHistory} from 'vue-router'

// Lazy-loaded views
const HomeView = () => import('../views/HomeView.vue')
const PartyPage = () => import('../views/PartypageView.vue')
const AboutView = () => import('../views/AboutView.vue')
const ForumOverviewView = () => import('../views/ForumOverviewView.vue')
const PostCard = () => import('../components/PostCard.vue')
const PostDetailView = () => import('../views/PostDetailView.vue')
const MunicipalityMapView = () => import('../views/MunicipalityMapView.vue')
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
    component: AboutView,
  },
  {
    path: '/forum',
    name: 'forumOverview',
    component: ForumOverviewView,
  },
  {
    path: '/post',
    name: 'createPostForm',
    component: PostCard,
  },
  {
    path: '/posts/:id',
    name: 'PostDetail',
    component: PostDetailView,
  },
  {
    path: '/logIn',
    name: 'login',
    component: () => import('../views/LogInView.vue'),
  },
  {
    path: '/municipalityMap',
    name: 'municipalitymap',
    component: MunicipalityMapView,
  },
  {
    path: '/signUp',
    name: 'signup',
    component: () => import('../views/SignUpView.vue'),
  },
  {
    path:'/partyVotesResult',
    name: 'partyVotesResult',
    component: () => import('../views/PartyVotesResultView.vue'),
  },
  {
    path: '/results-visualization',
    name: 'resultsVisualization',
    component: () => import('../views/ElectionResultsVisualizationView.vue'),
  },
  {
    path:'/profilePage',
    name: 'profilePage',
    component: () => import('../views/ProfilePageView.vue'),

  },
]

// Create and export router
const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior: () => ({top: 0}),
})

export default router
