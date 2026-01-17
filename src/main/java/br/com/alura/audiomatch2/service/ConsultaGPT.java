package br.com.alura.audiomatch2.service;

import com.theokanning.openai.service.OpenAiService;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessageRole;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsultaGPT {

    private final OpenAiService service;

    public ConsultaGPT(@Value("${openai.api.key}") String apiKey) {
        if(apiKey == null || apiKey.isBlank()) {
            throw new RuntimeException("Chave da OpenAI não encontrada. Verifique o campo openai.api.key no application.properties.");
        }
        this.service = new OpenAiService(apiKey);
    }

    public String obterInformacao(String texto) {
        ChatMessage mensagem = new ChatMessage(ChatMessageRole.USER.value(), "Me dê um resumo sobre o artista: " + texto);

        ChatCompletionRequest requisicao = ChatCompletionRequest.builder()
                .model("gpt-4o-mini")
                .messages(List.of(mensagem))
                .maxTokens(500)
                .temperature(0.7)
                .build();

        var resposta = service.createChatCompletion(requisicao);

        return resposta.getChoices().get(0).getMessage().getContent().trim();
    }
}