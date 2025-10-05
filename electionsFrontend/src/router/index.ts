import { createRouter, createWebHistory } from 'vue-router'

const HomeView = () => import('../views/HomeView.vue')
const Simple = (name: string) => ({
  name: `${name}Page`,
  render: () => h('div', { style: 'padding:1rem' }, `${name} page coming soon…`)
})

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
