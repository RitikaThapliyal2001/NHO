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
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;

public class ShowActiveUserByGender {
    private static final String PROPERTY_ID = "207535275";

    public static JsonObject fetchActiveUsersByGender(String startDate, String endDate) throws IOException {
        // Load service account credentials
        GoogleCredentials credentials = GoogleCredentialManagerUtil.getCredential();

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
        HttpResponse response = null;
        try {
            response = client.execute(request);

            // Check for successful response
            int statusCode = response.getStatusLine().getStatusCode();
            System.out.println("statusCode*************" + statusCode);
            if (statusCode != 200) {
                String errorMsg = "Error response from GA4 API: " + statusCode;
                System.out.println("errorMsg******" + errorMsg);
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
                    System.out.println("jsonResponse******" + jsonResponse); // Log the full JSON response
                    return parseActiveUsersByGender(jsonResponse);
                }
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
            throw new IOException("HTTP protocol error: " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException("Error executing GA4 API request: " + e.getMessage());
        }

        return null;
    }

    private static String buildPayload(String startDate, String endDate) {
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
        
        // Define the dimensions to group by (userGender)
        JsonArray dimensionsArray = new JsonArray();
        JsonObject dimensionsObject = new JsonObject();
        dimensionsObject.addProperty("name", "userGender");
        dimensionsArray.add(dimensionsObject);
        payload.add("dimensions", dimensionsArray);

        System.out.println("Request Payload: " + payload.toString()); // Log the payload

        return payload.toString();
    }

    private static JsonObject parseActiveUsersByGender(JsonObject jsonResponse) {
        JsonObject result = new JsonObject();
        JsonArray rows = jsonResponse.getAsJsonArray("rows");

        if (rows != null) {
            for (int i = 0; i < rows.size(); i++) {
                JsonObject row = rows.get(i).getAsJsonObject();
                JsonArray dimensions = row.getAsJsonArray("dimensionValues");
                JsonArray metrics = row.getAsJsonArray("metricValues");

                if (dimensions != null && dimensions.size() > 0 && metrics != null && metrics.size() > 0) {
                    String gender = dimensions.get(0).getAsJsonObject().get("value").getAsString();
                    int activeUsers = metrics.get(0).getAsJsonObject().get("value").getAsInt();

                    result.addProperty(gender, activeUsers);
                }
            }
        } else {
            System.out.println("No rows found in response."); // Log if no rows are found
        }
        return result;
    }
}
