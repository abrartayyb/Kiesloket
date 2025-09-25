<script lang="ts">
import { defineComponent } from 'vue'
import ForumOverview from '@/components/ForumOverview.vue'

export default defineComponent({
  name: 'ForumOverviewView',
  components: { ForumOverview },
})
</script>

<template>
  <main>
    <forum-overview>

    </forum-overview>
  </main>
</template>

<style scoped></style>
