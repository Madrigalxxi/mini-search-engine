package org.example.ranker;


import org.example.indexer.InvertedIndex;
import org.example.indexer.Tokenizer;
import org.example.model.Document;
import org.example.model.SearchResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TFIDFRankerTest {

    private Tokenizer tokenizer;

    @BeforeEach
    void setUp() {
        tokenizer = new Tokenizer();
    }

    private TFIDFRanker buildRanker(List<Document> documents) {
        InvertedIndex index = new InvertedIndex(tokenizer);
        index.build(documents);
        return new TFIDFRanker(index, tokenizer, documents.size());
    }

    @Test
    void rank_termInOneDocument_returnsThatDocument() {
        Document doc1 = new Document("doc1", "python scripting guide");
        Document doc2 = new Document("doc2", "java programming guide");
        TFIDFRanker ranker = buildRanker(List.of(doc1, doc2));

        List<SearchResult> results = ranker.rank("python");

        assertEquals(1, results.size());
        assertEquals("doc1", results.get(0).getDocumentName());
    }

    @Test
    void rank_higherTermFrequency_ranksDocumentHigher() {
        Document doc1 = new Document("doc1", "java java java basics");
        Document doc2 = new Document("doc2", "java tutorial");
        Document doc3 = new Document("doc3", "python only here");
        TFIDFRanker ranker = buildRanker(List.of(doc1, doc2, doc3));

        List<SearchResult> results = ranker.rank("java");

        assertEquals("doc1", results.get(0).getDocumentName());
        assertTrue(results.get(0).getScore() > results.get(1).getScore());
    }

    @Test
    void rank_multiTermQuery_sumsScoresAcrossTerms() {
        Document doc1 = new Document("doc1", "java tutorial guide");
        Document doc2 = new Document("doc2", "java basics");
        TFIDFRanker ranker = buildRanker(List.of(doc1, doc2));

        List<SearchResult> results = ranker.rank("java tutorial");

        assertEquals("doc1", results.get(0).getDocumentName());
    }

    @Test
    void rank_noMatchingTerm_returnsEmptyList() {
        Document doc1 = new Document("doc1", "java programming");
        TFIDFRanker ranker = buildRanker(List.of(doc1));

        List<SearchResult> results = ranker.rank("rust");

        assertTrue(results.isEmpty());
    }

    @Test
    void rank_termInEveryDocument_scoresZero() {
        Document doc1 = new Document("doc1", "java guide");
        Document doc2 = new Document("doc2", "java manual");
        TFIDFRanker ranker = buildRanker(List.of(doc1, doc2));

        List<SearchResult> results = ranker.rank("java");

        assertEquals(0.0, results.get(0).getScore());
    }
}
