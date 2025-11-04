<script setup lang="ts">
import PostDetail from '@/components/PostDetail.vue'
import AddCommentComponent from "@/components/AddCommentComponent.vue";
import CommentComponent from "@/components/CommentComponent.vue";
import {useRoute} from "vue-router";
import CommentList from "@/components/CommentComponent.vue";


const route = useRoute()
const postId = Number(route.params.id)
</script>

<template>
  <post-detail/>
  <AddCommentComponent
    :post-id="postId"
    @comment-added="refreshComments"
  />  <CommentList :post-id="postId"/>
</template>

