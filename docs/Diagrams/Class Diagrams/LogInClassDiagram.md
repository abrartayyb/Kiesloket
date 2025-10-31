```mermaid

classDiagram
    class LogInController {
        - LogInServiceInterface logInServiceInterface
        - SessionServiceInterface sessionServiceInterface
        - UserRepository userRepository
        + LogInController(LogInServiceInterface, SessionServiceInterface, UserRepository)
        + handleLogin(LogInRequestDto) ResponseEntity
        + handleLogout() ResponseEntity
    }

    class LogInServiceInterface {
        << interface >>
        + logInUser(LogInRequestDto) LogInResponseDto
    }

    class LogInServiceImplementation {
        - UserRepository userRepository
        - PasswordRepository passwordRepository
        + LogInServiceImplementation(UserRepository, PasswordRepository)
        + logInUser(LogInRequestDto) LogInResponseDto
        - validateUserCredentials(LogInRequestDto, LogInResponseDto) boolean
        - hasRequiredFields(LogInRequestDto) boolean
        - userExists(String) boolean
        - isPasswordCorrect(String, String) boolean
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

    class LogInRequestDto {
        - String email
        - String password
        + getEmail() String
        + setEmail(String) void
        + getPassword() String
        + setPassword(String) void
    }

    class LogInResponseDto {
        - boolean success
        - String returnMessage
        + isSuccess() boolean
        + setSuccess(boolean) void
        + getReturnMessage() String
        + setReturnMessage(String) void
    }

    class LogOutResponseDto {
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
        + findByUserEmail(String) Password
    }

    LogInController --> LogInServiceInterface
    LogInController --> SessionServiceInterface
    LogInController --> UserRepository
    LogInServiceImplementation ..|> LogInServiceInterface
    LogInServiceImplementation --> UserRepository
    LogInServiceImplementation --> PasswordRepository
    SessionServiceImplement ..|> SessionServiceInterface
    SessionServiceImplement --> UserRepository
    SessionServiceImplement --> JWToken
    LogInController ..> LogInRequestDto
    LogInController ..> LogInResponseDto
    LogInController ..> LogOutResponseDto
    LogInServiceImplementation ..> LogInRequestDto
    LogInServiceImplementation ..> LogInResponseDto
    LogInServiceImplementation ..> User
    LogInServiceImplementation ..> Password
    
````