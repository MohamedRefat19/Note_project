package com.NoteProject.NoteProject.Service;

import com.theokanning.openai.OpenAiService;
import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.completion.CompletionResult;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {
    @Value("${openai.api.key}")
    private String apiKey;
    private OpenAiService openAiService;
    @PostConstruct
    public void init() {
        this.openAiService = new OpenAiService(apiKey);
    }
    public String summarize(String content) {
        CompletionRequest request = CompletionRequest.builder()
                .prompt("Summarize the following text:\n" + content)
                .model("text-davinci-003")
                .maxTokens(100)
                .temperature(0.7)
                .build();

        CompletionResult result = openAiService.createCompletion(request);
        return result.getChoices().get(0).getText().trim();
    }
}
