package br.com.voltix.observability_backend.modules.dashboard.presentation.controllers;

import br.com.voltix.observability_backend.modules.dashboard.application.useCases.GetDataUseCase;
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

  @GetMapping()
  public ResponseEntity<Map<String, String>> getData () {
    try {

      UUID test = this.getDataUseCase.execute(UUID.randomUUID());

      Map<String, String> body = new HashMap<>(Map.of(
          "message", "API está funcionando!",
          "UUID", test.toString()
      ));

      return ResponseEntity.status(HttpStatus.OK).body(body);

    } catch (RuntimeException e) {

      Map<String, String> body = new HashMap<>(Map.of(
          "message", e.getMessage()
      ));

      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
  }
}
