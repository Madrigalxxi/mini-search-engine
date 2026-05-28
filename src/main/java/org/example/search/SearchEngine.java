package org.example.search;

import org.example.crawler.DocumentLoader;
import org.example.indexer.InvertedIndex;
import org.example.indexer.Tokenizer;
import org.example.model.Document;
import org.example.model.SearchResult;
import org.example.ranker.TFIDFRanker;

import java.util.List;

/**
 * Orchestrates the full search pipeline: loads documents, builds the
 * inverted index, and ranks results for a query.
 */
public class SearchEngine {

    private final TFIDFRanker ranker;

    /**
     * Builds a ready-to-query engine over the documents in a directory.
     *
     * @param dataDirectory path to the folder of .txt documents
     */
    public SearchEngine(String dataDirectory) {
        Tokenizer tokenizer = new Tokenizer();
        DocumentLoader loader = new DocumentLoader();

        List<Document> documents = loader.loadFromDirectory(dataDirectory);

        InvertedIndex index = new InvertedIndex(tokenizer);
        index.build(documents);

        this.ranker = new TFIDFRanker(index, tokenizer, documents.size());
    }

    /**
     * Searches the corpus for the given query.
     *
     * @param query the raw search string
     * @return ranked results, most relevant first
     */
    public List<SearchResult> search(String query) {
        return ranker.rank(query);
    }
}