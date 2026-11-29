package br.com.voltix.observability_backend.modules.ai.domain.repository;

import br.com.voltix.observability_backend.modules.ai.application.dtos.request.GetStacktraceResumeRequest;

public interface IAiChat {
  public String getStacktraceResume(String message, String stacktrace);
}
