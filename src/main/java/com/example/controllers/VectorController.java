package com.example.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dtos.DocumentResponse;
import com.example.services.EmbeddingService;

@RestController
@RequestMapping("api/vectors")
@CrossOrigin("http://localhost:5173")
public class VectorController {

	private final EmbeddingService embeddingService;

	public VectorController(EmbeddingService embeddingService) {
		this.embeddingService = embeddingService;
	}

	@GetMapping
	public ResponseEntity<?> getVectors() {
		List<Document> documents = embeddingService.vectors();

		List<DocumentResponse> documentResponse = documents.stream().collect(
				Collectors.groupingBy(doc -> doc.getMetadata().get("documentId").toString(), Collectors.toList()))
				.entrySet().stream().map(entry -> {

					List<Document> chunks = entry.getValue();

					String documentId = entry.getKey();

					String fileName = chunks.get(0).getMetadata().getOrDefault("fileName", "File name not found")
							.toString();

					int chunkCount = chunks.size();

					return new DocumentResponse(documentId, fileName, chunkCount);
				}).toList();

		return ResponseEntity.ok(documentResponse);
	}

}
