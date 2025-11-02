<script setup lang="ts">
import PostDetail from '@/components/PostDetail.vue'
import AddCommentComponent from "@/components/AddCommentComponent.vue";
import CommentComponent from "@/components/CommentComponent.vue";

</script>

<template>

  <post-detail/>
  <AddCommentComponent></AddCommentComponent>
  <CommentComponent></CommentComponent>
  <div class="paginationButtonsComments">
  </div>
</template>

