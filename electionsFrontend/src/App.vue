<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
</script>

<template>
  <div class="page">
    <header class="site-header">

      <nav class="nav">
        <RouterLink to="/" class="logo-link"><img src="@/assets/Kiesloket.logo.png" alt="Logo" class="logo"/> </RouterLink>

        <RouterLink to="/about">Profiel</RouterLink>
        <input type="text" placeholder="Zoeken..."/>
      </nav>
    </header>

    <main class="container">
      <RouterView />
    </main>

    <footer class="site-footer">
      <p>© 2025 Onze Kies Loket website</p>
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
.nav { display:flex; gap:.75rem; margin-left: 800px }
.nav a { text-decoration:none; opacity:.9; }

.container { max-width: 1100px; margin: 0 auto; padding: 2rem 1.25rem; }

.site-footer { border-top:1px solid #e9ecef; padding: 1rem 1.25rem; text-align:center; }

.logo {max-width: 110px; margin: auto; padding: 2rem 1.25rem; position: absolute; left: 0; top: 0; bottom: 745px; }
</style>
