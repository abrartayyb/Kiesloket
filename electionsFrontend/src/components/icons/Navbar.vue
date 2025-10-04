<script setup lang="ts">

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

</style>
