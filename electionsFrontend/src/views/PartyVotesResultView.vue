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
  <div class="page">
    <h2>Results 2023</h2>

    <!-- empty state -->
    <p v-if="!partyVotes?.length" class="empty">No data found…</p>

    <!-- simple list -->
    <ul v-else class="list">
      <li v-for="item in partyVotes" :key="item.registeredName" class="row">
        <span class="name">{{ item.registeredName }}</span>
        <span class="votes">{{ item.votes }} votes</span>
      </li>
    </ul>
  </div>
</template>


<style scoped>

  /* page container */
.page{
  max-width: 800px;
  margin: 0 auto;
  padding: 16px;
}

/* spacing for title */
h2 {
  margin: 0 0 12px;
}

/* muted text for empty state */
  .empty{
    color: #666;
  }


/* reset list */
.list{
  list-style: none;
  margin: 0;
  padding: 0;
}

/* each row, name on the left, votes on the right */
.row{
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 12px;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  margin-bottom: 8px;
  background: #fff;
}

/* emphasize party name slightly */
.name{
  font-weight: 600;
}

/* numeric spacing for votes */
.votes{
  font-variant-numeric: tabular-nums;
}
</style>

