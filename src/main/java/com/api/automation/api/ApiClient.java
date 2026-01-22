package com.api.automation.api;

import com.api.automation.config.ConfigLoader;
import com.api.automation.utils.LoggerUtil;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * API client class for making REST API requests
 */
public class ApiClient {

    public ApiClient() {
        RestAssured.baseURI = ConfigLoader.getBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    /**
     * GET request
     */
    public Response get(String endpoint) {
        return get(endpoint, null);
    }

    /**
     * GET request with query parameters
     */
    public Response get(String endpoint, java.util.Map<String, Object> queryParams) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .when();

        if (queryParams != null && !queryParams.isEmpty()) {
            request.queryParams(queryParams);
        }

        logRequest("GET", endpoint, queryParams);
        Response response = request.get(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * POST request with body
     */
    public Response post(String endpoint, String body) {
        return post(endpoint, body, null);
    }

    /**
     * POST request with body and headers
     */
    public Response post(String endpoint, String body, java.util.Map<String, String> headers) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(body);

        if (headers != null && !headers.isEmpty()) {
            request.headers(headers);
        }

        logRequest("POST", endpoint, body);
        Response response = request.post(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * POST request with JSON object
     */
    public Response postJson(String endpoint, Object jsonBody) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(jsonBody);

        logRequest("POST", endpoint, jsonBody);
        Response response = request.post(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * PUT request
     */
    public Response put(String endpoint, String body) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(body);

        logRequest("PUT", endpoint, body);
        Response response = request.put(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * DELETE request
     */
    public Response delete(String endpoint) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON);

        logRequest("DELETE", endpoint, null);
        Response response = request.delete(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * GET request with custom timeout
     */
    public Response getWithTimeout(String endpoint, int timeout) {
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON);

        logRequest("GET", endpoint, null);
        Response response = request.get(endpoint);
        logResponse(response);

        return response;
    }

    /**
     * Set base URI for requests
     */
    public static void setBaseURI(String baseURI) {
        RestAssured.baseURI = baseURI;
    }

    /**
     * Log API request
     */
    private void logRequest(String method, String endpoint, Object body) {
        if (ConfigLoader.getLogRequest()) {
            LoggerUtil.info("Request Method: " + method);
            LoggerUtil.info("Request Endpoint: " + endpoint);
            if (body != null) {
                LoggerUtil.info("Request Body: " + body);
            }
        }
    }

    /**
     * Log API response
     */
    private void logResponse(Response response) {
        if (ConfigLoader.getLogResponse()) {
            LoggerUtil.info("Response Status: " + response.getStatusCode());
            LoggerUtil.info("Response Body: " + response.getBody().asString());
        }
    }
}
