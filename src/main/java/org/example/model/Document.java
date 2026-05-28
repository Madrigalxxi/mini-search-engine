package org.example.model;

/**
 * Represents a single text document in the search corpus.
 * Immutable: once created, its name and content cannot change.
 */
public class Document {

    private final String name;
    private final String content;

    /**
     * Creates a document.
     *
     * @param name    the document's identifier (e.g. file name)
     * @param content the full raw text of the document
     */
    public Document(String name, String content) {
        this.name = name;
        this.content = content;
    }

    /**
     * @return the document's name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the document's full raw text
     */
    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "Document{name='" + name + "'}";
    }
}
