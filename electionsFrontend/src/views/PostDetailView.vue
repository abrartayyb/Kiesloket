<script setup lang="ts">
import PostDetail from '@/components/PostDetail.vue'
import AddCommentComponent from "@/components/AddCommentComponent.vue";
import {useRoute} from "vue-router";
import CommentList from "@/components/CommentComponent.vue";
import {CommentService} from "@/service/commentService.ts";
import {ref} from "vue";


const route = useRoute()
const postId = Number(route.params.id)
const commentListKey = ref(0)

const refreshComments = () => {
  commentListKey.value++
}
</script>

<template>
  <post-detail/>
  <AddCommentComponent
    :post-id="postId"
    @comment-added="refreshComments"
  />
  <CommentList
    :post-id="postId"
    :key="commentListKey"/>
</template>
