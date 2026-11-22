package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

import br.com.voltix.observability_backend.modules.dashboard.domain.valueObjects.Levels;

import java.util.List;
import java.util.Map;

public record LogDto(
    Levels level,
    String initialDate,
    String endDate,
    String scope,
    Integer count,
    String message,
    String stacktrace,
    Map<String, List<String>> instances
) {}
