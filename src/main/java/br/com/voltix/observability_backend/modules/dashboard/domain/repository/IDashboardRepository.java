package br.com.voltix.observability_backend.modules.dashboard.domain.repository;

import java.util.UUID;

public interface IDashboardRepository {
  String getDashboardDataByCompanyId(UUID CompanyId);
}
