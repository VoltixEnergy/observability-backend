package br.com.voltix.observability_backend.modules.ai.application.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record GetStacktraceResumeRequest(
    @NotBlank(message = "Mensagem está vazia")
    String message,

    @NotBlank(message = "Stacktrace está vazia")
    String stacktrace

) { }
