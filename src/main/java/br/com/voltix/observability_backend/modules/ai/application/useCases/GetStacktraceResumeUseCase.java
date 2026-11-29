package br.com.voltix.observability_backend.modules.ai.application.useCases;

import br.com.voltix.observability_backend.modules.ai.application.dtos.request.GetStacktraceResumeRequest;
import br.com.voltix.observability_backend.modules.ai.domain.repository.IAiChat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetStacktraceResumeUseCase {

  @Autowired
  private IAiChat aiChat;

  public String execute (GetStacktraceResumeRequest request) {
    return aiChat.getStacktraceResume(request.message(), request.stacktrace());
  }
}
