package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

import java.util.List;

public record ServerDto(
    List<String> labels,
    List<Integer> data
) {}
