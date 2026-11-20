package com.example.dtos;

public class ChatRequest {
	
	private String prompt;

	public ChatRequest() {
		super();
	}

	public ChatRequest(String prompt) {
		super();
		this.prompt = prompt;
	}

	public String getPrompt() {
		return prompt;
	}

	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}

}
