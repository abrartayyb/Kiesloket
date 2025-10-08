<script setup lang="ts">
import { ref, onMounted, computed } from "vue"

interface Party {
  name: string
  logo: string
  factionleader: string
  factionleaderPicture: string
  info: string
  opinion: string[]
}

const parties = ref<Party[]>([])
const chosenParties = ref<Party | null>(null)

// computed property voor het logo
const chosenLogo = computed(() => {
  if (!chosenParties.value) return ""
  return new URL(`../assets/${chosenParties.value.logo}`, import.meta.url).href
})

// computed property voor de lijsttrekkerfoto
const chosenLeaderPhoto = computed(() => {
  if (!chosenParties.value) return ""
  return new URL(
    `../assets/${chosenParties.value.factionleaderPicture}`,
    import.meta.url
  ).href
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
    <h1>De politieke partijen</h1>

    <div class="content-grid">
      <!-- Dropdown -->
      <div class="dropdown-area">
        <label for="partySelect"><strong>Selecteer een partij:</strong></label>
        <select id="partySelect" v-model="chosenParties" class="dropdown">
          <option disabled value="">-- Selecteer een partij --</option>
          <option v-for="partij in parties" :key="partij.name" :value="partij">
            {{ partij.name }}
          </option>
        </select>
      </div>

      <!-- Partij kaart -->
      <div v-if="chosenParties" class="partij-card">
        <div class="card-header">
          <img :src="chosenLogo" :alt="chosenParties.name" class="logo" />
          <img
            :src="chosenLeaderPhoto"
            :alt="chosenParties.factionleader"
            class="leader-photo"
          />
        </div>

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
  max-width: 1600px; /* veel breder */
  margin: 0 auto;
  padding: 2rem 3rem; /* horizontaal wat meer ruimte */
}

h1 {
  font-size: clamp(28px, 4vw, 40px);
  margin-bottom: 1.5rem;
  text-align: center;
}

.content-grid {
  display: grid;
  grid-template-columns: 0.8fr 2.2fr; /* rechterzijde (kaart) neemt veel meer ruimte */
  gap: 3rem;
  align-items: start;
}

@media (max-width: 1100px) {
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
  padding: 0.7rem;
  font-size: 1rem;
  border: 1px solid #ccc;
  border-radius: 6px;
  width: 100%;
}

.partij-card {
  background: #f5f8ff;
  border-radius: 16px;
  padding: 2rem 2.5rem;
  box-shadow: 0 6px 18px rgba(0, 0, 0, 0.1);
  animation: fadeIn 0.4s ease;
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
  gap: 2rem;
}

.logo {
  max-width: 160px;
}

.leader-photo {
  max-width: 180px;
  border-radius: 16px;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.2);
}

h2 {
  font-size: 1.8rem;
  margin-top: 0;
}

.info {
  margin: 1.25rem 0;
  opacity: 0.9;
  line-height: 1.6;
  font-size: 1.05rem;
}

ul {
  margin-top: 1rem;
  padding-left: 1.25rem;
  font-size: 1rem;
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
