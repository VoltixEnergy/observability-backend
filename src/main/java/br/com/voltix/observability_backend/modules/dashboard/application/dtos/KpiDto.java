package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

public record KpiDto(
    StatusDto status,
    String errorRate,
    LogsVolumeDto logsVolume,
    int errorCounting
) {}
