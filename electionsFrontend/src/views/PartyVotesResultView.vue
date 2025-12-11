<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {partyVotesResultResponseDto} from "@/dto/response/partyVotesResultResponseDto.ts";
import {getPartyVotesResult} from "@/service/partyVotesResultService.ts";
import {getPartyVotesByContestName} from "@/service/partyVotesResultService.ts";


const partyVotes= ref<partyVotesResultResponseDto[]>([])
const data2021 = ref<partyVotesResultResponseDto[]>([])
const data2023 = ref<partyVotesResultResponseDto[]>([])
// string
const contestName = ref("");
const contest = ref<String[]>([]);


// get data from db
// to fetch data
// Registers a callback to be called after the component has been mounted.
// when the component are on the page...get the data
onMounted(async() => {
  [data2021.value, data2023.value] = await Promise.all([
    getPartyVotesResult("TK2021"),
    getPartyVotesResult("TK2023"),
  ]);

  contest.value = Array.from(new Set([
    ...data2023.value.map(p => p.contestName),
    ...data2021.value.map(p => p.contestName)
  ]));


  console.log('2021:', data2021.value.length, 'items');
  console.log('2023:', data2023.value.length, 'items');
  console.log('2023 items:', data2023.value.length, data2023.value.slice(0,5));
  console.log(data2023.value.map(p => p.contestName));



});

async function contestFilter() {
  if(contestName.value.trim()==="")
    return;

  data2023.value = await getPartyVotesByContestName("TK2023", contestName.value)
  data2021.value = await getPartyVotesByContestName("TK2021", contestName.value)


}



// method so that the partyInformation's with the same name will be next to eachother

</script>
//ref:https://www.geeksforgeeks.org/javascript/v-for-directive-in-vue-js/
// v-if is used to render a block and the block will only render if the directive expression is true.
// v-for used to loop over data (array or sum)
<template>
  <div class="page">
    <section class="container">
      <h2>Resultaten 2021 en 2023</h2>
      <label>kieskring:</label>
      <select v-model="contestName" @change="contestFilter">
        <option v-for="c in contest" :Key="c" :value="c">
          {{c}}
        </option>
      </select>


      <table>
        <thead>
        <tr>
          <th>Partij</th>
          <th>2021</th>
          <th>2023</th>
          <th>Kieskring</th>
        </tr>
        </thead>
        <tbody>
        <tr v-for="partyInformation in data2021" :key="partyInformation.id">
          <td>{{ partyInformation.partyName}}</td>
          <td>{{partyInformation.votes}}</td>
          <td>{{data2023.find(p => p.partyName === partyInformation.partyName)?.votes?? 0}}</td>
          <td>{{partyInformation.contestName}}</td>
        </tr>
        </tbody>
      </table>
    </section>
  </div>
</template>


<style scoped>
.page {
  display: flex;
  justify-content: center;
  padding: 20px;
}

.container {
  width: 90%;
  max-width: 900px;
}

table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 10px;
  overflow: hidden;
}

th, td {
  border: 1px solid #0058A8;
  padding: 10px 14px;
  text-align: left;
}

th {
  background: #0058A8;
  font-weight: 700;
  color: white;
}

td {
  font-weight: 500;
}

label {
  font-weight: 600;
  font-size: 16px;
  margin-right: 6px;
}

select {
  padding: 6px 10px;
  border-radius: 6px;
  border: 1px solid #cdd3e0;
  background: #fff;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: 0.2s ease;
  min-width: 160px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.08);
}

select:hover {
  border-color: #3b57ff;
}

select:focus {
  outline: none;
  border-color: #0058A8;
  box-shadow: 0 0 0 2px #0058A8;
}

</style>

