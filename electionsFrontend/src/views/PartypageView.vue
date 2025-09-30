<script lang="ts">


import { ref } from "vue"

// voorbeeld data van partijen
interface Partij {
  naam: string
  logo: string
  lijsttrekker: string
  info: string
  standpunten: string[]
}

const partijen: Partij[] = [
  {
    naam: "Partij A",
    logo: "/logos/partij-a.png",
    lijsttrekker: "Jan Jansen",
    info: "Partij A zet zich in voor economische groei en lagere belastingen.",
    standpunten: [
      "Lagere inkomstenbelasting",
      "Meer investeren in infrastructuur",
      "Stimuleren van ondernemerschap"
    ]
  },
  {
    naam: "Partij B",
    logo: "/logos/partij-b.png",
    lijsttrekker: "Maria de Vries",
    info: "Partij B focust op duurzaamheid en sociale gelijkheid.",
    standpunten: [
      "Investeren in groene energie",
      "Betaalbare zorg voor iedereen",
      "Sterkere positie voor onderwijs"
    ]
  },
  {
    naam: "Groen Vooruit",
    logo: "/logos/groen-vooruit.png",
    lijsttrekker: "Ahmed El Idrissi",
    info: "Een nieuwe partij die sterk inzet op klimaat en innovatie.",
    standpunten: [
      "CO₂-neutrale economie in 2040",
      "Gratis OV voor studenten en ouderen",
      "Meer steun voor technologische innovatie"
    ]
  }
]

// geselecteerde partij bijhouden
const gekozenPartij = ref<Partij | null>(null)
</script>

<template>
  <section class="partijen">
    <h1>Kies een politieke partij</h1>

    <!-- Dropdown menu -->
    <select v-model="gekozenPartij" class="dropdown">
      <option disabled value="">-- Selecteer een partij --</option>
      <option v-for="partij in partijen" :key="partij.naam" :value="partij">
        {{ partij.naam }}
      </option>
    </select>

    <!-- Info over de partij -->
    <div v-if="gekozenPartij" class="partij-card">
      <img :src="gekozenPartij.logo" :alt="gekozenPartij.naam" class="logo" />
      <h2>{{ gekozenPartij.naam }}</h2>
      <p><strong>Lijsttrekker:</strong> {{ gekozenPartij.lijsttrekker }}</p>
      <p class="info">{{ gekozenPartij.info }}</p>
      <h3>Standpunten:</h3>
      <ul>
        <li v-for="punt in gekozenPartij.standpunten" :key="punt">{{ punt }}</li>
      </ul>
    </div>
  </section>
</template>

<style scoped>
.partijen {
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
}

.dropdown {
  padding: 0.5rem;
  font-size: 1rem;
  margin-bottom: 2rem;
}

.partij-card {
  background: #f5f8ff;
  border-radius: 12px;
  padding: 1.5rem;
  box-shadow: 0 4px 14px rgba(0,0,0,0.08);
}

.logo {
  max-width: 120px;
  margin-bottom: 1rem;
}
</style>
```
