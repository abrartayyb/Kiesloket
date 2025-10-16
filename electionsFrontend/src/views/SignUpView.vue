<template>
  <div class="signup-view">
    <SignUpComponent/>
  </div>
</template>

<script setup lang="ts">
import SignUpComponent from '@/components/SignUpComponent.vue'
</script>

<style scoped>
.signup-view {
  height: 100vh;
  width: 100vw;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f8f9fa;
}
</style>
