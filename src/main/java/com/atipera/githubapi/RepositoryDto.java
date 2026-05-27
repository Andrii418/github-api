package com.atipera.githubapi;

import java.util.List;

record RepositoryDto(String repositoryName, String ownerLogin, List<BranchDto> branches) {}