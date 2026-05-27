package com.atipera.githubapi;

record GithubBranch(
        String name,
        Commit commit
) {
    record Commit(String sha) {}
}