package com.atipera.githubapi;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class GithubService {

    private final GithubClient githubClient;

    GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    List<RepositoryDto> getRepositories(String username) {
        return githubClient.fetchRepositories(username).stream()
                .filter(repo -> !repo.fork())
                .map(repo -> new RepositoryDto(
                        repo.name(),
                        repo.owner().login(),
                        fetchBranches(username, repo.name())
                ))
                .toList();
    }

    private List<BranchDto> fetchBranches(String username, String repoName) {
        return githubClient.fetchBranches(username, repoName).stream()
                .map(branch -> new BranchDto(branch.name(), branch.commit().sha()))
                .toList();
    }
}