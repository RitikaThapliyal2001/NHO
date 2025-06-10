package com.nho.fetch.active.user.count.web.portlet;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.Validator;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.nho.fetch.active.user.count.web.constants.ComNhoFetchActiveUserCountWebPortletKeys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.json.JSONException;
import org.osgi.service.component.annotations.Component;
@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoFetchActiveUserCountWebPortletKeys.COMNHOFETCHACTIVEUSERCOUNTWEB,
"mvc.command.name=fetch/active/user/count" }, service = MVCResourceCommand.class)
public class FetchActiveUserCountResourceCommand implements MVCResourceCommand {
	private static  String tokenValue = "";
    private static final Log _log = LogFactoryUtil.getLog(FetchActiveUserCountResourceCommand.class);

    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
            throws PortletException {
    	JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();

    	_log.info("---inside the fetch user count-----------");
        try {
            // Hardcoded dates
//            String apiUrl = "http://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountryLast30Minutes";
            String apiUrl = "https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountry?startDate="+"2024-05-07" +"&endDate="+"2025-05-07";
            _log.info("---inside the fetch user count-----------"+apiUrl);
            String apiResponse = callExternalApi(apiUrl);

            resourceResponse.setContentType("application/json");
            jsonOBJ.put("apiResponse", apiResponse);
            jsonFeed.put("APP_DATA", jsonOBJ);
			resourceResponse.setContentType("application/json");
			try {
				resourceResponse.getWriter().write(jsonFeed.toString());
			} catch (IOException e) {
			}

        } catch (IOException e) {
            _log.error("Error in fetching active users", e);
        }

        return true;
    }

    private String callExternalApi(String apiUrl) throws IOException {
    	System.out.println("---inside the authentication ------------");
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization","Bearer "+getAccessToken());
        conn.setRequestProperty("Content-Type", "application/json");

        int responseCode = conn.getResponseCode();
        _log.info("API Response Code: " + responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            return response.toString();
        } else {
            _log.error("Failed to get response from API. Response code: " + responseCode);
            return "{\"error\":\"Failed to fetch data\"}";
        }
    }
    public static String getAccessToken() {
        String url = "https://nho.giksindia.com/o/oauth2/token";
        Unirest.setTimeouts(0, 0);
        JSONObject jsonObj = null;
        String clientId = "id-5e75518f-50b0-d798-cd87-47697def7a";
        String clientSecret ="secret-cbec6aa7-d95c-a9f7-748d-3a0e6289e8b";
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(url).header("Content-Type", "application/x-www-form-urlencoded")
                    .field("client_id", clientId).field("client_secret", clientSecret)
                    .field("grant_type", "client_credentials").asString();
            try {
                jsonObj = JSONFactoryUtil.createJSONObject(response.getBody());
            } catch (JSONException e) {
                e.printStackTrace();
            } catch (com.liferay.portal.kernel.json.JSONException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            _log.error("TOKEN RESPONSE----------------" + response.getCode());
            if (Validator.isNotNull(jsonObj)) {
                tokenValue = jsonObj.getString("access_token");
            }
        } catch (UnirestException e) {
            _log.error("Error----------------" + e.getStackTrace());
        }
		return tokenValue;
    }
    
}
