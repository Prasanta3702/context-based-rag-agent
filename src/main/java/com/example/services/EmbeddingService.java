package com.example.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

	private final VectorStore vectorStore;
	private final List<Document> storedDocuments = new CopyOnWriteArrayList<Document>();
	
	@Autowired
	private EmbeddingModel embeddingModel;

	public EmbeddingService(VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}

	public void saveChunks(List<String> chunks, String documentId, String fileName) {

		List<Document> documents = new ArrayList<Document>();

		for (int i = 0; i < chunks.size(); i++) {

			Map<String, Object> metadata = new HashMap<String, Object>();
			metadata.put("documentId", documentId);
			metadata.put("fileName", fileName);
			metadata.put("chunkIndex", i);

			Document document = new Document(chunks.get(i), metadata);
			documents.add(document);

		}
		
		vectorStore.add(documents);
		storedDocuments.addAll(documents);
		
	}

	public List<Document> searchChunks(String query) {
		SearchRequest searchRequest = SearchRequest.builder()
				.query(query)
				.topK(3)
				.similarityThreshold(0.0)
				.build();
		
		return vectorStore.similaritySearch(searchRequest);
	}
	
	public float[] getEmbedding(String chunk) {
		return embeddingModel.embed(chunk);
	}
	
	public List<Document> vectors() {
		return storedDocuments;
	}
	
}
