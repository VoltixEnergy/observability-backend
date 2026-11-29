package br.com.voltix.observability_backend.modules.ai.presentation.controllers;

import br.com.voltix.observability_backend.modules.ai.application.dtos.request.GetStacktraceResumeRequest;

import br.com.voltix.observability_backend.modules.ai.application.useCases.GetStacktraceResumeUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {

  @Autowired
  GetStacktraceResumeUseCase getStacktraceResumeUseCase;

  @PostMapping("/resume/stacktrace")
  public ResponseEntity<Map<String, String>> getStacktraceResume (
      @RequestBody @Valid GetStacktraceResumeRequest request
  ) {
    try {
      String message = getStacktraceResumeUseCase.execute(request);

      if (message == null || message.isBlank())
        throw new RuntimeException();

      Map<String, String> map = new HashMap<>();
      map.put("message", "");
      map.put("data", message);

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
