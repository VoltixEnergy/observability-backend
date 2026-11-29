package br.com.voltix.observability_backend.modules.ai.infrastructure.config;

import com.google.genai.Client;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {
  @Value("${spring.ai.google.genai.api-key}")
  private String apiKey;

  @Bean
  public GoogleGenAiChatModel chatModel() {
    Client client = Client.builder()
        .apiKey(apiKey)
        .build();

    return GoogleGenAiChatModel.builder()
        .genAiClient(client)
        .options(
            GoogleGenAiChatOptions.builder()
                .model("gemini-3.5-flash-lite")
                .temperature(0.4)
                .build()
        )
        .build();
  }
}