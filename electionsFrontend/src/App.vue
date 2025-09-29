<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
</script>

<template>
  <div class="page">
    <header class="site-header">
      <RouterLink to="/" class="brand">My Vue Website</RouterLink>
      <nav class="nav">
        <RouterLink to="/">Home</RouterLink>
        <RouterLink to="/about">About</RouterLink>
        <RouterLink to="/contact">Contact</RouterLink>
      </nav>
    </header>

    <main class="container">
      <RouterView />
    </main>

    <footer class="site-footer">
      <p>© 2025 My Vue Website</p>
    </footer>
  </div>
</template>

<style scoped>
.page { min-height: 100svh; display: grid; grid-template-rows: auto 1fr auto; }
.site-header {
  display:flex; align-items:center; justify-content:space-between;
  padding: 1rem 1.25rem; border-bottom: 1px solid #e9ecef;
}
.brand { font-weight:700; text-decoration:none; }
.nav { display:flex; gap:.75rem; }
.nav a { text-decoration:none; opacity:.9; }
.nav a.router-link-active { text-decoration:underline; }

.container { max-width: 1100px; margin: 0 auto; padding: 2rem 1.25rem; }

.site-footer { border-top:1px solid #e9ecef; padding: 1rem 1.25rem; text-align:center; }
</style>
