package br.com.voltix.observability_backend.modules.dashboard.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class BucketClientConfig {

  @Bean
  public RestClient bucketRestClient(
      @Value("${app.bucket.base-url}") String baseUrl
    ) {
    return RestClient.builder()
        .baseUrl(baseUrl).build();
  }
}
