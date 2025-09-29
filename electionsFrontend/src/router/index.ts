import { createRouter, createWebHistory } from 'vue-router'

const HomeView = () => import('../views/HomeView.vue')
const Simple = (name: string) => ({
  name: `${name}Page`,
  render: () => h('div', { style: 'padding:1rem' }, `${name} page coming soon…`)
})

import { h } from 'vue'

const routes = [
  { path: '/', name: 'home', component: HomeView },
  { path: '/about', name: 'about', component: Simple('About') },
  { path: '/contact', name: 'contact', component: Simple('Contact') },
]

export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior: () => ({ top: 0 }),
})
