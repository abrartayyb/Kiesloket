<script setup lang="ts">
import {profileResponseDto} from '@/dto/response/profileResponseDto';
import {profileRequestDto} from '@/dto/request/profileRequestDto';
import {ref} from "vue";
import {onMounted} from "vue";
import {getProfilePage, updateProfilePage} from '@/service/profilePageService';

const profile = ref<profileResponseDto| null>(null);
const newPassword= ref("");
const editEmail= ref("");
const isEditing = ref(false);
const successMessage= ref("");
const loading = ref(true);
const errorMessage = ref("");

onMounted(async () => {
  try {
 profile.value = await getProfilePage();
}catch(error) {
    errorMessage.value = "Fout bij ophalen profiel gegevens"
  } finally {
    loading.value = false;
  }
});

async function saveProfile() {
  try {
    const response = await updateProfilePage({
      email: editEmail.value,
      password: newPassword.value,
    });

    if (!response) {
      errorMessage.value = "Opslaan mislukt";
      return;
    }

    if (response.returnMessage) {
      errorMessage.value = response.returnMessage;
      return;
    }
    profile.value = await getProfilePage();
    isEditing.value = false;

    editEmail.value = "";
    newPassword.value = "";

    successMessage.value = "Profielgegevens succesvol opgeslagen!";
    errorMessage.value = "";

  } catch (e) {
    errorMessage.value = "Opslaan mislukt";
  }
}

function startEdit(){
  if(!profile.value) return;
  editEmail.value = profile.value.email;
  isEditing.value = true;
}

function cancelEdit(){
  isEditing.value = false;
  newPassword.value = "";
  editEmail.value = "";
  successMessage.value= "";
  errorMessage.value = "";
}

</script>

<template>

<div class="profile-container">

  <!--v-if: this element is shown ONLYYY if the condition is true-->
  <div v-if="loading">
    <p>Profiel wordt geladen...</p>
  </div>
  <!--v-else-if: this is checked only if the v-if above was false.
   if this condition is true, this element is shown-->
  <p v-if="errorMessage" class="error">{{ errorMessage }}</p>


  <!--profile-->
  <section class="profile-box">


<div v-if="!isEditing">
  <h2>Mijn gegevens</h2>
    <!--v-else: this is shown only if all conditions above are false-->
  <p><strong>Gebruikersnaam:</strong> {{ profile?.username }}</p>
  <hr>
  <p><strong>Email:</strong> {{profile?.email}}</p>
  <hr>
  <p><strong>Wachtwoord:</strong> ********</p>
  <hr>
  <p><strong>Geboortedatum:</strong> {{ profile?.dateOfBirth }}</p>
  <hr>

  <button @click="startEdit">Bewerken</button>


</div>

   <!--email-->
<div v-else>
  <h2>Bewerk hier uw gegevens</h2>

  <label>Email: </label>
  <input v-model="editEmail" />
  <hr>
   <!--password-->
  <label>Nieuw wachtwoord: </label>
  <input v-model="newPassword" type="password" />
  <hr>

   <!--Actions-->
     <button @click="saveProfile">Opslaan</button>
     <button @click="cancelEdit">Annuleren</button>
   </div>
   <p v-if="successMessage" class="success">{{successMessage}}</p>

 </section>
</div>
</template>
<style scoped>
.profile-container{
  padding: 2rem;
  color: white;
}

.profile-box{
  background: #0058A8;
  padding: 1.5rem;
  border-radius: 10px;
}

.error{
  color: red;
  font-weight: bold;
}

.success{
  color: green;
  font-weight: bold;
}

</style>
