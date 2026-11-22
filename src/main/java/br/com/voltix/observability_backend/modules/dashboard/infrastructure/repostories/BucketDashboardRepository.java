package br.com.voltix.observability_backend.modules.dashboard.infrastructure.repostories;

import br.com.voltix.observability_backend.modules.dashboard.domain.repository.IDashboardRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class BucketDashboardRepository implements IDashboardRepository {
  @Override
  public UUID getDashboardDataByCompanyId(UUID CompanyId) {
    return CompanyId;
  }
}
