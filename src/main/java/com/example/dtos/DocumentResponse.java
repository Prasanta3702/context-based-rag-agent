package com.example.dtos;

public class DocumentResponse {
	private String id;
	private String fileName;
	private int noOfChunks;

	public DocumentResponse() {
		super();
	}

	public DocumentResponse(String id, String fileName, int noOfChunks) {
		super();
		this.id = id;
		this.fileName = fileName;
		this.noOfChunks = noOfChunks;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public int getNoOfChunks() {
		return noOfChunks;
	}

	public void setNoOfChunks(int noOfChunks) {
		this.noOfChunks = noOfChunks;
	}

}
