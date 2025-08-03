package com.langchainexample.controller;

import com.langchainexample.controller.dto.ChatRequest;
import com.langchainexample.controller.dto.ChatResponse;
import com.langchainexample.model.BookModel;
import com.langchainexample.service.GenerativeAiService;
import dev.langchain4j.data.message.ChatMessage;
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
}