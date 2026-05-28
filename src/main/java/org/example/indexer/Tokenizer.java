package org.example.indexer;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
/**
 * Converts raw text into a clean list of searchable tokens.
 * Responsibilities: lowercase, strip punctuation, split on whitespace,
 * and remove common stop words.
 */

public class Tokenizer {

    private static final Set<String> STOP_WORDS = Set.of(
            "the", "a", "an", "is", "in", "of", "and",
            "to", "it", "on", "for", "with", "as", "at", "by"
    );

    private static final String NON_ALPHANUMERIC = "[^a-z0-9\\s]";
    private static final String WHITESPACE = "\\s+";

    /**
     * Tokenizes raw text into clean, lowercased tokens with stop words removed.
     *
     * @param rawText the input text (may be null or empty)
     * @return an ordered list of clean tokens; empty if input has none
     */
    public List<String> tokenize(String rawText) {
        if(rawText == null || rawText.isBlank()) {
            return List.of();
        }

        String normalized = rawText.toLowerCase().replaceAll(NON_ALPHANUMERIC, " ");
        return Arrays.stream(normalized.split(WHITESPACE))
                .filter(token -> !token.isBlank())
                .filter(token -> !STOP_WORDS.contains(token))
                .collect(Collectors.toList());
    }

}
