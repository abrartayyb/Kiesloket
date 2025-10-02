<script setup lang="ts">
import {ref, onMounted, computed} from "vue"

interface Party {
  name: string
  logo: string
  factionleader: string
  info: string
  opinion: string[]
}

const parties = ref<Party[]>([])
const chosenParties = ref<Party | null>(null)

// computed property voor het logo-pad
const chosenLogo = computed(() => {
  if (!chosenParties.value) return ""
  return new URL(`../assets/${chosenParties.value.logo}`, import.meta.url).href
})

onMounted(async () => {
  try {
    const res = await fetch("/partijen.json")
    if (!res.ok) throw new Error("Kon partijen niet ophalen")
    parties.value = await res.json()
  } catch (err) {
    console.error(err)
  }
})
</script>

<template>
  <section class="parties-page">
    <h1>Kies een politieke partij</h1>

    <div class="content-grid">
      <div class="dropdown-area">
        <label for="partySelect"><strong>Selecteer partij:</strong></label>
        <select id="partySelect" v-model="chosenParties" class="dropdown">
          <option disabled value="">-- Selecteer een partij --</option>
          <option v-for="partij in parties" :key="partij.name" :value="partij">
            {{ partij.name }}
          </option>
        </select>
      </div>

      <div v-if="chosenParties" class="partij-card">
        <img :src="chosenLogo" :alt="chosenParties.name" class="logo"/>
        <h2>{{ chosenParties.name }}</h2>
        <p><strong>Lijsttrekker:</strong> {{ chosenParties.factionleader }}</p>
        <p class="info">{{ chosenParties.info }}</p>
        <h3>Standpunten</h3>
        <ul>
          <li v-for="punt in chosenParties.opinion" :key="punt">{{ punt }}</li>
        </ul>
      </div>
    </div>
  </section>
</template>


<style scoped>
.parties-page {
  max-width: 1100px;
  margin: 0 auto;
  padding: 2rem 1.25rem;
}

h1 {
  font-size: clamp(26px, 4vw, 38px);
  margin-bottom: 1.5rem;
}

.content-grid {
  display: grid;
  grid-template-columns: 1fr 2fr;
  gap: 2rem;
}

@media (max-width: 900px) {
  .content-grid {
    grid-template-columns: 1fr;
  }
}

.dropdown-area {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
}

.dropdown {
  padding: 0.6rem;
  font-size: 1rem;
  border: 1px solid #ccc;
  border-radius: 6px;
}

.partij-card {
  background: #f5f8ff;
  border-radius: 12px;
  padding: 1.5rem;
  box-shadow: 0 4px 14px rgba(0, 0, 0, 0.08);
  animation: fadeIn 0.4s ease;
}

.logo {
  max-width: 120px;
  margin-bottom: 1rem;
}

h2 {
  margin-top: 0;
}

.info {
  margin: 1rem 0;
  opacity: 0.9;
  line-height: 1.5;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(5px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
