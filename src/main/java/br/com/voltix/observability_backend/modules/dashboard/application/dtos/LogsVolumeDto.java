package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

public record LogsVolumeDto(
    int total,
    int infos,
    int warnings,
    int errors
) {}