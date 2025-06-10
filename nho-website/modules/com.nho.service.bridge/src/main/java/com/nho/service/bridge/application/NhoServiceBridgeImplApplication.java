package com.nho.service.bridge.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.gson.JsonObject;
import com.liferay.adaptive.media.exception.AMRuntimeException.IOException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.model.OcChart;
import com.nho.service.model.OcEnc;
import com.nho.service.service.IndiaWinsNavareaLocalServiceUtil;
import com.nho.service.service.IndiaWinsNavtexLocalServiceUtil;
import com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil;
import com.nho.service.service.OcChartLocalServiceUtil;
import com.nho.service.service.OcEncLocalServiceUtil;

import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Application;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.jaxrs.whiteboard.JaxrsWhiteboardConstants;

/**
 * @author yogeshchandra
 */
@Component(property = { JaxrsWhiteboardConstants.JAX_RS_APPLICATION_BASE + "=/nho-headless",
		JaxrsWhiteboardConstants.JAX_RS_NAME + "=NHO.Headless.Services" }, service = Application.class)
public class NhoServiceBridgeImplApplication extends Application {

	public Set<Object> getSingletons() {
		return Collections.<Object>singleton(this);
	}

	@GET
	@Produces("text/plain")
	public String working() {
		return "It works!";
	}

	@GET
	@Path("/map/combined")
	@Produces("application/json")
	public String generateMapCombinedDate() {
		JSONArray combinedJsonArray = JSONFactoryUtil.createJSONArray();
		JSONObject errorJsonObject = JSONFactoryUtil.createJSONObject();
		try {
			String authToken = getAuthenticationToken();
			authToken = "Bearer " + authToken;
			JSONObject navTexJson = JSONFactoryUtil.createJSONObject();
			JSONObject navAreaJson = JSONFactoryUtil.createJSONObject();
			JSONObject navTPNoticesJson = JSONFactoryUtil.createJSONObject();
			JSONObject navOCChartJson = JSONFactoryUtil.createJSONObject();
			JSONObject navENCCartJson = JSONFactoryUtil.createJSONObject();
			navTexJson.put("NavTex", getNAVTexData());
			navAreaJson.put("NavArea", getNAVAreaData());
			navTPNoticesJson.put("NAVTP", getTPNoticesData());
			navOCChartJson.put("OCCharts", getOCChartData());
			navENCCartJson.put("ENCCharts", getENCChartData());
			combinedJsonArray.put(navTexJson);
			combinedJsonArray.put(navAreaJson);
			combinedJsonArray.put(navTPNoticesJson);
			combinedJsonArray.put(navOCChartJson);
			combinedJsonArray.put(navENCCartJson);

		} catch (JSONException e) {
			errorJsonObject.put("statusCode", 404);
			errorJsonObject.put("message", e.getMessage());
			combinedJsonArray.put(errorJsonObject);
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			throw new RuntimeException(e);
		}
		return combinedJsonArray.toString();
	}

	@GET
	@Path("/map/catalog")
	@Produces("application/json")
	public String generateMapForCharts() {
		JSONArray combinedJsonArray = JSONFactoryUtil.createJSONArray();
		JSONObject errorJsonObject = JSONFactoryUtil.createJSONObject();
		try {
			String authToken = getAuthenticationToken();
			authToken = "Bearer " + authToken;
			JSONObject navOCChartJson = JSONFactoryUtil.createJSONObject();
			JSONObject navENCCartJson = JSONFactoryUtil.createJSONObject();
			navOCChartJson.put("OCCharts", getOCChartData());
			navENCCartJson.put("ENCCharts", getENCChartData());
			combinedJsonArray.put(navOCChartJson);
			combinedJsonArray.put(navENCCartJson);

		} catch (JSONException e) {
			errorJsonObject.put("statusCode", 404);
			errorJsonObject.put("message", e.getMessage());
			combinedJsonArray.put(errorJsonObject);
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			throw new RuntimeException(e);
		}
		return combinedJsonArray.toString();
	}

	private JSONArray getNAVTexData() throws JsonProcessingException, JSONException {
		List<IndiaWinsNavtex> indiaWinsNavtexes = IndiaWinsNavtexLocalServiceUtil.getIndiaWinNavtex("Active");
		JSONArray navTexJsonArray = JSONFactoryUtil.createJSONArray();
		for (IndiaWinsNavtex indiaWinsNavtex : indiaWinsNavtexes) {

			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			jsonObject.put("feature", indiaWinsNavtex.getFeature());
			jsonObject.put("radius", indiaWinsNavtex.getRadius());
			jsonObject.put("types", indiaWinsNavtex.getTypeOfNavTex());
			jsonObject.put("date", indiaWinsNavtex.getDateOfCreation());
//			jsonObject.put("dtg",indiaWinsNavtex.getDtg());
			jsonObject.put("b_char", indiaWinsNavtex.getBChar());
			jsonObject.put("identifier", indiaWinsNavtex.getIdentifier());
//			jsonObject.put("general_area",indiaWinsNavtex.getGeneralArea());
			jsonObject.put("station", indiaWinsNavtex.getStation());
			jsonObject.put("coordinates", indiaWinsNavtex.getCoordinates());
			jsonObject.put("place", indiaWinsNavtex.getPlace());
			jsonObject.put("charts", indiaWinsNavtex.getCharts());
			jsonObject.put("message", indiaWinsNavtex.getMessage());
			jsonObject.put("status", indiaWinsNavtex.getStatusofNavtex());
			navTexJsonArray.put(jsonObject);
		}
		return navTexJsonArray;
	}

	private JSONArray getNAVAreaData() throws JsonProcessingException, JSONException {
		List<IndiaWinsNavarea> indiaWinsNavareas = IndiaWinsNavareaLocalServiceUtil.getIndiaWinNavarea("Active");
		JSONArray navAreaJsonArray = JSONFactoryUtil.createJSONArray();
		for (IndiaWinsNavarea indiaWinsNavarea : indiaWinsNavareas) {
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			jsonObject.put("feature", indiaWinsNavarea.getFeature());
			jsonObject.put("radius", indiaWinsNavarea.getRadius());
			jsonObject.put("types", indiaWinsNavarea.getNavAreaType());
			jsonObject.put("date", indiaWinsNavarea.getDateOfCreation());
			jsonObject.put("dtg", indiaWinsNavarea.getDtg());
			jsonObject.put("identifier", indiaWinsNavarea.getIdentifier());
			jsonObject.put("general_area", indiaWinsNavarea.getGeneralArea());
			jsonObject.put("coordinates", indiaWinsNavarea.getCoordinates());
			jsonObject.put("place", indiaWinsNavarea.getPlace());
			jsonObject.put("charts", indiaWinsNavarea.getCharts());
			jsonObject.put("message", indiaWinsNavarea.getMessage());
			jsonObject.put("status", indiaWinsNavarea.getStatusOfNavarea());
			navAreaJsonArray.put(jsonObject);
		}
		return navAreaJsonArray;
	}

	private JSONArray getTPNoticesData() throws JsonProcessingException, JSONException {
		List<IndiaWinsTAndPNotices> indiaWinsTAndPNotices = IndiaWinsTAndPNoticesLocalServiceUtil
				.getTandPNotices("Active");
		JSONArray tpJsonArray = JSONFactoryUtil.createJSONArray();
		for (IndiaWinsTAndPNotices indiaWinsTAndPNotice : indiaWinsTAndPNotices) {
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			jsonObject.put("feature", indiaWinsTAndPNotice.getFeature());
			jsonObject.put("radius", indiaWinsTAndPNotice.getRadius());
			jsonObject.put("source", indiaWinsTAndPNotice.getSource());
			jsonObject.put("date", indiaWinsTAndPNotice.getDateOfCreation());
			jsonObject.put("identifier", indiaWinsTAndPNotice.getIdentifier());
			jsonObject.put("coordinates", indiaWinsTAndPNotice.getCoordinates());
			jsonObject.put("place", indiaWinsTAndPNotice.getPlace());
			jsonObject.put("notice", indiaWinsTAndPNotice.getNotice());
			jsonObject.put("charts", indiaWinsTAndPNotice.getCharts());
			jsonObject.put("message", indiaWinsTAndPNotice.getMessage());
			jsonObject.put("status", indiaWinsTAndPNotice.getStatusOfTAndPNotice());
			tpJsonArray.put(jsonObject);
		}
		return tpJsonArray;
	}

	private JSONArray getOCChartData() throws JsonProcessingException, JSONException {
		List<OcChart> ocCharts = OcChartLocalServiceUtil.getOcCharts(-1, -1);
		JSONArray ocCharsJsonArray = JSONFactoryUtil.createJSONArray();
		for (OcChart ocChart : ocCharts) {
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			jsonObject.put("id", ocChart.getOcChartId());
			jsonObject.put("chartNo", ocChart.getChartNo());
			jsonObject.put("intValue", ocChart.getIntValue());
			jsonObject.put("folio", ocChart.getFolio());
			jsonObject.put("name", ocChart.getName());
			jsonObject.put("category", ocChart.getCategory());
			jsonObject.put("generalArea", ocChart.getGeneralArea());
			if (Validator.isNotNull(ocChart.getDpub())) {
				jsonObject.put("Dpub", new SimpleDateFormat("yyyy-MM-dd").format(ocChart.getDpub()));
			} else {
				jsonObject.put("Dpub", "");
			}
			jsonObject.put("reprint", ocChart.getReprint());
			jsonObject.put("edition", ocChart.getEdition());
			jsonObject.put("scale", ocChart.getScale());
			jsonObject.put("enc", ocChart.getEnc());
			jsonObject.put("latTo", ocChart.getLatTo());
			jsonObject.put("longTo", ocChart.getLongTo());
			jsonObject.put("latFrom", ocChart.getLatFrom());
			jsonObject.put("longFrom", ocChart.getLongFrom());
			jsonObject.put("status", ocChart.getStatus());
			ocCharsJsonArray.put(jsonObject);
		}
		return ocCharsJsonArray;
	}

	private JSONArray getENCChartData() throws JsonProcessingException, JSONException {
		List<OcEnc> ocENcCharts = OcEncLocalServiceUtil.getOcEncs(-1, -1);
		JSONArray ocEncChartsJsonArray = JSONFactoryUtil.createJSONArray();
		for (OcEnc ocEnc : ocENcCharts) {
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			jsonObject.put("id", ocEnc.getOcEncId());
			jsonObject.put("category", ocEnc.getCategory());
			jsonObject.put("EncNum", ocEnc.getEncNum());
			jsonObject.put("chartNum", ocEnc.getChartNum());
			jsonObject.put("name", ocEnc.getName());
			jsonObject.put("scale", ocEnc.getScale());
			if (Validator.isNotNull(ocEnc.getDpub())) {
				jsonObject.put("Dpub", new SimpleDateFormat("yyyy-MM-dd").format(ocEnc.getDpub()));
			} else {
				jsonObject.put("Dpub", "");
			}
			jsonObject.put("ENC", ocEnc.getEnc());
			jsonObject.put("LongFrom", ocEnc.getLongFrom());
			jsonObject.put("LatFrom", ocEnc.getLatFrom());
			jsonObject.put("LatTo", ocEnc.getLatTo());
			jsonObject.put("LongTo", ocEnc.getLongTo());
			jsonObject.put("status", ocEnc.getStatus());
			ocEncChartsJsonArray.put(jsonObject);
		}
		return ocEncChartsJsonArray;
	}
	/*
	 * private JSONArray getNAVTexData(String authToken) throws JSONException {
	 * 
	 * Unirest.setTimeouts(0, 0); HttpResponse<String> response; try { response =
	 * Unirest .get("http://nho.giksindia.com/o/c/indiawinsnavtexes/")
	 * .header("Authorization", authToken).header("Cookie",
	 * "JSESSIONID=9C0644D63C39173B7CDF464F38143E2F") .asString(); JSONArray
	 * JsonResItems = JSONFactoryUtil.createJSONArray(); JSONObject jsonResObject =
	 * JSONFactoryUtil.createJSONObject(response.getBody().toString());
	 * if(jsonResObject.has("items")){ JsonResItems =
	 * jsonResObject.getJSONArray("items"); } return JsonResItems; } catch
	 * (UnirestException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * return null; }
	 * 
	 * private JSONArray getNAVAreaData(String authToken) throws JSONException {
	 * Unirest.setTimeouts(0, 0); HttpResponse<String> response; try { response =
	 * Unirest .get("http://nho.giksindia.com/o/c/indiawinsnavareas/")
	 * .header("Authorization", authToken).header("Cookie",
	 * "JSESSIONID=9C0644D63C39173B7CDF464F38143E2F") .asString(); JSONArray
	 * JsonResItems = JSONFactoryUtil.createJSONArray(); JSONObject jsonResObject =
	 * JSONFactoryUtil.createJSONObject(response.getBody().toString());
	 * if(jsonResObject.has("items")){ JsonResItems =
	 * jsonResObject.getJSONArray("items"); } return JsonResItems; } catch
	 * (UnirestException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * return null; }
	 * 
	 * private JSONArray getTPNoticesData(String authToken) throws JSONException {
	 * 
	 * Unirest.setTimeouts(0, 0); HttpResponse<String> response; try { response =
	 * Unirest .get("http://nho.giksindia.com/o/c/indiawinstpnoticeses/")
	 * .header("Authorization", authToken).header("Cookie",
	 * "JSESSIONID=9C0644D63C39173B7CDF464F38143E2F") .asString(); JSONArray
	 * JsonResItems = JSONFactoryUtil.createJSONArray(); JSONObject jsonResObject =
	 * JSONFactoryUtil.createJSONObject(response.getBody().toString());
	 * if(jsonResObject.has("items")){ JsonResItems =
	 * jsonResObject.getJSONArray("items"); } return JsonResItems; } catch
	 * (UnirestException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * return null; }
	 * 
	 * private JSONArray getOCChartData(String authToken) throws JSONException {
	 * 
	 * Unirest.setTimeouts(0, 0); HttpResponse<String> response; try { response =
	 * Unirest .get("http://nho.giksindia.com/o/c/occharts/")
	 * .header("Authorization", authToken).header("Cookie",
	 * "JSESSIONID=9C0644D63C39173B7CDF464F38143E2F") .asString(); JSONArray
	 * JsonResItems = JSONFactoryUtil.createJSONArray(); JSONObject jsonResObject =
	 * JSONFactoryUtil.createJSONObject(response.getBody().toString());
	 * if(jsonResObject.has("items")){ JsonResItems =
	 * jsonResObject.getJSONArray("items"); } return JsonResItems; } catch
	 * (UnirestException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * return null; }
	 * 
	 * 
	 * private JSONArray getENCChartData(String authToken) throws JSONException {
	 * 
	 * Unirest.setTimeouts(0, 0); HttpResponse<String> response; try { response =
	 * Unirest .get("http://nho.giksindia.com/o/c/ocencs/") .header("Authorization",
	 * authToken).header("Cookie", "JSESSIONID=9C0644D63C39173B7CDF464F38143E2F")
	 * .asString(); JSONArray JsonResItems = JSONFactoryUtil.createJSONArray();
	 * JSONObject jsonResObject =
	 * JSONFactoryUtil.createJSONObject(response.getBody().toString());
	 * if(jsonResObject.has("items")){ JsonResItems =
	 * jsonResObject.getJSONArray("items"); } return JsonResItems; } catch
	 * (UnirestException e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * return null; }
	 */

	private String getAuthenticationToken() throws JSONException {
		Unirest.setTimeouts(0, 0);
		try {
			HttpResponse<String> response = Unirest.post("https://nho.giksindia.com/o/oauth2/token")
					.header("Content-Type", "application/x-www-form-urlencoded")
					.field("client_id", "id-5e75518f-50b0-d798-cd87-47697def7a")
					.field("client_secret", "secret-cbec6aa7-d95c-a9f7-748d-3a0e6289e8b")
					.field("grant_type", "client_credentials").asString();
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject(response.getBody());
			_logger.debug("Access token" + jsonObject.getString("access_token"));
			return jsonObject.getString("access_token");
		} catch (UnirestException | JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@GET
	@Path("/ga4/activeUsers")
	@Produces("application/json")
	public String getActiveUsers(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			int activeUsers = ShowActiveUserCount.fetchActiveUsers(startDate,endDate);
			responseJson.put("activeUsers", activeUsers);
		} catch (IOException e) {
			_logger.error("Error fetching active users from GA4", e);
			responseJson.put("error", "Error fetching active users from GA4: " + e.getMessage());
		} catch (java.io.IOException e) {
			e.printStackTrace();
		}
		return responseJson.toString();
	}

	@GET
	@Path("/ga4/activeUsersByCountry")
	@Produces("application/json")
	public String getActiveUsersByCountry(@QueryParam("startDate") String startDate,
	                                      @QueryParam("endDate") String endDate) {
		_logger.info("start date in country in serviceBuilder***" + startDate+"end date in country in serviceBuilder****"+endDate);
	    JSONObject responseJson = JSONFactoryUtil.createJSONObject();
	    try {
	        JsonObject result = null;
	        try {
	            result = ShowActiveUserByCountry.fetchActiveUsersByCountry(startDate, endDate);
	        } catch (java.io.IOException e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	        _logger.info("Result of active users by country: " + result);
	        responseJson.put("activeUsersByCountry", result);
	    } catch (IOException e) {
	        _logger.error("Error fetching active users by country from GA4", e);
	        responseJson.put("error", "Error fetching active users by country from GA4: " + e.getMessage());
	    }
	    return responseJson.toString();
	}


		@GET
		@Path("/ga4/activeUsersByGender")
		@Produces("application/json")
		public String getActiveUsersByGender(@QueryParam("startDate") String startDate,
                @QueryParam("endDate") String endDate) {
	_logger.info("start date in gender in serviceBuilder***" + startDate+"end date in gender in serviceBuilder****"+endDate);
			JSONObject responseJson = JSONFactoryUtil.createJSONObject();
			try {
				JsonObject result = null;
				try {
				result = ShowActiveUserByGender.fetchActiveUsersByGender(startDate, endDate);
					_logger.info("result of active user by gender *******" + result);
				} catch (java.io.IOException e) {
					e.printStackTrace();
				}
				responseJson.put("activeUsersByCountry", result);
			} catch (IOException e) {
				_logger.error("Error fetching active users by gender from GA4", e);
				responseJson.put("error", "Error fetching active users by gender from GA4: " + e.getMessage());
			}
			return responseJson.toString();
		}



	@GET
	@Path("/ga4/activeUsersByAge")
	@Produces("application/json")
	public String getActiveUsersByAge(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
	_logger.info("start date in age in serviceBuilder***" + startDate+"end date in age in serviceBuilder****"+endDate);
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			JsonObject result = null;
			try {
				result = ShowActiveUserByAge.fetchActiveUsersByAge(startDate, endDate);
				_logger.info("result of active user by age *******" + result);
			} catch (java.io.IOException e) {
				e.printStackTrace();
			}
			responseJson.put("activeUsersByAge", result);
		} catch (IOException e) {
			_logger.error("Error fetching active users by Age from GA4", e);
			responseJson.put("error", "Error fetching active users by Age from GA4: " + e.getMessage());
		}
		return responseJson.toString();
	}

	@GET
	@Path("/ga4/pageviewsCount")
	@Produces("application/json")
	public String getPageviewUsers(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
  _logger.info("start date in pageviewsCount in serviceBuilder***" + startDate+"end date in pageviewsCount in serviceBuilder****"+endDate);
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			int pageviewsCount = ShowPageviewsCount.fetchPageViewCount(startDate, endDate);
			responseJson.put("pageviewsCount", pageviewsCount);
		} catch (IOException e) {
			_logger.error("Error fetching active users from GA4", e);
			responseJson.put("error", "Error fetching page view count from GA4: " + e.getMessage());
		}
		return responseJson.toString();
	}

	@GET
	@Path("/ga4/sessionsCount")
	@Produces("application/json")
	public String getSessionCount(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
_logger.info("start date in sessions in serviceBuilder***" + startDate+"end date in sessions in serviceBuilder****"+endDate);
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			int sessionsCount = ShowSessionsCount.fetchSessionCount(startDate, endDate);
			responseJson.put("sessionsCount", sessionsCount);
		} catch (IOException e) {
			_logger.error("Error fetching active users from GA4", e);
			responseJson.put("error", "Error fetching sessions count from GA4: " + e.getMessage());
		}
		return responseJson.toString();
	}
	
	@GET
	@Path("/ga4/activeUsersByCity")
	@Produces("application/json")
	public String getActiveUsersByCity(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
	_logger.info("start date in sessions in City***" + startDate+"end date in sessions in City****"+endDate);
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			JsonObject result = null;
			try {
				result = ShowActiveUserByCity.fetchActiveUsersByCity(startDate,endDate);
				_logger.info("result of active user by City *******" + result);
			} catch (java.io.IOException e) {
				e.printStackTrace();
			}
			responseJson.put("activeUsersByCity", result);
		} catch (IOException e) {
			_logger.error("Error fetching active users by city from GA4", e);
			responseJson.put("error", "Error fetching active users by city from GA4: " + e.getMessage());
		}
		return responseJson.toString();
	}
	
	@GET
	@Path("/ga4/activeUsersByCountryLast30Minutes")
	@Produces("application/json")
	public String getActiveUsersByCountryLast30Minutes(@QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
  _logger.info("start date in CountryLast30Minutes in City***" + startDate+"end date in CountryLast30Minutes in City****"+endDate);
		JSONObject responseJson = JSONFactoryUtil.createJSONObject();
		try {
			JsonObject result = null;
			try {
				result = ShowActiveUserByCountryLast30Minutes.fetchActiveUsersByCountryLast30Minutes(startDate, endDate);
				_logger.info("result of active user by CountryLast30Minutes *******" + result);
			} catch (java.io.IOException e) {
				e.printStackTrace();
			}
			responseJson.put("activeUsersByCountryLast30Minutes", result);
		} catch (IOException e) {
			_logger.error("Error fetching active users by city from GA4", e);
			responseJson.put("error", "Error fetching active users by CountryLast30Minutes from GA4: " + e.getMessage());
		}
		return responseJson.toString();
	}
	
	
	@GET
	@Path("/ga4/fetchPageViewCountOfPerDay")
	@Produces("application/json")
	public String fetchPageViewCountOfPerDay(@QueryParam("startDate") String startDate,
	                                         @QueryParam("endDate") String endDate) {
	    _logger.info("Start date: " + startDate + ", End date: " + endDate);

	    JSONObject responseJson = JSONFactoryUtil.createJSONObject();

	    try {
	        JsonObject result = ShowPageviewCountOfPerDay.fetchPageViewCountOfPerDay(startDate, endDate);
	        _logger.info("Result of page view count of per day: " + result);

	        // Directly return the JsonObject as a JSON string
	        return result.toString();
	    } catch (IOException e) {
	        _logger.error("Error fetching page view count of per day from GA4", e);
	        responseJson.put("error", "Error fetching page view count of per day from GA4: " + e.getMessage());
	        return responseJson.toString();
	    }
	}

	Log _logger = LogFactoryUtil.getLog(NhoServiceBridgeImplApplication.class.getName());
}
