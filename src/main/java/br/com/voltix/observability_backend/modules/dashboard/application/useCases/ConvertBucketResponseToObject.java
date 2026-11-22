package br.com.voltix.observability_backend.modules.dashboard.application.useCases;

import br.com.voltix.observability_backend.modules.dashboard.application.dtos.DashboardDataDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class ConvertBucketResponseToObject {

  @Autowired
  private ObjectMapper objectMapper;

  public DashboardDataDto execute(String jsonString) {
    return objectMapper.readValue(jsonString, DashboardDataDto.class);
  }

}
