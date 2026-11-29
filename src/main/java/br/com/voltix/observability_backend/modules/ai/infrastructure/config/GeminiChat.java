package br.com.voltix.observability_backend.modules.ai.infrastructure.config;

import br.com.voltix.observability_backend.modules.ai.domain.repository.IAiChat;
import br.com.voltix.observability_backend.modules.ai.infrastructure.prompts.ResumeStacktracePrompt;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiChat implements IAiChat {

  @Autowired
  private final GoogleGenAiChatModel chatModel;
  private final ResumeStacktracePrompt resumeStacktracePrompt = new ResumeStacktracePrompt();

  public GeminiChat(GoogleGenAiChatModel chatModel) {
    this.chatModel = chatModel;
  }

  @Override
  public String getStacktraceResume(String message, String stacktrace) {
    ChatResponse chatResponse = chatModel.call(
        resumeStacktracePrompt.create(message, stacktrace)
    );

    return chatResponse.getResult().getOutput().getText();
  }
}
