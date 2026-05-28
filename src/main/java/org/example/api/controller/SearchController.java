package org.example.api.controller;

import org.example.api.service.SearchService;
import org.example.model.SearchResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Exposes the search engine over HTTP.
 * Endpoint: GET /search?q=your+query
 */
@RestController
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    /**
     * Handles search requests.
     *
     * @param query the search string from the {@code q} query parameter
     * @return ranked results as JSON
     */
    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam("q") String query) {
        return searchService.search(query);
    }
}