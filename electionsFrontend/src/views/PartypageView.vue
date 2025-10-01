<script setup lang="ts">
import { ref, onMounted, computed } from "vue"

interface Partij {
  naam: string
  logo: string
  lijsttrekker: string
  info: string
  standpunten: string[]
}

const partijen = ref<Partij[]>([])
const gekozenPartij = ref<Partij | null>(null)

// computed property voor het logo-pad
const gekozenLogo = computed(() => {
  if (!gekozenPartij.value) return ""
  return new URL(`../assets/${gekozenPartij.value.logo}`, import.meta.url).href
})

onMounted(async () => {
  try {
    const res = await fetch("/partijen.json")
    if (!res.ok) throw new Error("Kon partijen niet ophalen")
    partijen.value = await res.json()
  } catch (err) {
    console.error(err)
  }
})
</script>

<template>
  <section class="partijen-page">
    <h1>Kies een politieke partij</h1>

    <div class="content-grid">
      <div class="dropdown-area">
        <label for="partijSelect"><strong>Selecteer partij:</strong></label>
        <select id="partijSelect" v-model="gekozenPartij" class="dropdown">
          <option disabled value="">-- Selecteer een partij --</option>
          <option v-for="partij in partijen" :key="partij.naam" :value="partij">
            {{ partij.naam }}
          </option>
        </select>
      </div>

      <div v-if="gekozenPartij" class="partij-card">
        <img :src="gekozenLogo" :alt="gekozenPartij.naam" class="logo" />
        <h2>{{ gekozenPartij.naam }}</h2>
        <p><strong>Lijsttrekker:</strong> {{ gekozenPartij.lijsttrekker }}</p>
        <p class="info">{{ gekozenPartij.info }}</p>
        <h3>Standpunten</h3>
        <ul>
          <li v-for="punt in gekozenPartij.standpunten" :key="punt">{{ punt }}</li>
        </ul>
      </div>
    </div>
  </section>
</template>


<style scoped>
.partijen-page {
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
  box-shadow: 0 4px 14px rgba(0,0,0,0.08);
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
  from { opacity: 0; transform: translateY(5px); }
  to   { opacity: 1; transform: translateY(0); }
}
</style>
