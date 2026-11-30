package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

import java.util.List;

public record DashboardDataDto(
    ChartDto chart,
    KpiDto kpis,
    List<LogDto> logs,
    String lastModification
) {}