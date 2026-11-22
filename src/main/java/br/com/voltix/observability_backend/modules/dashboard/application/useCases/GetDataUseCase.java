package br.com.voltix.observability_backend.modules.dashboard.application.useCases;

import br.com.voltix.observability_backend.modules.dashboard.domain.repository.IDashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetDataUseCase {

  @Autowired
  private IDashboardRepository repository;

  public String execute (UUID companyId) {
    return repository.getDashboardDataByCompanyId(companyId);
  }


}
