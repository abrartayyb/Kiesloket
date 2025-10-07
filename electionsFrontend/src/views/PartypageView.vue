<script setup lang="ts">
import { ref, onMounted, computed } from "vue";

interface Party {
  name: string;
  logo: string;
  factionleader: string;
  factionleaderPicture: string;
  info: string;
  opinion: string[];
  seats?: number;
  founded?: number;
  website?: string;
}

const parties = ref<Party[]>([]);
const chosenParties = ref<Party | null>(null);

// Helpers voor afbeeldingen
const getLogoPath = (logo: string) => {
  try {
    return new URL(`../assets/${logo}`, import.meta.url).href;
  } catch {
    return "";
  }
};

const chosenLogo = computed(() => {
  if (!chosenParties.value) return "";
  return new URL(`../assets/${chosenParties.value.logo}`, import.meta.url).href;
});

const chosenLeaderPhoto = computed(() => {
  if (!chosenParties.value) return "";
  return new URL(
    `../assets/${chosenParties.value.factionleaderPicture}`,
    import.meta.url
  ).href;
});

// Open website alleen als er een URL is
const handleWebsiteClick = (event: Event) => {
  if (!chosenParties.value?.website) {
    event.preventDefault();
  }
};

onMounted(async () => {
  try {
    const res = await fetch("/partijen.json");
    if (!res.ok) throw new Error("Kon partijen niet ophalen");
    parties.value = await res.json();
  } catch (err) {
    console.error(err);
  }
});
</script>

<template>
  <section class="parties-page">
    <h1>Ontdek de 27 politieke partijen</h1>

    <!-- Grid overzicht van partijen -->
    <div class="grid-overview">
      <div
        v-for="partij in parties"
        :key="partij.name"
        class="party-tile"
        @click="chosenParties = partij"
      >
        <img
          :src="getLogoPath(partij.logo)"
          :alt="partij.name"
          class="tile-logo"
        />
        <h3>{{ partij.name }}</h3>
      </div>
    </div>

    <!-- Overlay met detailkaart -->
    <div v-if="chosenParties" class="overlay" @click.self="chosenParties = null">
      <div class="partij-card">
        <button class="close-btn" @click="chosenParties = null">×</button>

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

        <p class="extra-info">
          <strong>Huidige zetels:</strong> {{ chosenParties.seats || "n.v.t." }} |
          <strong>Opgericht:</strong> {{ chosenParties.founded || "n.v.t." }}
        </p>

        <a
          :href="chosenParties.website || '#'"
          class="website-btn"
          target="_blank"
          :class="{ 'disabled-btn': !chosenParties.website }"
          @click="handleWebsiteClick"
        >
          Website
          <span v-if="!chosenParties.website" class="tooltip">Geen website beschikbaar</span>
        </a>
      </div>
    </div>
  </section>
</template>

<style scoped>
* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}

.parties-page {
  width: 100%;
  min-height: 100vh;
  background: #fff;
  padding: 2rem 3rem;
  display: flex;
  flex-direction: column;
  align-items: center;
  overflow: hidden;
}

h1 {
  font-size: clamp(28px, 3vw, 40px);
  margin-bottom: 2rem;
  text-align: center;
}

/* GRID OVERVIEW */
.grid-overview {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(160px, 1fr));
  gap: 3rem;
  width: 100%;
  max-width: 1600px;
}

.party-tile {
  background: #f5f8ff;
  border-radius: 12px;
  padding: 1rem;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  aspect-ratio: 1 / 1;
  transition: 0.25s ease;
}

.party-tile:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 14px rgba(0, 0, 0, 0.12);
}

.tile-logo {
  max-width: 70%;
  margin-bottom: 0.7rem;
}

.party-tile h3 {
  font-size: clamp(0.9rem, 1.2vw, 1.1rem);
  text-align: center;
}

/* OVERLAY */
.overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.45);
  display: flex;
  justify-content: center;
  align-items: center;
  backdrop-filter: blur(3px);
  z-index: 50;
}

/* KAART */
.partij-card {
  background: #f5f8ff;
  border-radius: 16px;
  padding: 2rem;
  width: 85%;
  max-width: 1000px;
  position: relative;
  overflow-y: auto;
  max-height: 90vh;
  animation: zoomIn 0.25s ease;
}

.close-btn {
  position: absolute;
  top: 0.75rem;
  right: 1rem;
  background: none;
  border: none;
  font-size: 2rem;
  cursor: pointer;
  transition: 0.2s ease;
}

.close-btn:hover {
  color: #000;
  transform: scale(1.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
}

.logo {
  max-width: 120px;
}

.leader-photo {
  max-width: 150px;
  border-radius: 14px;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.15);
}

h2 {
  font-size: 1.8rem;
  margin-top: 0;
}

.info {
  margin: 1rem 0;
  opacity: 0.9;
  line-height: 1.5;
  font-size: 1rem;
}

ul {
  margin-top: 1rem;
  padding-left: 1.25rem;
  font-size: 1rem;
}

.extra-info {
  margin-top: 1rem;
  font-size: 1rem;
  opacity: 0.9;
}

/* WEBSITE KNOP */
.website-btn {
  display: inline-block;
  margin-top: 1rem;
  padding: 0.5rem 1rem;
  background: dodgerblue;
  color: #fff;
  border-radius: 6px;
  text-decoration: none;
  position: relative;
  transition: background 0.25s ease;
}

.website-btn:hover:not(.disabled-btn) {
  background: #1e90ff;
}

.disabled-btn {
  background: #aaa;
  cursor: not-allowed;
}

/* Tooltip */
.tooltip {
  position: absolute;
  bottom: 120%;
  left: 50%;
  transform: translateX(-50%) translateY(0);
  background: #333;
  color: #fff;
  padding: 0.3rem 0.6rem;
  border-radius: 4px;
  white-space: nowrap;
  font-size: 0.75rem;
  opacity: 0;
  pointer-events: none;
  transition: opacity 0.25s ease, transform 0.25s ease;
}

.disabled-btn:hover .tooltip {
  opacity: 1;
  transform: translateX(-50%) translateY(-5px);
}

@keyframes zoomIn {
  from {
    opacity: 0;
    transform: scale(0.95);
  }
  to {
    opacity: 1;
    transform: scale(1);
  }
}

/* RESPONSIVE */
@media (max-width: 900px) {
  .grid-overview {
    grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
    gap: 0.8rem;
  }
}
</style>
