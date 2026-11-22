package br.com.voltix.observability_backend.modules.dashboard.domain.repository;

import java.util.UUID;

public interface IDashboardRepository {
  // por enquanto, está como UUID para testes, pois ainda não sei o que será retornado do Bucket
  UUID getDashboardDataByCompanyId(UUID CompanyId);
}
