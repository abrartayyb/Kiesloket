export interface ExistingCommentDto {
  username: string;
  commentContent: string;
  publishingDate: Date;
  commentId: number;
  isAdminComment: boolean;
}
