package com.example.dtos;

import java.util.Map;

public class Source {
	
	private String source;
	private Map<String, Object> metadata;

	public Source() {
		super();
	}

	public Source(String source, Map<String, Object> metadata) {
		super();
		this.source = source;
		this.metadata = metadata;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public Map<String, Object> getMetadata() {
		return metadata;
	}

	public void setMetadata(Map<String, Object> metadata) {
		this.metadata = metadata;
	}

}