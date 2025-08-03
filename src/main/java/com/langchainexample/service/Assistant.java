package com.langchainexample.service;

import com.langchainexample.model.BookModel;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

import java.util.List;

public interface Assistant {

    @SystemMessage("""
            You are a helpful assistant. Try to respond in a fair and warm manner.
            if you don't know the answer, say "I don't know".
            """)
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);

    @SystemMessage("""
            Extract information about a book from the provided text and return it as a JSON object.
            The response must be valid JSON with the following structure:
            {
              "id": null,
              "title": "book title",
              "description": "book description",
              "genre": "book genre",
              "dateOfPublication": "YYYY-MM-DD",
              "author": "author name"
            }

            If any information is not available, use null for that field.
            The genre should be selected from this list: {{genres}}.
            If the book's genre is not in the list, choose the closest match or use null.
            Only return the JSON object, no additional text.
            """)
    BookModel extractBookFromText(@UserMessage @V("text") String text, @V("genres") List<String> genres);
}
