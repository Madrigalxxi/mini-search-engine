package org.example;

import org.example.model.SearchResult;
import org.example.search.SearchEngine;

import java.util.List;
import java.util.Scanner;

/**
 * Command-line entry point for the mini search engine.
 */
public class Main {

    private static final String DATA_DIRECTORY = "data";

    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine(DATA_DIRECTORY);
        System.out.println("Mini Search Engine ready. Type a query (or 'exit'):");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                String query = scanner.nextLine().trim();
                if (query.equalsIgnoreCase("exit")) {
                    break;
                }
                List<SearchResult> results = engine.search(query);
                if (results.isEmpty()) {
                    System.out.println("No results found.");
                } else {
                    results.forEach(System.out::println);
                }
            }
        }
        System.out.println("Goodbye.");
    }
}