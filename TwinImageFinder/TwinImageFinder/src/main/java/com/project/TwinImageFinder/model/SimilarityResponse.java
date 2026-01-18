package com.project.TwinImageFinder.model;

public class SimilarityResponse {

    private double similarityPercent;
    private String result;

    public SimilarityResponse(double similarityPercent, String result) {
        this.similarityPercent = similarityPercent;
        this.result = result;
    }

    public double getSimilarityPercent() {
        return similarityPercent;
    }

    public String getResult() {
        return result;
    }
}
