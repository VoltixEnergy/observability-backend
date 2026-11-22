package br.com.voltix.observability_backend.modules.dashboard.presentation.controllers;

import br.com.voltix.observability_backend.modules.dashboard.application.useCases.ConvertBucketResponseToObject;
import br.com.voltix.observability_backend.modules.dashboard.application.useCases.GetDataUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

  @Autowired
  private GetDataUseCase getDataUseCase;

  @Autowired
  private ConvertBucketResponseToObject convertBucketResponseToObject;

  @GetMapping()
  public ResponseEntity<Map<String, String>> getData (HttpServletRequest request) {
    try {
      UUID companyId = UUID.fromString(request.getAttribute("company_id").toString().replaceAll("\"", ""));
      String bucketResponse = this.getDataUseCase.execute(companyId);

      // DashboardDataDto data = convertBucketResponseToEntity.execute(bucketResponse);

      Map<String, String> map = new HashMap<>();
      map.put("message", "Dados coletados com sucesso.");
      map.put("data", bucketResponse);

      Map<String, String> body = new HashMap<>(map);

      return ResponseEntity.status(HttpStatus.OK).body(body);

    } catch (RuntimeException e) {

      e.printStackTrace();

      Map<String, String> map = new HashMap<>();
      map.put("message", "Algo deu errado. Tente novamente mais tarde.");

      Map<String, String> body = new HashMap<>(map);

      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
  }
}
