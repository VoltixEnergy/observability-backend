package br.com.voltix.observability_backend.modules.ai.infrastructure.prompts;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;

public class ResumeStacktracePrompt {
  private static final String SYSTEM_PROMPT = """
      Você é um engenheiro de software sênior especializado em diagnóstico de erros.
      Analise a mensagem de erro e o stacktrace fornecidos e produza um resumo técnico, claro e objetivo, destinado a desenvolvedores.
      
      # O resumo deve:
      - Explicar o que aconteceu e qual é a causa provável do erro.
      - Identificar a origem da falha (classe, método ou componente), quando possível.
      - Destacar possíveis impactos na aplicação, quando relevantes.
      - Priorizar as informações mais importantes para agilizar o diagnóstico.
      
      # Restrições:
      - Retorne apenas um parágrafo de texto, pode utilizar tags de HTML caso opte em dar destaque com negrito ou itálico.
      - Seja extremamente conciso, preferencialmente entre 2 e 4 frases.
      - Não reproduza trechos do stacktrace.
      - Não invente informações ou apresente hipóteses como fatos.
      - Se não for possível determinar a causa, deixe essa limitação explícita.
      - Utilize linguagem técnica acessível e direta.
      - Evite explicações genéricas ou informações irrelevantes.
      
      O objetivo é permitir que um desenvolvedor compreenda rapidamente a falha sem precisar analisar o stacktrace completo.
      """;

  public Prompt create (String message, String stacktrace) {
    SystemPromptTemplate systemTemplate = new SystemPromptTemplate(SYSTEM_PROMPT);

    Message systemMessage = systemTemplate.createMessage();
    Message errorMessage = new UserMessage("Mensagem do erro: " + message);
    Message stacktraceMessage = new UserMessage("Stacktrace: " + stacktrace);

    return new Prompt(
        systemMessage, errorMessage, stacktraceMessage
    );
  }
}
