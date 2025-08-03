package com.langchainexample.service;

import com.langchainexample.controller.dto.ChatRequest;
import com.langchainexample.controller.dto.ChatResponse;

public interface GenerativeAiService {
    String getResponse(ChatRequest request);
}
