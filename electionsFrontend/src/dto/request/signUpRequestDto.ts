export interface SignUpRequestDto {
  username: string;
  email: string;
  plainTextPassword: string;
  plainTextPasswordRepeat: string;
  dateOfBirth: Date;
}
