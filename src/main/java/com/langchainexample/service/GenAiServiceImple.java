package com.langchainexample.service;

import com.langchainexample.controller.dto.ChatRequest;
import com.langchainexample.model.BookModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenAiServiceImple implements GenerativeAiService {

    private final Assistant assistant;
    private final RAGAssistant ragAssistant;
    private final RouterAgent routerAgent;

    public GenAiServiceImple(Assistant assistant, RAGAssistant ragAssistant, RouterAgent routerAgent) {
        this.assistant = assistant;
        this.ragAssistant = ragAssistant;
        this.routerAgent = routerAgent;
    }

    @Override
    public String getResponse(ChatRequest request) {
        return assistant.chat(request.id(), request.question());
    }

    @Override
    public String getResponseExtended(ChatRequest request) {
        return ragAssistant.chat(request.id(), request.question());
    }

    @Override
    public BookModel getBookModelFromText(String question) {
        List<String> genres = List.of("Fiction", "Mystery", "Fantasy", "Science Fiction", "Romance", "Non-Fiction", "Thriller", "Historical Fiction", "Young Adult", "Horror");
        return assistant.extractBookFromText(question, genres);
    }

    @Override
    public String getResponseWithTools(ChatRequest request) {
        return routerAgent.askToExpert(request.question());
    }

    // @Override
    // public String getResponse(ChatRequest request) {
    // List<ChatMessage> messages = new ArrayList<>();
    // messages.add(SystemMessage.systemMessage("Respond in French"));
    // messages.add(UserMessage.userMessage(request.question()));
    // OpenAiChatModel chatModel = OpenAiChatModel.builder()
    // .apiKey("demo")
    // .modelName("gpt-4o-mini")
    // .build();
    // return chatModel.generate(messages).content().text();
    // }
}
