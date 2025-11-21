<script setup lang="ts">
import {ref} from 'vue'
import {SignupService} from '@/service/signUpService'
import type {SignUpRequestDto} from '@/dto/request/signUpRequestDto'
import type {SignUpResponseDto} from '@/dto/response/signUpResponseDto'

const username = ref('')
const email = ref('')
const password = ref('')
const passwordRepeat = ref('')
const dateOfBirth = ref<Date | null>(null)
const responseMessage = ref('')
const isPositiveResponse = ref(false)

function onDateInput(event: Event) {
  const input = event.target as HTMLInputElement
  dateOfBirth.value = input.value ? new Date(input.value) : null
}

async function register() {
  if (password.value !== passwordRepeat.value) {
    responseMessage.value = "Passwords don't match."
    isPositiveResponse.value = false
    return
  }
  if (!dateOfBirth.value) {
    responseMessage.value = "Please select a date of birth."
    isPositiveResponse.value = false
    return
  }

  const request: SignUpRequestDto = {
    username: username.value,
    email: email.value,
    plainTextPassword: password.value,
    plainTextPasswordRepeat: passwordRepeat.value,
    dateOfBirth: dateOfBirth.value
  }

  try {
    const {data, status} = await SignupService.signUp(request)

    // Check if we have a successful response with data
    if (status >= 200 && status < 300) {
      if (data && typeof data === 'object' && 'returnMessage' in data) {
        responseMessage.value = data.returnMessage
        isPositiveResponse.value = true
      } else if (data && typeof data === 'string') {
        responseMessage.value = data
        isPositiveResponse.value = true
      } else {
        responseMessage.value = 'Registration successful!'
        isPositiveResponse.value = true
      }
    } else {
      if (data && typeof data === 'object' && 'message' in data && typeof data.message === 'string') {
        responseMessage.value = data.message
      } else if (data && typeof data === 'object' && 'returnMessage' in data && typeof data.returnMessage === 'string') {
        responseMessage.value = data.returnMessage;
      } else if (data && typeof data === 'string') {
        responseMessage.value = data
      } else {
        responseMessage.value = 'An error occurred. Please try again.'
      }
      isPositiveResponse.value = false
    }
  } catch (error) {
    console.error('Registration error:', error)
    responseMessage.value = 'Network error. Please check your connection and try again.'
    isPositiveResponse.value = false
  }
}
</script>


<template>
  <div class="register-container">
    <div class="register-card">
      <h2>Registreren</h2>

      <label
        v-if="responseMessage"
        :class="isPositiveResponse ? 'signUpResponsePositive' : 'signUpResponseNegative'"
      >
        {{ responseMessage }}
      </label>

      <label>Username</label>
      <input v-model="username" type="text" placeholder="Enter your username"/>

      <label>Email:</label>
      <input v-model="email" type="email" placeholder="Enter your email"/>

      <label>Password</label>
      <input v-model="password" type="password" placeholder="Enter password"/>

      <label>Password, repeated:</label>
      <input v-model="passwordRepeat" type="password" placeholder="Repeat password"/>

      <label>Date of birth:</label>
      <input
        type="date"
        :value="dateOfBirth ? dateOfBirth.toISOString().split('T')[0] : ''"
        @input="onDateInput($event)"
      />

      <button @click="register">Register</button>

      <p class="login-text">I already have an account</p>
    </div>
  </div>
</template>

<style scoped>
.register-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  width: 100%;
  background-color: #f8f9fa;
  padding: 1rem;
  box-sizing: border-box;
}

.register-card {
  background-color: #dce3f7;
  padding: 2rem;
  border-radius: 10px;
  width: 100%;
  max-width: 400px;
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  box-sizing: border-box;
}

h2 {
  text-align: left;
  margin-bottom: 0.5rem;
}

label {
  font-size: 0.9rem;
  color: #333;
}

input {
  padding: 0.5rem;
  border: 1px solid #ccc;
  border-radius: 5px;
  width: 100%;
  box-sizing: border-box;
}

button {
  margin-top: 1rem;
  background-color: #444c5c;
  color: white;
  border: none;
  border-radius: 5px;
  padding: 0.6rem;
  cursor: pointer;
}

button:hover {
  background-color: #5a6276;
}

.login-text {
  margin-top: 0.5rem;
  text-align: center;
  font-size: 0.8rem;
  color: #333;
  cursor: pointer;
}

.signUpResponseNegative {
  color: darkred;
  font-weight: bold;
}

.signUpResponsePositive {
  color: black;
  font-weight: bold;
}
</style>
