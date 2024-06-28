package com.nho.service.bridge.application;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;

public class ShowActiveUserCount {
	 private static final String SERVICE_ACCOUNT_JSON_PATH = "D:\\GoogleAnalyticsJsonFile\\genuine-axe-385204-9b38615f4838.json";
	    private static final String PROPERTY_ID = "207535275";

	    public static int fetchActiveUsers() throws IOException {
	        // Load service account credentials
	        GoogleCredentials credentials = null;
	        try (InputStream is = new FileInputStream(SERVICE_ACCOUNT_JSON_PATH)) {
	            credentials = ServiceAccountCredentials.fromStream(is);
	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new IOException("Error loading service account credentials");
	        }

	        // Build HTTP request
	        HttpPost request = null;
	        String url = "https://analyticsdata.googleapis.com/v1beta/properties/" + PROPERTY_ID + ":runReport";
	        HttpClient client = HttpClients.createDefault();
	        try {
	            request = new HttpPost(url);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // Build request payload
	        String payload = buildPayload();
	        StringEntity entity = new StringEntity(payload, StandardCharsets.UTF_8);
	        request.setEntity(entity);
	        request.setHeader("Content-Type", "application/json");

	        // Authenticate and authorize using GoogleCredentials
	        credentials = credentials.createScoped("https://www.googleapis.com/auth/analytics.readonly");
	        credentials.refresh();
	        String accessToken = credentials.getAccessToken().getTokenValue();
	        request.setHeader("Authorization", "Bearer " + accessToken);

	        // Execute the request
	        HttpResponse response = null;
	        try {
	            response = client.execute(request);

	            // Check for successful response
	            int statusCode = response.getStatusLine().getStatusCode();
	            if (statusCode != 200) {
	                String errorMsg = "Error response from GA4 API: " + statusCode;
	                HttpEntity errorEntity = response.getEntity();
	                if (errorEntity != null) {
	                    try (InputStreamReader errorReader = new InputStreamReader(errorEntity.getContent(), StandardCharsets.UTF_8)) {
	                        StringBuilder errorResponse = new StringBuilder();
	                        int c;
	                        while ((c = errorReader.read()) != -1) {
	                            errorResponse.append((char) c);
	                        }
	                        errorMsg += ", Response: " + errorResponse.toString();
	                    }
	                }
	                throw new IOException(errorMsg);
	            }

	            // Process the response entity
	            HttpEntity responseEntity = response.getEntity();
	            if (responseEntity != null) {
	                try (InputStreamReader reader = new InputStreamReader(responseEntity.getContent(), StandardCharsets.UTF_8)) {
	                    StringBuilder responseString = new StringBuilder();
	                    int c;
	                    while ((c = reader.read()) != -1) {
	                        responseString.append((char) c);
	                    }
	                    JsonObject jsonResponse = JsonParser.parseString(responseString.toString()).getAsJsonObject();
	                    return getTotalActiveUsers(jsonResponse);
	                }
	            }
	        } catch (ClientProtocolException e) {
	            e.printStackTrace();
	            throw new IOException("HTTP protocol error: " + e.getMessage());
	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new IOException("Error executing GA4 API request: " + e.getMessage());
	        }

	        return 0;
	    }

	    private static String buildPayload() {
	        JsonObject payload = new JsonObject();

	        // Define the date range for the report
	        JsonArray dateRangesArray = new JsonArray();
	        JsonObject dateRangeObject = new JsonObject();
	        dateRangeObject.addProperty("startDate", "7daysAgo");
	        dateRangeObject.addProperty("endDate", "today");
	        dateRangesArray.add(dateRangeObject);
	        payload.add("dateRanges", dateRangesArray);

	        // Define the metrics to retrieve (activeUsers)
	        JsonArray metricsArray = new JsonArray();
	        JsonObject metricsObject = new JsonObject();
	        metricsObject.addProperty("name", "activeUsers");
	        metricsArray.add(metricsObject);
	        payload.add("metrics", metricsArray);

	        return payload.toString();
	    }

	    private static int getTotalActiveUsers(JsonObject result) {
	        if (result != null && result.has("rows")) {
	            JsonArray rows = result.getAsJsonArray("rows");
	            if (rows.size() > 0) {
	                JsonObject row = rows.get(0).getAsJsonObject();
	                JsonArray metrics = row.getAsJsonArray("metricValues");
	                if (metrics.size() > 0) {
	                    return metrics.get(0).getAsJsonObject().get("value").getAsInt();
	                }
	            }
	        }
	        return 0;
	    }

	    public static void main(String[] args) {
	        try {
	            int activeUsers = fetchActiveUsers();
	            System.out.println("Total Active Users: " + activeUsers);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}