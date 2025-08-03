package com.langchainexample.controller;

import com.langchainexample.config.AiConfig;
import com.langchainexample.controller.dto.ChatRequest;
import com.langchainexample.controller.dto.ChatResponse;
import com.langchainexample.model.BookModel;
import com.langchainexample.service.*;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.service.AiServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chat")
public class GenerativeController {

    private final GenerativeAiService generativeAiService;
    private final AiConfig aiConfig;

    @PostMapping
    public ChatResponse getChatResponse(@RequestBody ChatRequest request) {
        String response = generativeAiService.getResponse(request);
        return new ChatResponse(response);
    }

    @PostMapping("/extended")
    public ChatResponse getChatResponseExtended(@RequestBody ChatRequest request) {
        String response = generativeAiService.getResponseExtended(request);
        return new ChatResponse(response);
    }

    @PostMapping("/book")
    public BookModel getBookModelFromText(@RequestBody ChatRequest request) {
        return generativeAiService.getBookModelFromText(request.question());
    }

    @PostMapping("/tools")
    public ChatResponse getInformationWithTools(@RequestBody ChatRequest request) {
        return new ChatResponse(generativeAiService.getResponseWithTools(request));
    }
}