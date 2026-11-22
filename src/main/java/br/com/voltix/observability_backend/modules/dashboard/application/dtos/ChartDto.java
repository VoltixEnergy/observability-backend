package br.com.voltix.observability_backend.modules.dashboard.application.dtos;

import java.util.List;

public record ChartDto(
    List<List<Integer>> historic,
    ServerDto server
) {}