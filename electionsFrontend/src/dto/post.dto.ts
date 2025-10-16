// ref: https://medium.com/js-dojo/vue-js-typescript-best-practices-5-class-based-fetching-with-axios-using-dto-architecture-a2bf80102162
export interface PostCreateDto {
  title: string
  content: string
  publishedBy: string
}

export interface PostResponseDto {
  postId: number
  title: string
  content: string
  publishingDate: string
  publishedBy: string
}
