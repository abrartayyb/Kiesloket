<template>
  <div class="signup-view">
    <LogInComponent/>
  </div>
</template>

<script setup lang="ts">
import LogInComponent from "@/components/LogInComponent.vue";
import Navbar from "@/components/icons/Navbar.vue";
</script>

<style scoped>
.signup-view {
  height: 100vh;
  width: 100vw;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background-color: #f8f9fa;

}
</style>
