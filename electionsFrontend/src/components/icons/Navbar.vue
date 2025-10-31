<script setup lang="ts">
// eslint-disable-next-line vue/multi-word-component-names
defineOptions({name: "Navbar"})

import {SessionService} from '@/service/sessionService'
import {ref, onMounted} from 'vue'

const isAuthenticated = ref(false)

onMounted(() => {
  // Check authentication state on component mount
  isAuthenticated.value = SessionService.isAuthenticated()
})

const handleLogout = async () => {
  await SessionService.logout()
  isAuthenticated.value = false
}
</script>

<template>
  <header class="page-header">
    <nav class="nav">
      <!--    link to the home through the logo-->
      <RouterLink to="/" class="logo-link">
        <img src="@/assets/Kiesloket.logo.png" alt="logo" class="logo">
      </RouterLink>

      <!--  the navbar and the searchbar  -->
      <div class="navbar">
        <input class="search" type="text" placeholder="zoeken..">
        <!-- Only show if the user has an active session-->
        <div class="auth-links">
          <template v-if="isAuthenticated">
            <RouterLink to="/about" class="navbar-link">Profiel</RouterLink>
            <button @click="handleLogout" class="navbar-link logout-btn">Uitloggen</button>
          </template>
          <!-- Show if user does not have an active session -->
          <template v-else>
            <RouterLink to="/login" class="navbar-link">Inloggen</RouterLink>
            <RouterLink to="/signup" class="navbar-link">Registreren</RouterLink>
          </template>
        </div>
      </div>
    </nav>
  </header>
</template>

<style scoped>
.page-header {
  border-bottom: 1px solid #e9ecef;
  background: #fff;
}

.nav {
  max-width: 1100px;
  margin: 0 auto;
  padding: .75rem 1rem;
  display: flex;
  align: center;
  justify-content: space-between;
  gap: 1rem;
}

.logo {
  height: 44px;
  display: block;
  margin-right: 80px
}

.navbar {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.auth-links {
  display: flex;
  align-items: center;
  gap: 1rem;
  margin-left: 1rem;
}

.navbar-link {
  color: #333;
  text-decoration: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  transition: background-color 0.2s;
}

.navbar-link:hover {
  background-color: #f0f0f0;
}

.logout-btn {
  background: none;
  border: none;
  cursor: pointer;
  font: inherit;
  padding: 0.5rem 1rem;
  color: #dc3545;
}

.navbar-link {
  text-decoration: none;
  margin-top: 20px;
}

.search {
  padding: .5rem .75rem;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
}

</style>
