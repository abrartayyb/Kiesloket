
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
  {path: '/form-container',
      name: 'form-container', component: () => import('../views/CreatePostForm.vue'),
  },
]
export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior: () => ({ top: 0 }),
})







// import { createRouter, createWebHistory } from 'vue-router'
// import HomeView from '../views/HomeView.vue'
//
// const router = createRouter({
//   history: createWebHistory(import.meta.env.BASE_URL),
//   routes: [
//     {
//       path: '/',
//       name: 'home',
//       component: HomeView,
//     },
//     {
//       path: '/about',
//       name: 'about',
//       // route level code-splitting
//       // this generates a separate chunk (About.[hash].js) for this route
//       // which is lazy-loaded when the route is visited.
//       component: () => import('../views/AboutView.vue'),
//     },
//     {
//       path: '/form-container',
//       name: 'form-container',
//
//     component: () => import('../components/icons/CreatePostForm.vue'),
//     },
//   ],
// })
//
// export default router
