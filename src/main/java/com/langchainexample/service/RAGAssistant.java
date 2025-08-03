package com.langchainexample.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface RAGAssistant {

    @SystemMessage("""
              You are a helpful assistant. Try to respond in a fair and warm manner.
            if you don't know the answer, say "I don't know"
            """)
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}
