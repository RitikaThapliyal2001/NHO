package com.nho.service.bridge.application;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;

public class ShowActiveUserByCountryLast30Minutes {
    private static final String PROPERTY_ID = "207535275";

    public static JsonObject fetchActiveUsersByCountryLast30Minutes(String startDate, String endDate) throws IOException {
        // Load service account credentials
        GoogleCredentials credentials = GoogleCredentialManagerUtil.getCredential();

        // Build HTTP request
        HttpPost request = new HttpPost("https://analyticsdata.googleapis.com/v1beta/properties/" + PROPERTY_ID + ":runRealtimeReport");
        HttpClient client = HttpClients.createDefault();

        // Build request payload
        String payload = buildPayload(startDate,endDate);
        StringEntity entity = new StringEntity(payload, StandardCharsets.UTF_8);
        request.setEntity(entity);
        request.setHeader("Content-Type", "application/json");

        // Authenticate and authorize using GoogleCredentials
        credentials = credentials.createScoped("https://www.googleapis.com/auth/analytics.readonly");
        credentials.refresh();
        String accessToken = credentials.getAccessToken().getTokenValue();
        request.setHeader("Authorization", "Bearer " + accessToken);

        // Execute the request
        HttpResponse response = client.execute(request);
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("statusCode in active user by country last 30 minutes*************" + statusCode);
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
                return JsonParser.parseString(responseString.toString()).getAsJsonObject();
            }
        }

        return null;
    }

    private static String buildPayload(String startDate, String endDate) {
        JsonObject payload = new JsonObject();

        // Define the metrics to retrieve (activeUsers)
        JsonArray metricsArray = new JsonArray();
        JsonObject metricsObject = new JsonObject();
        metricsObject.addProperty("name", "activeUsers");
        metricsArray.add(metricsObject);
        payload.add("metrics", metricsArray);

        // Define the dimensions to group by (country)
        JsonArray dimensionsArray = new JsonArray();
        JsonObject dimensionsObject = new JsonObject();
        dimensionsObject.addProperty("name", "country");
        dimensionsArray.add(dimensionsObject);
        payload.add("dimensions", dimensionsArray);

        System.out.println("payload******" + payload);

        return payload.toString();
    }
}
