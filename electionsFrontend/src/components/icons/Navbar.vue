<script setup lang="ts">
// eslint-disable-next-line vue/multi-word-component-names
defineOptions({name: "Navbar"})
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
        <RouterLink to="/about" class="navbar-link">Profiel</RouterLink>
        <input class="search" type="text" placeholder="zoeken..">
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
  align-item: center;
  gap: 1rem;
  margin-left: 800px;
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
