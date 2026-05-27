package com.atipera.githubapi;

record GithubRepository(
        String name,
        Owner owner,
        boolean fork
) {
    record Owner(String login) {}
}