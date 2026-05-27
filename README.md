# GitHub API

Spring Boot application that exposes a REST API for listing GitHub user repositories.

## Stack

- Java 25
- Spring Boot 4
- Gradle (Kotlin DSL)

## Running the application

```bash
./gradlew bootRun
```

Application starts on port 8080. You can test it in your browser or with curl:
http://localhost:8080/api/users/Andrii418/repositories

## API

### Get repositories for a user
GET /api/users/{username}/repositories

Returns all non-fork repositories with their branches and last commit SHA.

**Success response (200):**
```json
[
  {
    "repositoryName": "example-repo",
    "ownerLogin": "username",
    "branches": [
      {
        "name": "main",
        "sha": "abc123"
      }
    ]
  }
]
```

**User not found (404):**
```json
{
  "status": 404,
  "message": "GitHub user not found"
}
```

## Running tests

```bash
./gradlew test
```