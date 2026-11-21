package com.example.dtos;

public class EmbeddedResponse {
	private float[] vectors;

	public EmbeddedResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmbeddedResponse(float[] vectors) {
		super();
		this.vectors = vectors;
	}

	public float[] getVectors() {
		return vectors;
	}

	public void setVectors(float[] vectors) {
		this.vectors = vectors;
	}

}
