package org.example.indexer;

import org.example.model.Document;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class InvertedIndexTest {

    private Tokenizer tokenizer;
    private InvertedIndex index;

    @BeforeEach
    void setUp() {
        tokenizer = mock(Tokenizer.class);
        index = new InvertedIndex(tokenizer);
    }

    @Test
    void lookup_tokenInOneDocument_returnsThatDocument() {
        Document doc = new Document("doc1", "java rocks");
        when(tokenizer.tokenize("java rocks")).thenReturn(List.of("java", "rocks"));

        index.build(List.of(doc));

        assertEquals(List.of(doc), index.lookup("java"));
    }

    @Test
    void lookup_tokenInMultipleDocuments_returnsAllDocuments() {
        Document doc1 = new Document("doc1", "java tutorial");
        Document doc2 = new Document("doc2", "java basics");
        when(tokenizer.tokenize("java tutorial")).thenReturn(List.of("java", "tutorial"));
        when(tokenizer.tokenize("java basics")).thenReturn(List.of("java", "basics"));

        index.build(List.of(doc1, doc2));

        assertEquals(List.of(doc1, doc2), index.lookup("java"));
    }

    @Test
    void lookup_missingToken_returnsEmptyList() {
        Document doc = new Document("doc1", "java rocks");
        when(tokenizer.tokenize("java rocks")).thenReturn(List.of("java", "rocks"));

        index.build(List.of(doc));

        assertTrue(index.lookup("python").isEmpty());
    }

    @Test
    void build_repeatedTokenInSameDocument_listsDocumentOnce() {
        Document doc = new Document("doc1", "java java java");
        when(tokenizer.tokenize("java java java")).thenReturn(List.of("java", "java", "java"));

        index.build(List.of(doc));

        assertEquals(List.of(doc), index.lookup("java"));
    }
}
