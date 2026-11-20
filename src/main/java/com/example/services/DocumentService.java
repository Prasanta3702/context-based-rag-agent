package com.example.services;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {

	private final ChunkService chunkService;
	private final EmbeddingService embeddingService;

	public DocumentService(ChunkService chunkService, EmbeddingService embeddingService) {
		this.chunkService = chunkService;
		this.embeddingService = embeddingService;
	}

	public String upload(MultipartFile file) throws Exception {

		if (file.isEmpty()) {
			throw new RuntimeException("File is empty!");
		}

		String extractedText = extractText(file);

		List<String> chunks = chunkService.splitText(extractedText);
		
		String documentId = UUID.randomUUID().toString();
		
		embeddingService.saveChunks(chunks, documentId, file.getOriginalFilename());

		return documentId;

	}
	
	public String extractText(MultipartFile file) throws IOException {

		try (PDDocument document = Loader.loadPDF(file.getBytes())) {
			PDFTextStripper ts = new PDFTextStripper();
			String text = ts.getText(document);
			return text;
		}
	}

}
