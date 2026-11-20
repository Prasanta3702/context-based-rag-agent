package com.example.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ChunkService {

	private static final int CHUNK_SIZE = 500;
	private static final int OVERLAP = 100;
	
	public List<String> splitText(String text) throws Exception {
		
		if (text == null || text.isBlank()) {
			throw new RuntimeException("File is null or blank!");
		}
		
		List<String> chunks = new ArrayList<>();
		
		int start = 0;
		while(start < text.length()) {
			
			int end = Math.min(start + CHUNK_SIZE, text.length());
			
			String chunk = text.substring(start, end);
			
			chunks.add(chunk);
			
			if (end == text.length()) {
				break;
			}
			
			start = end - OVERLAP;
		}
		
		return chunks;
		
	}

}
