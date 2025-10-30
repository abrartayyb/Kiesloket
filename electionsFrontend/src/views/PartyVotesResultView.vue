<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
import {getPartyVotesResult} from "@/service/partyVotesResultService.ts";

const partyVotes= ref<partyVotesResultResponseDto[]>([])


// get data from db
// to fetch data
// Registers a callback to be called after the component has been mounted.
onMounted(async() => {
    partyVotes.value = await getPartyVotesResult()
})

</script>
//ref:https://www.geeksforgeeks.org/javascript/v-for-directive-in-vue-js/
// v-if is used to render a block and the block will only render if the directive expression is true.
// v-for used to loop over data (array or sum)
<template>

  <div>

    <h2>De resultaten van 2023</h2>
      <li v-for="item in partyVotes" :key="item.registeredName">
        <h3>
          <strong>{{ item.registeredName }}</strong>:
        </h3>
        <h3>
        {{ item.votes }} stemmen
        </h3>
      </li>

  </div>
</template>

<style scoped>

</style>
