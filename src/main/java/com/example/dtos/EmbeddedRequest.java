package com.example.dtos;

public class EmbeddedRequest {
	private String chunk;

	public EmbeddedRequest() {
		super();
	}

	public EmbeddedRequest(String chunk) {
		this.chunk = chunk;
	}

	public String getChunk() {
		return chunk;
	}

	public void setChunk(String chunk) {
		this.chunk = chunk;
	}

}
