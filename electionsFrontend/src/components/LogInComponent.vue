<script setup lang="ts">
import {ref} from 'vue'
import {LogInService} from '@/service/logInService.ts'
import type {LogInRequestDto} from '@/dto/request/logInRequestDto'
import type {LogInResponseDto} from '@/dto/response/logInResponseDto'

const email = ref('')
const password = ref('')
const responseMessage = ref('')
const isPositiveResponse = ref(false)

async function logIn() {

  const request: LogInRequestDto = {
    email: email.value,
    plainTextPassword: password.value,
  }

  try {
    const {data, status} = await LogInService.logIn(request)

    // Check if we have a successful response with data
    if (status >= 200 && status < 300) {
      if (data && typeof data === 'object' && 'returnMessage' in data) {
        responseMessage.value = data.returnMessage
        isPositiveResponse.value = true
      } else if (data && typeof data === 'string') {
        responseMessage.value = data
        isPositiveResponse.value = true
      } else {
        responseMessage.value = 'Login successful!'
        isPositiveResponse.value = true
      }
    } else {
      // Handle HTTP error status codes
      if (data && typeof data === 'object' && 'returnMessage' in data) {
        responseMessage.value = data.returnMessage
      } else if (data && typeof data === 'string') {
        responseMessage.value = data
      } else {
        responseMessage.value = `Server error: ${status}`
      }
      isPositiveResponse.value = false
    }
  } catch (error) {
    console.error('Login error:', error)
    responseMessage.value = 'Network error. Please check your connection and try again.'
    isPositiveResponse.value = false
  }
}
</script>


<template>
  <div class="login-container">
    <div class="login-card">
      <h2>Login</h2>

      <label
        v-if="responseMessage"
        :class="isPositiveResponse ? 'logInResponsePositive' : 'logInResponseNegative'"
      >
        {{ responseMessage }}
      </label>

      <label>Email:</label>
      <input v-model="email" type="email" placeholder="Enter your email"/>

      <label>Password</label>
      <input v-model="password" type="password" placeholder="Enter password"/>

      <button @click="logIn">Log in</button>

      <p class="register-text">I do not have an account yet</p>
    </div>
  </div>
</template>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  width: 100%;
  background-color: #f8f9fa;
  padding: 1rem;
  box-sizing: border-box;
}

.login-card {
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

.register-text {
  margin-top: 0.5rem;
  text-align: center;
  font-size: 0.8rem;
  color: #333;
  cursor: pointer;
}

.logInResponseNegative {
  color: darkred;
  font-weight: bold;
}

.logInResponsePositive {
  color: black;
  font-weight: bold;
}
</style>
