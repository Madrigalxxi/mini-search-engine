package org.example.api.service;

import org.example.model.SearchResult;
import org.example.search.SearchEngine;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Bridges the REST API to the core SearchEngine.
 * Builds the engine once at startup, then serves queries.
 */
@Service
public class SearchService {

    private static final String DATA_DIRECTORY = "data";

    private final SearchEngine engine;

    public SearchService() {
        this.engine = new SearchEngine(DATA_DIRECTORY);
    }

    /**
     * Searches the corpus for the given query.
     *
     * @param query the raw search string
     * @return ranked results, most relevant first
     */
    public List<SearchResult> search(String query) {
        return engine.search(query);
    }
}