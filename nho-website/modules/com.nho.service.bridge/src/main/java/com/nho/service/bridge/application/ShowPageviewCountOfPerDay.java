package com.nho.service.bridge.application;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.liferay.adaptive.media.exception.AMRuntimeException.IOException;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;

public class ShowPageviewCountOfPerDay {

    private static final String PROPERTY_ID = "207535275";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static JsonObject fetchPageViewCountOfPerDay(String startDate, String endDate) throws IOException {
        // Load service account credentials
        GoogleCredentials credentials = null;
        try {
            credentials = GoogleCredentialManagerUtil.getCredential();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        // Authenticate and authorize using GoogleCredentials
        credentials = credentials.createScoped("https://www.googleapis.com/auth/analytics.readonly");
        try {
            credentials.refresh();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        String accessToken = credentials.getAccessToken().getTokenValue();

        // Prepare date ranges in batches of 4
        List<List<LocalDate>> dateBatches = createDateBatches(startDate, endDate);

        // Initialize the combined result
        JsonObject combinedResult = new JsonObject();
        JsonArray combinedRows = new JsonArray();

        // Process each batch
        for (List<LocalDate> batch : dateBatches) {
            String payload = buildPayload(batch);
            JsonObject response = executeApiRequest(payload, accessToken);
            Map<LocalDate, Integer> dateCountMap = processResponse(response, batch);
            for (Map.Entry<LocalDate, Integer> entry : dateCountMap.entrySet()) {
                JsonObject row = new JsonObject();
                row.addProperty("date", entry.getKey().toString());
                row.addProperty("count", entry.getValue());
                combinedRows.add(row);
            }
        }

        // Add combined rows to the final result
        combinedResult.add("rows", combinedRows);
        return combinedResult;
    }

    public static List<List<LocalDate>> createDateBatches(String startDate, String endDate) {
        List<List<LocalDate>> batches = new ArrayList<>();
        List<LocalDate> currentBatch = new ArrayList<>();

        LocalDate startLocalDate = LocalDate.parse(startDate, DATE_FORMATTER);
        LocalDate endLocalDate = LocalDate.parse(endDate, DATE_FORMATTER);

        while (!startLocalDate.isAfter(endLocalDate)) {
            if (currentBatch.size() == 4) {
                batches.add(new ArrayList<>(currentBatch));
                currentBatch.clear();
            }
            currentBatch.add(startLocalDate);
            startLocalDate = startLocalDate.plusDays(1);
        }
        if (!currentBatch.isEmpty()) {
            batches.add(currentBatch);
        }
        return batches;
    }

    public static String buildPayload(List<LocalDate> dateBatch) {
        JsonObject payload = new JsonObject();

        // Define the date ranges
        JsonArray dateRangesArray = new JsonArray();
        for (LocalDate date : dateBatch) {
            JsonObject dateRangeObject = new JsonObject();
            dateRangeObject.addProperty("startDate", date.format(DATE_FORMATTER));
            dateRangeObject.addProperty("endDate", date.format(DATE_FORMATTER));
            dateRangesArray.add(dateRangeObject);
        }
        payload.add("dateRanges", dateRangesArray);

        // Define the metrics to retrieve (eventCount)
        JsonArray metricsArray = new JsonArray();
        JsonObject metricsObject = new JsonObject();
        metricsObject.addProperty("name", "eventCount");
        metricsArray.add(metricsObject);
        payload.add("metrics", metricsArray);

        // Add dimension and dimension filter for eventName
        JsonArray dimensionsArray = new JsonArray();
        JsonObject dimensionObject = new JsonObject();
        dimensionObject.addProperty("name", "eventName");
        dimensionsArray.add(dimensionObject);
        payload.add("dimensions", dimensionsArray);

        JsonObject dimensionFilterObject = new JsonObject();
        dimensionFilterObject.addProperty("fieldName", "eventName");
        JsonObject stringFilterObject = new JsonObject();
        stringFilterObject.addProperty("value", "page_view");
        dimensionFilterObject.add("stringFilter", stringFilterObject);

        JsonObject filterExpressionObject = new JsonObject();
        filterExpressionObject.add("filter", dimensionFilterObject);
        payload.add("dimensionFilter", filterExpressionObject);

        return payload.toString();
    }

    public static JsonObject executeApiRequest(String payload, String accessToken) throws IOException {
        // Build HTTP request
        String url = "https://analyticsdata.googleapis.com/v1beta/properties/" + PROPERTY_ID + ":runReport";
        HttpClient client = HttpClients.createDefault();
        HttpPost request = new HttpPost(url);

        StringEntity entity = new StringEntity(payload, StandardCharsets.UTF_8);
        request.setEntity(entity);
        request.setHeader("Content-Type", "application/json");
        request.setHeader("Authorization", "Bearer " + accessToken);

        // Execute the request
        HttpResponse response = null;
        try {
            response = client.execute(request);
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        // Check for successful response
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("Response Status Code of pageView Count of perDay: " + statusCode);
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
                } catch (UnsupportedOperationException | java.io.IOException e) {
                    e.printStackTrace();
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
                return jsonResponse;
            } catch (UnsupportedOperationException | java.io.IOException e) {
                e.printStackTrace();
            }
        }

        return null;
    }

    public static Map<LocalDate, Integer> processResponse(JsonObject response, List<LocalDate> dateBatch) {
        Map<LocalDate, Integer> dateCountMap = new HashMap<>();

        if (response != null && response.has("rows")) {
            JsonArray rows = response.getAsJsonArray("rows");
            for (int i = 0; i < rows.size(); i++) {
                JsonObject row = rows.get(i).getAsJsonObject();
                LocalDate date = dateBatch.get(i);
                int count = row.getAsJsonArray("metricValues").get(0).getAsJsonObject().get("value").getAsInt();
                dateCountMap.put(date, count);
            }
        }

        return dateCountMap;
    }
}
