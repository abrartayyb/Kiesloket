<script setup lang="ts">
import {ref} from 'vue'
import {useRouter} from 'vue-router'
import {LogInService} from '@/service/logInService.ts'
import type {LogInRequestDto} from '@/dto/request/logInRequestDto'
import type {LogInResponseDto} from '@/dto/response/logInResponseDto'

const router = useRouter()
const email = ref('')
const password = ref('')
const responseMessage = ref('')
const isPositiveResponse = ref(false)

async function logIn() {
  const request: LogInRequestDto = {
    email: email.value,
    password: password.value,
  }

  try {
    const {data, status} = await LogInService.logIn(request)

    if (data) {
      // We have a valid response DTO
      responseMessage.value = data.returnMessage
      isPositiveResponse.value = data.success

      // Navigate to home if login is successful
      if (data.success) {
        router.push('/')
      }
    } else {
      // Failed to parse response or no data
      if (status >= 200 && status < 300) {
        responseMessage.value = 'Login successful!'
        isPositiveResponse.value = true
        router.push('/')
      } else {
        responseMessage.value = `Server error: ${status}`
        isPositiveResponse.value = false
      }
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

      <label class="email">Email:</label>
      <input v-model="email" type="email" placeholder="Enter your email"/>

      <label class="password">Password</label>
      <input v-model="password" type="password" placeholder="Enter password"/>

      <button  @click="logIn" class="loginbutton">Log in</button>

      <a class="register-text" href="/signup">I do not have an account yet</a>
    </div>
  </div>
</template>

<style scoped>
.login-container {
  height: 100vh;
  width: 100vw;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f8f9fa;
  padding: 1rem;
  box-sizing: border-box;
}

.login-card {
  background-color: #0058A8;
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
  color: white;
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
  background-color: whitesmoke;
}

.register-text {
  margin-top: 0.5rem;
  text-align: center;
  font-size: 0.8rem;
  color: white;
  cursor: pointer;
}

.logInResponseNegative {
  color: darkred;
  font-weight: bold;
}

.password{
  color:white;
}

.email{
  color:white;
}

.loginbutton{
  background-color: white;
  color: black;
}
.logInResponsePositive {
  color: black;
  font-weight: bold;
}
</style>
