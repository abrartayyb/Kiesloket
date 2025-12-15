<script setup lang="ts">
import {profileResponseDto} from '@/dto/response/profileResponseDto';
import {profileRequestDto} from '@/dto/request/profileRequestDto';
import {ref} from "vue";
import {onMounted} from "vue";
import {getProfilePage, updateProfilePage} from '@/service/profilePageService';

const profile = ref<profileResponseDto| null>(null);
const update = ref<profileRequestDto| null>(null);
const password= ref("");
const email= ref("");
const successMessage= ref("");
const loading = ref(true);
const errorMessage = ref("");

onMounted(async () => {
  try {

  const data = await getProfilePage();
  profile.value = data;

  // preload email into input field
  email.value= data.email;
  if (!data) {
    errorMessage.value = "kan profiel niet laden"
  } else {
    profile.value = data;
  }

}catch(error) {
    errorMessage.value = "Fout bij ophalen profiel gegevens"
  }
  loading.value = false;
});

async function saveProfile() {
  const dto = {
    email: email.value,
    password: password.value
  };
  const response = await updateProfilePage(dto);

  if (response?.sussess) {
    successMessage.value = 'profile updated successfully';
    profile.value = response; // update shown data
    password.value = response; // clear password field
  }else {
    errorMessage.value = ' updated failed';
  }
}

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
    <div v-else class="profile-box">
      <p><strong>Gebruikersnaam:</strong> {{ profile.username }}</p>
      <p><strong>Geboortedatum:</strong> {{ profile.dateOfBirth }}</p>
    </div>
  <hr />
  <label>
    Email:
    <input v-model="email" type="email"/>
  </label>

  <label>
    Nieuw wachtwoord:
    <input v-model="password" type="password"/>
  </label>

  <button @click="saveProfile">Opslaan</button>

  <p v-if="successMessage" class="success">{{successMessage}}</p>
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
