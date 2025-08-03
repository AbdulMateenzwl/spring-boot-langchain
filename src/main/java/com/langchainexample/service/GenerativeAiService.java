package com.langchainexample.service;

import com.langchainexample.controller.dto.ChatRequest;
import com.langchainexample.controller.dto.ChatResponse;
import com.langchainexample.model.BookModel;

public interface GenerativeAiService {
    String getResponse(ChatRequest request);

    String getResponseExtended(ChatRequest request);

    BookModel getBookModelFromText(String question);

    String getResponseWithTools(ChatRequest request);
}
