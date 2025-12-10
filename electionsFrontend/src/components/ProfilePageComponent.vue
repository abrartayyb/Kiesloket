<script setup lang="ts">
import {ref} from "vue";
import {onMounted} from "vue";
import {getProfilePage} from '@/service/profilePageService';
import type { profileResponseDto } from '@/dto/response/profileResponseDto.ts'

const profile = ref<profileResponseDto| null>(null);
const loading = ref(true);
const errorMessage = ref("");

onMounted(async () => {
  try {

  const data = await getProfilePage();

  if (!data) {
    errorMessage.value = "kan profiel niet laden"
  } else {
    profile.value = data;
  }

}catch(error) {
    console.error("Fout bij ophalen van gebruikers gegevens ",error)
    errorMessage.value = "Fout bij ophalen profiel gegevens"
  }
  loading.value = false;
});

</script>

<template>

<div class="profile-container">
  <h1>Mijn profiel</h1>
  <!--v-if: this element is shown ONLYYY if the condition is true-->
  <div v-if="loading">
    <p>Profiel wordt geladen...</p>
  </div>
  <!--v-else-if: this is checked only if the v-if above was false.
   if this condition is true, this element is shown-->
  <div v-else-if="errorMessage">
    <p class="error">{{errorMessage}}</p>
  </div>


    <!--v-else: this is shown only if all conditions above are false-->
    <div v-else-if="profile" class="profile-box">
      <p><strong>Gebruikersnaam:</strong> {{ profile.username }}</p>
      <p><strong>Email:</strong> {{ profile.email }}</p>
      <p><strong>Geboortedatum:</strong> {{ profile.dateOfBirth }}</p>
      <p><strong>Rol:</strong> {{ profile.role }}</p>
    </div>

</div>
</template>

<style scoped>
.profile-container{
  padding: 2rem;
}

.profile-box{
  background: #f5f5f5;
  padding: 1.5rem;
  border-radius: 10px;
}

.error{
  color: red;
  font-weight: bold;
}

</style>
