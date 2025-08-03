package com.langchainexample.service;

import dev.langchain4j.agent.tool.Tool;

public interface MedicalExpert {
    @dev.langchain4j.service.UserMessage("""
            You are a medical expert.
            Analyze the following user request under a medical point of view and provide the best possible answer.
            The user request is {{it}}.
            """)
    @Tool("A medical expert")
    String medicalRequest(String request);
}
