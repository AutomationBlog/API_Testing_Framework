package com.api.automation.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Utility class for handling JSON file operations
 */
public class JsonUtil {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Read JSON file and return as JSONObject
     */
    public static JSONObject readJsonFile(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONObject(content);
        } catch (IOException | JSONException e) {
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }

    /**
     * Read JSON file and return as String
     */
    public static String readJsonFileAsString(String filePath) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }

    /**
     * Write JSON content to file
     */
    public static void writeJsonFile(String filePath, JSONObject jsonObject) {
        try (FileWriter file = new FileWriter(filePath)) {
            file.write(gson.toJson(jsonObject));
        } catch (IOException e) {
            throw new RuntimeException("Failed to write JSON file: " + filePath, e);
        }
    }

    /**
     * Format/Pretty print JSON string
     */
    public static String prettyPrintJson(String jsonString) {
        try {
            JsonElement je = JsonParser.parseString(jsonString);
            return gson.toJson(je);
        } catch (Exception e) {
            throw new RuntimeException("Failed to format JSON", e);
        }
    }

    /**
     * Parse JSON string to JSONObject
     */
    public static JSONObject parseJsonString(String jsonString) {
        try {
            return new JSONObject(jsonString);
        } catch (JSONException e) {
            throw new RuntimeException("Failed to parse JSON string", e);
        }
    }

    /**
     * Get value from JSON by key path (supports nested paths like "user.name")
     */
    public static Object getJsonValue(JSONObject jsonObject, String path) {
        try {
            String[] keys = path.split("\\.");
            Object current = jsonObject;

            for (String key : keys) {
                if (current instanceof JSONObject) {
                    current = ((JSONObject) current).get(key);
                } else {
                    return null;
                }
            }
            return current;
        } catch (JSONException e) {
            return null;
        }
    }

    /**
     * Validate if JSON string is valid
     */
    public static boolean isValidJson(String jsonString) {
        try {
            new JSONObject(jsonString);
            return true;
        } catch (JSONException e) {
            return false;
        }
    }

    /**
     * Merge two JSON objects
     */
    public static JSONObject mergeJsonObjects(JSONObject json1, JSONObject json2) {
        try {
            JSONObject result = new JSONObject(json1.toString());
            for (String key : json2.keySet()) {
                result.put(key, json2.get(key));
            }
            return result;
        } catch (JSONException e) {
            throw new RuntimeException("Failed to merge JSON objects", e);
        }
    }

    /**
     * Compare two JSON objects
     */
    public static boolean compareJsonObjects(JSONObject json1, JSONObject json2) {
        return json1.similar(json2);
    }
}
