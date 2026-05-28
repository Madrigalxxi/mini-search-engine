package org.example.indexer;
import org.example.model.Document;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Maps each token to the list of documents that contain it.
 * Built once from a corpus, then supports O(1) average-time lookups.
 */
public class InvertedIndex {

    private final Map<String, List<Document>> index = new HashMap<>();
    private final Tokenizer tokenizer;

    /**
     * @param tokenizer used to break document content into tokens
     */
    public InvertedIndex(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    /**
     * Tokenizes every document and records which documents contain each token.
     * A document is listed at most once per token, even if the token repeats.
     *
     * @param documents the corpus to index
     */
    public void build(List<Document> documents) {
        for (Document document : documents) {
            List<String> tokens = tokenizer.tokenize(document.getContent());
            for (String token : tokens) {
                List<Document> postings = index.computeIfAbsent(token, key -> new ArrayList<>());
                if (!postings.contains(document)) {
                    postings.add(document);
                }
            }
        }
    }

    /**
     * Returns all documents containing the given token.
     *
     * @param token the search token (assumed already normalized/lowercased)
     * @return documents containing the token; empty list if none
     */
    public List<Document> lookup(String token) {
        return index.getOrDefault(token, List.of());
    }
}