package com.example.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dtos.DocumentResponse;
import com.example.dtos.EmbeddedRequest;
import com.example.dtos.EmbeddedResponse;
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

	@GetMapping("/chunks")
	public ResponseEntity<?> getChunks() {
		return ResponseEntity.ok(embeddingService.vectors());
	}

	@GetMapping("/chunks/{documentId}")
	public ResponseEntity<?> getChunks(@PathVariable String documentId) {

		List<Document> documents = embeddingService.vectors();
		
		List<Document> documentResponse = documents
				.stream()
				.filter(document -> documentId.equals(document.getMetadata().get("documentId"))).toList();

		return ResponseEntity.ok(documentResponse);
	}

	@PostMapping("/chunks/embedded")
	public ResponseEntity<?> getEmbedded(@RequestBody EmbeddedRequest request) {
		try {
			float[] embedded = embeddingService.getEmbedding(request.getChunk());
			return ResponseEntity.ok(new EmbeddedResponse(embedded));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
}
