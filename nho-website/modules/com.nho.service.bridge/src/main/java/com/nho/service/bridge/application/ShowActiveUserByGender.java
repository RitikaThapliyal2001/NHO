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

public class ShowActiveUserByGender {

    private static final String PROPERTY_ID = "207535275"; // Your GA4 Property ID
    private static final String GA4_API_URL = "https://analyticsdata.googleapis.com/v1beta/properties/";

    public static JsonObject fetchActiveUsersByGender(String startDate, String endDate) throws IOException {
        System.out.println("Fetching Active Users By Gender for date range: " + startDate + " to " + endDate);

        GoogleCredentials credentials = GoogleCredentialManagerUtil.getCredential()
                .createScoped("https://www.googleapis.com/auth/analytics.readonly");
        credentials.refresh();

        String url = GA4_API_URL + PROPERTY_ID + ":runReport";
        HttpPost request = new HttpPost(url);
        request.setHeader("Content-Type", "application/json");
        request.setHeader("Authorization", "Bearer " + credentials.getAccessToken().getTokenValue());

        String payload = buildPayload(startDate, endDate);
        request.setEntity(new StringEntity(payload, StandardCharsets.UTF_8));
        System.out.println("Request Payload: " + payload);

        HttpClient client = HttpClients.createDefault();
        HttpResponse response = client.execute(request);

        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("Response Status Code of active user by Gender: " + statusCode);

        if (statusCode != 200) {
            String errorDetails = readEntityContent(response.getEntity());
            throw new IOException("GA4 API error " + statusCode + ": " + errorDetails);
        }

        String jsonResponseString = readEntityContent(response.getEntity());
        System.out.println("GA4 API Response: " + jsonResponseString);

        JsonObject jsonResponse = JsonParser.parseString(jsonResponseString).getAsJsonObject();
        return parseActiveUsersByGender(jsonResponse);
    }

    private static String buildPayload(String startDate, String endDate) {
        JsonObject payload = new JsonObject();

        JsonArray dateRanges = new JsonArray();
        JsonObject dateRange = new JsonObject();
        dateRange.addProperty("startDate", startDate);
        dateRange.addProperty("endDate", endDate);
        dateRanges.add(dateRange);
        payload.add("dateRanges", dateRanges);

        JsonArray metrics = new JsonArray();
        JsonObject activeUsersMetric = new JsonObject();
        activeUsersMetric.addProperty("name", "activeUsers");
        metrics.add(activeUsersMetric);
        payload.add("metrics", metrics);

        JsonArray dimensions = new JsonArray();
        JsonObject genderDimension = new JsonObject();
        genderDimension.addProperty("name", "userGender");
        dimensions.add(genderDimension);
        payload.add("dimensions", dimensions);

        return payload.toString();
    }

    private static JsonObject parseActiveUsersByGender(JsonObject jsonResponse) {
        JsonObject result = new JsonObject();

        JsonArray rows = jsonResponse.getAsJsonArray("rows");

        // Agar rows null hain ya empty hain, toh sab counts zero set karo
        if (rows == null || rows.size() == 0) {
            System.out.println("No rows found in GA4 response, returning zero counts.");
            result.addProperty("male", 0);
            result.addProperty("female", 0);
            result.addProperty("unknown", 0);
            return result;
        }

        // Agar rows present hain, toh unko parse karo
        for (int i = 0; i < rows.size(); i++) {
            JsonObject row = rows.get(i).getAsJsonObject();

            String gender = row.getAsJsonArray("dimensionValues")
                                .get(0).getAsJsonObject().get("value").getAsString();

            String activeUsersStr = row.getAsJsonArray("metricValues")
                                      .get(0).getAsJsonObject().get("value").getAsString();
            int activeUsers;
            try {
                activeUsers = Integer.parseInt(activeUsersStr);
            } catch (NumberFormatException e) {
                activeUsers = 0;
            }

            result.addProperty(gender.toLowerCase(), activeUsers); // Gender ko lower case mein store kar rahe hain for consistency
        }

        // Agar kisi gender ka data nahi aaya toh uske liye bhi zero add kar do (optional but safer)
        if (!result.has("male")) {
            result.addProperty("male", 0);
        }
        if (!result.has("female")) {
            result.addProperty("female", 0);
        }
        if (!result.has("unknown")) {
            result.addProperty("unknown", 0);
        }

        return result;
    }


    private static String readEntityContent(HttpEntity entity) throws IOException {
        if (entity == null) return "";

        try (InputStreamReader reader = new InputStreamReader(entity.getContent(), StandardCharsets.UTF_8)) {
            StringBuilder content = new StringBuilder();
            int ch;
            while ((ch = reader.read()) != -1) {
                content.append((char) ch);
            }
            return content.toString();
        }
    }
}
