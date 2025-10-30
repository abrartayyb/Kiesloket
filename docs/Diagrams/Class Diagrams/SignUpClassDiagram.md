```mermaid

classDiagram
    class SignUpController {
        - SignUpServiceInterface signUpServiceInterface
        - SessionServiceInterface sessionServiceInterface
        - UserRepository userRepository
        + SignUpController(SignUpServiceInterface, SessionServiceInterface, UserRepository)
        + signUp(SignUpRequestDto) ResponseEntity
    }

    class SignUpServiceInterface {
        << interface >>
        + signUp(SignUpRequestDto) SignUpResponseDto
        + checkUserInput(SignUpRequestDto, SignUpResponseDto) boolean
        + createUser(SignUpRequestDto, SignUpResponseDto) boolean
    }

    class SignUpServiceImplementation {
        - UserRepository userRepository
        - PasswordRepository passwordRepository
        + SignUpServiceImplementation(UserRepository, PasswordRepository)
        + signUp(SignUpRequestDto) SignUpResponseDto
        + checkUserInput(SignUpRequestDto, SignUpResponseDto) boolean
        + createUser(SignUpRequestDto, SignUpResponseDto) boolean
        - createPassword(User, String, SignUpResponseDto) boolean
        - requestContainsEmptyFieldsCheck(SignUpRequestDto) boolean
        - checkPassword(SignUpRequestDto, SignUpResponseDto) boolean
        - checkDateOfBirth(SignUpRequestDto) boolean
        - hashPassword(String) String
        - generateExpiryDate() Date
        - assignUserType() UserType
    }

    class SessionServiceInterface {
        << interface >>
        + createSession(User) String
        + validateToken(String) JWToken
        + getUserTypeFromSession(String) UserType
        + getUsernameFromSession(String) String
        + isTokenValid(String) boolean
    }

    class SessionServiceImplement {
        - UserRepository userRepository
        - String jwtSecret
        - String jwtIssuer
        - int jwtExpiration
        + SessionServiceImplement(UserRepository)
        + createSession(User) String
        + validateToken(String) JWToken
        + getUserTypeFromSession(String) UserType
        + getUsernameFromSession(String) String
        + isTokenValid(String) boolean
    }

    class JWToken {
        - String callName
        + JWToken(String)
        + encode(String, String, int) String
        + decode(String, String, String) JWToken
        + getCallName() String
        - getKey(String) Key
    }

    class SignUpRequestDto {
        + String username
        + String email
        + String plainTextPassword
        + String plainTextPasswordRepeat
        + Date dateOfBirth
        + getUsername() String
        + setUsername(String) void
        + getEmail() String
        + setEmail(String) void
        + getPlainTextPassword() String
        + setPlainTextPassword(String) void
        + getPlainTextPasswordRepeat() String
        + setPlainTextPasswordRepeat(String) void
        + getDateOfBirth() Date
        + setDateOfBirth(Date) void
    }

    class SignUpResponseDto {
        - boolean success
        - String returnMessage
        + isSuccess() boolean
        + setSuccess(boolean) void
        + getReturnMessage() String
        + setReturnMessage(String) void
    }

    class User {
        - String email
        - String userName
        - UserType userType
        - Date dateOfBirth
        + getEmail() String
        + setEmail(String) void
        + getUserName() String
        + setUserName(String) void
        + getUserType() UserType
        + setUserType(UserType) void
        + getDateOfBirth() Date
        + setDateOfBirth(Date) void
    }

    class Password {
        - String userEmail
        - String userName
        - String password
        - Date expiresAt
        + getUserEmail() String
        + setUserEmail(String) void
        + getUserName() String
        + setUserName(String) void
        + getPassword() String
        + setPassword(String) void
        + getExpiresAt() Date
        + setExpiresAt(Date) void
    }

    class UserRepository {
        << interface >>
        + save(User) User
        + getUsersByEmail(String) List~User~
        + getUsersByUserName(String) List~User~
        + getUserByEmail(String) User
    }

    class PasswordRepository {
        << interface >>
        + save(Password) Password
    }

    SignUpController --> SignUpServiceInterface
    SignUpController --> SessionServiceInterface
    SignUpController --> UserRepository
    SessionServiceImplement ..|> SessionServiceInterface
    SessionServiceImplement --> UserRepository
    SessionServiceImplement --> JWToken
    SignUpServiceImplementation ..|> SignUpServiceInterface
    SignUpServiceImplementation --> UserRepository
    SignUpServiceImplementation --> PasswordRepository
    SignUpServiceImplementation ..> SignUpRequestDto
    SignUpServiceImplementation ..> SignUpResponseDto
    SignUpServiceImplementation ..> User
    SignUpServiceImplementation ..> Password
    SignUpController ..> SignUpRequestDto
    SignUpController ..> SignUpResponseDto

```