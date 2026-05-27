package com.atipera.githubapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Component
class GithubClient {

    private final RestClient restClient;

    GithubClient(@Value("${github.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Accept", "application/vnd.github+json")
                .defaultHeader("X-GitHub-Api-Version", "2022-11-28")
                .build();
    }

    List<GithubRepository> fetchRepositories(String username) {
        GithubRepository[] repositories = restClient.get()
                .uri("/users/{username}/repos", username)
                .retrieve()
                .body(GithubRepository[].class);
        return repositories == null ? List.of() : Arrays.asList(repositories);
    }

    List<GithubBranch> fetchBranches(String username, String repoName) {
        GithubBranch[] branches = restClient.get()
                .uri("/repos/{username}/{repo}/branches", username, repoName)
                .retrieve()
                .body(GithubBranch[].class);
        return branches == null ? List.of() : Arrays.asList(branches);
    }
}