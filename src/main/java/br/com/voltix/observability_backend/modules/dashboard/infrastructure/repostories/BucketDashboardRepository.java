package br.com.voltix.observability_backend.modules.dashboard.infrastructure.repostories;

import br.com.voltix.observability_backend.modules.dashboard.domain.repository.IDashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.UUID;

@Repository
public class BucketDashboardRepository implements IDashboardRepository {

  private final RestClient client;
  private final String logPrefix;

  public BucketDashboardRepository(
      RestClient bucketRestClient,
      @Value("${app.log.prefix}") String logPrefix) {
    this.client = bucketRestClient;
    this.logPrefix = logPrefix;
  }

  @Override
  public String getDashboardDataByCompanyId(UUID companyId) {
    try {
      return client
          .get()
          .uri(logPrefix + companyId + ".json")
          .retrieve()
          .body(String.class);
    } catch (RuntimeException e) {
      throw new RuntimeException(e);
    }
  }
}