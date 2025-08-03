package com.langchainexample.service;

import dev.langchain4j.agent.tool.Tool;

public interface TechnicalExpert {
    @dev.langchain4j.service.UserMessage("""
            You are a technical expert.
            Analyze the following user request under a technical point of view and provide the best possible answer.
            The user request is {{it}}.
            """)
    @Tool("A technical expert")
    String technicalRequest(String request);
}
