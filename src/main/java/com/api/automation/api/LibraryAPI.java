package com.api.automation.api;

import io.restassured.response.Response;

/**
 * Library API endpoints - Sample API using Open Library API
 */
public class LibraryAPI {

    private ApiClient apiClient;

    public LibraryAPI() {
        this.apiClient = new ApiClient();
    }

    /**
     * Search for books by title
     * Endpoint: /search.json
     */
    public Response searchBooks(String title) {
        java.util.Map<String, Object> queryParams = new java.util.HashMap<>();
        queryParams.put("title", title);
        return apiClient.get("/search.json", queryParams);
    }

    /**
     * Search for books with limit
     */
    public Response searchBooksWithLimit(String title, int limit) {
        java.util.Map<String, Object> queryParams = new java.util.HashMap<>();
        queryParams.put("title", title);
        queryParams.put("limit", limit);
        return apiClient.get("/search.json", queryParams);
    }

    /**
     * Get book details by ISBN
     * Endpoint: /isbn/{isbn}.json
     */
    public Response getBookByISBN(String isbn) {
        return apiClient.get("/isbn/" + isbn + ".json");
    }

    /**
     * Get author details by OLID
     * Endpoint: /authors/{olid}.json
     */
    public Response getAuthorByOLID(String olid) {
        return apiClient.get("/authors/" + olid + ".json");
    }

    /**
     * Get work details by OLID
     * Endpoint: /works/{olid}.json
     */
    public Response getWorkByOLID(String olid) {
        return apiClient.get("/works/" + olid + ".json");
    }

    /**
     * Search for authors
     * Endpoint: /search/authors.json
     */
    public Response searchAuthors(String authorName) {
        java.util.Map<String, Object> queryParams = new java.util.HashMap<>();
        queryParams.put("q", authorName);
        return apiClient.get("/search/authors.json", queryParams);
    }

    /**
     * Get available editions of a work
     */
    public Response getWorkEditions(String olid) {
        return apiClient.get("/works/" + olid + "/editions.json");
    }

    /**
     * Search books by author
     */
    public Response searchBooksByAuthor(String author) {
        java.util.Map<String, Object> queryParams = new java.util.HashMap<>();
        queryParams.put("author", author);
        return apiClient.get("/search.json", queryParams);
    }
}
