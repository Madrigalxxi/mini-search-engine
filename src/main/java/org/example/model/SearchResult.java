package org.example.model;

/**
 * A single ranked search hit: which document matched, its relevance
 * score, and a short preview snippet.
 */
public class SearchResult {

    private final String documentName;
    private final double score;
    private final String snippet;

    public SearchResult(String documentName, double score, String snippet) {
        this.documentName = documentName;
        this.score = score;
        this.snippet = snippet;
    }

    public String getDocumentName() {
        return documentName;
    }

    public double getScore() {
        return score;
    }

    public String getSnippet() {
        return snippet;
    }

    @Override
    public String toString() {
        return String.format("%s (score=%.4f): %s", documentName, score, snippet);
    }
}