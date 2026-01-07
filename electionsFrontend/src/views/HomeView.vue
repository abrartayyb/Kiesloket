<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
import {loadAllTopThree} from "@/service/HomeService.ts";


/**
 *On page load, it fetches "partijen.json" into a reactive list.
 *The left welcome box shows a title, short text, and links to other pages.
 *The right side shows the top 5 parties (name and seats) using slice(0, 5).
 */

// object where key = contestName, value= array of 3 parties
const topThree = ref<Record<string,partyVotesResultResponseDto[]>>({});
const activeIndex = ref(0);
const electionId = "TK2023";

onMounted(async() =>{
  topThree.value = await loadAllTopThree(electionId);

  setInterval(() => {
    activeIndex.value++;
  }, 4000);

});

</script>

<template>
  <section class="grid">
    <div class="hero">
      <h1>Welkom bij Het Kies Loket </h1>
      <p class="sub"> Blijf op de hoogte van de <strong>nieuwste verkiezingsuitslagen</strong>
        en ontdek alles over de deelnemende partijen.
        Deel je mening, vergelijk standpunten en neem een kijkje in het forum. </p>
      <div class="links">
        <RouterLink to="/uitslagen" class="btn">Nieuwe Uitslagen</RouterLink>
        <RouterLink to="/partijen" class="btn">Partijen</RouterLink>
        <RouterLink to="/municipalityMap" class="btn">Gemeente kaart</RouterLink>
        <RouterLink to="/forum" class="btn">Forum</RouterLink>
        <RouterLink to="/keuzehelper" class="btn">Keuzehelper</RouterLink>
        <RouterLink to="/post" class="btn">Posten</RouterLink>
        <RouterLink to="/partyVotesResult" class="btn">Totale Verkiezingsuitslagen</RouterLink>
      </div>
    </div>
    <div class="top-three">
      <h2>Overzicht van de top partijen per kieskring</h2>

      <div v-if="Object.keys(topThree).length">
        <div class="contest-block">
          <h3>{{ Object.keys(topThree)[activeIndex % Object.keys(topThree).length] }}</h3>

          <ul>
            <li
              v-for="partyInformation in topThree[Object.keys(topThree)[activeIndex % Object.keys(topThree).length]]"
              :key="partyInformation.partyName"
            >
              {{ partyInformation.partyName }} - {{ partyInformation.votes }} stemmen
            </li>
          </ul>
        </div>
      </div>
    </div>
  </section>

</template>

<style scoped>

.grid {
  grid-template-columns: 1.3fr 1fr;
  gap: 2rem;
  max-width: 1200px;
  padding: 2rem;
  margin: 0 auto;
  min-height: 100vh;
  display: flex;
  flex-direction: column;

}

.hero {
  background: #0058A8;
  color: white;
  border-radius: 20px;
  padding: 3rem 2rem;
  box-shadow: 0 8px 24px rgba(0, 0, 0, .08);
}

.top-three {
  background: #0058A8;
  border-radius: 20px;
  padding: 2rem;
  height: fit-content;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.contest-block {
  padding: 1rem;
  border-radius: 10px;
  background: white;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);

}


.hero h1 {
  line-height: 1.2;
  margin-bottom: 1rem;
  font-size: clamp(28px, 4vw, 44px);
  font-weight: 700;
}

.sub {
  opacity: .95;
  margin-bottom: 1.5rem;
  font-size: 1.1rem;
  line-height: 1.6;
}

.links {
  display: flex;
  flex-wrap: wrap;
  gap: .5rem;
  margin-top: .5rem;
}

.btn {
  background: white;
  color: #0058A8;
  text-decoration: none;
  font-weight: 600;
  padding: .5rem .9rem;
  border-radius: 999px;
  border: none;
  transition: 0.3s;
  box-shadow: 0 2px 6px rgba(0, 0, 0, .08);
}

.btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 6px rgba(0, 0, 0, .08);

}

h2{
  color: white;
}



</style>

