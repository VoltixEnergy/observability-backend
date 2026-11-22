package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

public record StatusDto(
    String message,
    int containersCount,
    int activeContainersCount
) {}