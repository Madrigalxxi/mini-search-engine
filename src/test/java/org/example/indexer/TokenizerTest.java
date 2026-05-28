package org.example.indexer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TokenizerTest {

    private Tokenizer tokenizer;

    @BeforeEach
    void setUp() {
        tokenizer = new Tokenizer();
    }

    @Test
    void tokenize_mixedCaseText_returnsLowercased() {
        List<String> result = tokenizer.tokenize("Java JAVA java");
        assertEquals(List.of("java", "java", "java"), result);
    }

    @Test
    void tokenize_textWithPunctuation_removesPunctuation() {
        List<String> result = tokenizer.tokenize("hello, world! search-engine.");
        assertEquals(List.of("hello", "world", "search", "engine"), result);
    }

    @Test
    void tokenize_textWithStopWords_filtersStopWords() {
        List<String> result = tokenizer.tokenize("the cat is in the box");
        assertEquals(List.of("cat", "box"), result);
    }

    @Test
    void tokenize_nullInput_returnsEmptyList() {
        assertTrue(tokenizer.tokenize(null).isEmpty());
    }

    @Test
    void tokenize_blankInput_returnsEmptyList() {
        assertTrue(tokenizer.tokenize("   ").isEmpty());
    }
}