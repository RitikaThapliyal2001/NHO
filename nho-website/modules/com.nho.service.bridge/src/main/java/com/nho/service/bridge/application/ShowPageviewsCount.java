package com.nho.service.bridge.application;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.liferay.adaptive.media.exception.AMRuntimeException.IOException;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;

public class ShowPageviewsCount {
	 private static final String PROPERTY_ID = "207535275";
	    public static int fetchPageViewCount(String startDate, String endDate) throws IOException {
	        // Load service account credentials
	        GoogleCredentials credentials = null;
			try {
				credentials = GoogleCredentialManagerUtil.getCredential();
			} catch (java.io.IOException e) {
			}

	        // Build HTTP request
	        String url = "https://analyticsdata.googleapis.com/v1beta/properties/" + PROPERTY_ID + ":runReport";
	        HttpClient client = HttpClients.createDefault();
	        HttpPost request = new HttpPost(url);

	        // Build request payload
	        String payload = buildPayload(startDate,endDate);
	        StringEntity entity = new StringEntity(payload, StandardCharsets.UTF_8);
	        request.setEntity(entity);
	        request.setHeader("Content-Type", "application/json");

	        // Authenticate and authorize using GoogleCredentials
	        credentials = credentials.createScoped("https://www.googleapis.com/auth/analytics.readonly");
	        try {
				credentials.refresh();
			} catch (java.io.IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        String accessToken = credentials.getAccessToken().getTokenValue();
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
	        System.out.println("Response Status Code of pageView Count: " + statusCode);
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
	                return getTotalPageViews(jsonResponse);
	            } catch (UnsupportedOperationException | java.io.IOException e) {
					e.printStackTrace();
				}
	        }

	        return 0;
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

	    private static int getTotalPageViews(JsonObject result) {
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
	}
