package com.atipera.githubapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RestController
@RequestMapping("/api")
class GithubController {

    private final GithubService githubService;

    GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/users/{username}/repositories")
    ResponseEntity<List<RepositoryDto>> getRepositories(@PathVariable String username) {
        List<RepositoryDto> repositories = githubService.getRepositories(username);
        return ResponseEntity.ok(repositories);
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    ResponseEntity<ErrorDto> handleNotFound(HttpClientErrorException.NotFound ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto(HttpStatus.NOT_FOUND.value(), "GitHub user not found"));
    }
}