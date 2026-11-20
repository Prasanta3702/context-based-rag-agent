package com.example.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import com.example.dtos.ChatResponse;

@Service
public class ChatService {

	private final ChatClient chatClient;
	private final EmbeddingService embeddingService;

	public ChatService(ChatClient chatClient, EmbeddingService embeddingService) {
		this.chatClient = chatClient;
		this.embeddingService = embeddingService;
	}

	public ChatResponse ask(String query) throws Exception {

		ChatResponse chatResponse = new ChatResponse();
		
		// Find the relevant context
		List<Document> chunks = embeddingService.searchChunks(query);
		
		if (chunks.isEmpty()) {
			chatResponse.setResponse("I couldn't find relevant information in this CV.");
			return chatResponse;
		}
		
		String context = chunks.stream().map(Document::getText).collect(Collectors.joining("\n\n"));
	
		String userPrompt = """
				CV CONTEXT:
				%s
				
				USER QUERY:
				%s
				
				Provide your answer based on the CV context.
				""".formatted(context, query);
		
		String response = chatClient
				.prompt()
				.user(userPrompt)
				.call()
				.content();
		
		chatResponse.setResponse(response);
		
		return chatResponse;
	}

}
