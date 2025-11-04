<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
import {getPartyVotesResult} from "@/service/partyVotesResultService.ts";

const partyVotes= ref<partyVotesResultResponseDto[]>([])
const data2021 = ref<partyVotesResultResponseDto[]>([])
const data2023 = ref<partyVotesResultResponseDto[]>([])


// get data from db
// to fetch data
// Registers a callback to be called after the component has been mounted.
// when the component are on the page...get the data
onMounted(async() => {
    [data2021.value, data2023.value] = await Promise.all([
      getPartyVotesResult("TK2021"),
      getPartyVotesResult("TK2023"),
    ])
  console.log('2021:', data2021.value.length, 'items');
  console.log('2023:', data2023.value.length, 'items');
  console.log('2023 items:', data2023.value.length, data2023.value.slice(0,5));

})

</script>
//ref:https://www.geeksforgeeks.org/javascript/v-for-directive-in-vue-js/
// v-if is used to render a block and the block will only render if the directive expression is true.
// v-for used to loop over data (array or sum)
<template>
  <div class="page">
    <section class="container21">
    <h2>Resultaten 2021</h2>

    <!-- empty state -->
    <p v-if="!data2021?.length" class="empty">No data found…</p>

    <!-- simple list -->
    <ul v-else class="list">
      <li v-for="item in data2021" :key="item.id ?? `${item.registeredName}`" class="row">
        <span class="name">{{ item.registeredName }}</span>
        <span class="votes">{{ item.votes }} votes</span>
      </li>
    </ul>
    </section>

    <section class="container23">
      <h2>Resultaten 2023</h2>
      <p v-if="!data2023?.length" class="empty" >no data</p>
      <ul v-else class="list">
        <li v-for="item in data2023" :key="item.id ?? `${item.registeredName}`" class="row">
          <span class="name">{{ item.registeredName }}</span>
          <span class="votes">{{ item.votes }} votes</span>
        </li>
      </ul>
    </section>
  </div>
</template>


<style scoped>

  /* page container */
.page{
  display: flex;
  max-width: 1300px;
  gap:10px;
  margin: 0 auto;
  padding: 16px;
}

  .container21{
    flex: 1;

  }

  .container23{
 flex:1;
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

