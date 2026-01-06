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

    if (response.success === false) {
      errorMessage.value = response.returnMessage;
      successMessage.value = "";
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


  <!--profile-->
  <section class="profile-box">
    <p v-if="successMessage" class="success">{{successMessage}}</p>
    <p v-if="errorMessage" class="error">{{ errorMessage }}</p>



<div v-if="!isEditing">
  <h2>Mijn profiel</h2>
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

 </section>
</div>
</template>
<style scoped>
.profile-container{
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: flex-start;
  padding: 3rem 1rem;
  background: linear-gradient(135deg, #0058A8, #0058A8);
  font-family: 'Segoe UI', sans-serif;
}

.profile-box{
  background: #ffffff;
  color: #333;
  width: 100%;
  max-width: 480px;
  padding: 2rem;
  border-radius: 14px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

.profile-box p{
  margin: 0.75rem 0;
  font-size: 0.95rem;
}

.profile-box strong{
 color: #003366;
}

hr {
  border: none;
  border-top: 1px solid #e0e0e0;
  margin: 0.75rem 0;
}

label{
  display: block;
  margin-top: 1rem;
  margin-bottom: 0.3rem;
  font-weight: 600;
}

button{
  padding: 0.6rem 1.2rem;
  border-radius: 8px;
  border: none;
  font-weight:600;
  cursor: pointer;
  transition: all 0.2s ease;
}
.error{
  margin-top: 1rem;
  padding: 0.75rem;
  border-radius: 8px;
  background: #fdecea;
  color: #b3261e;
  font-weight: 600;
  text-align: center;
}

.success{
  margin-top: 1rem;
  padding: 0.75rem;
  border-radius: 8px;
  background: #e6f4ea;
  color: #1e7f43;
  font-weight: 600;
  text-align: center;
}

</style>
