package org.example.ranker;

import org.example.indexer.InvertedIndex;
import org.example.indexer.Tokenizer;
import org.example.model.Document;
import org.example.model.SearchResult;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Ranks documents against a query using TF-IDF scoring.
 * Score for a document = sum over query terms of (TF * IDF).
 */
public class TFIDFRanker {

    private static final int SNIPPET_LENGTH = 150;

    private final InvertedIndex index;
    private final Tokenizer tokenizer;
    private final int totalDocuments;

    /**
     * @param index          the built inverted index
     * @param tokenizer      tokenizes the incoming query
     * @param totalDocuments size of the corpus, used for IDF
     */
    public TFIDFRanker(InvertedIndex index, Tokenizer tokenizer, int totalDocuments) {
        this.index = index;
        this.tokenizer = tokenizer;
        this.totalDocuments = totalDocuments;
    }

    /**
     * Ranks documents by relevance to the query, highest score first.
     *
     * @param query the raw search string
     * @return ranked results; empty if no document matches any term
     */
    public List<SearchResult> rank(String query) {
        List<String> queryTokens = tokenizer.tokenize(query);
        Map<Document, Double> scores = new HashMap<>();

        for (String term : queryTokens) {
            List<Document> matching = index.lookup(term);
            if (matching.isEmpty()) {
                continue;
            }
            double idf = computeIdf(matching.size());
            for (Document document : matching) {
                double tf = computeTf(term, document);
                scores.merge(document, tf * idf, Double::sum);
            }
        }

        return toSortedResults(scores);
    }

    /**
     * Term frequency: occurrences of the term within the document's tokens.
     */
    private double computeTf(String term, Document document) {
        List<String> tokens = tokenizer.tokenize(document.getContent());
        long count = tokens.stream().filter(token -> token.equals(term)).count();
        return (double) count;
    }

    /**
     * Inverse document frequency: log(totalDocs / docsContainingTerm).
     */
    private double computeIdf(int documentsContainingTerm) {
        return Math.log((double) totalDocuments / documentsContainingTerm);
    }

    private List<SearchResult> toSortedResults(Map<Document, Double> scores) {
        List<SearchResult> results = new ArrayList<>();
        for (Map.Entry<Document, Double> entry : scores.entrySet()) {
            Document document = entry.getKey();
            results.add(new SearchResult(
                    document.getName(),
                    entry.getValue(),
                    buildSnippet(document.getContent())
            ));
        }
        results.sort(Comparator.comparingDouble(SearchResult::getScore).reversed());
        return results;
    }

    private String buildSnippet(String content) {
        if (content.length() <= SNIPPET_LENGTH) {
            return content;
        }
        return content.substring(0, SNIPPET_LENGTH) + "...";
    }
}
