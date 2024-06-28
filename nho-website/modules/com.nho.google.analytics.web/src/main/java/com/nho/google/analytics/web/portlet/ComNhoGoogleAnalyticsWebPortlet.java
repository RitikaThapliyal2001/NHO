package com.nho.google.analytics.web.portlet;

import com.nho.ga4.service.util.GA4ServiceUtil;
import com.nho.ga4.service.util.ShowActiveUserCount;
import com.nho.google.analytics.web.constants.ComNhoGoogleAnalyticsWebPortletKeys;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.liferay.adaptive.media.exception.AMRuntimeException.IOException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;

/**
 * @author hp
 */
@Component(
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.display-name=ComNhoGoogleAnalyticsWeb",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + ComNhoGoogleAnalyticsWebPortletKeys.COMNHOGOOGLEANALYTICSWEB,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class ComNhoGoogleAnalyticsWebPortlet extends MVCPortlet {
    public void doView(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException, java.io.IOException {
        GA4ServiceUtil ga4AnalyticsService = new GA4ServiceUtil();
        JsonObject analyticsData = ga4AnalyticsService.fetchActiveUsersByCountry();

        List<Map<String, Object>> data = new ArrayList<>();

        if (analyticsData != null) {
            JsonArray rows = analyticsData.getAsJsonArray("rows");
            if (rows != null) {
                for (JsonElement rowElement : rows) {
                    JsonObject row = rowElement.getAsJsonObject();
                    String country = row.getAsJsonArray("dimensionValues").get(0).getAsJsonObject().get("value").getAsString();
                    int activeUsers = row.getAsJsonArray("metricValues").get(0).getAsJsonObject().get("value").getAsInt();

                    Map<String, Object> dataPoint = new HashMap<>();
                    dataPoint.put("country", country);
                    dataPoint.put("activeUsers", activeUsers);
                    data.add(dataPoint);
                }
            }
        }

        renderRequest.setAttribute("analyticsData", data);
        super.doView(renderRequest, renderResponse);
        
        int activeUsers = 0;
        try {
            activeUsers = ShowActiveUserCount.fetchActiveUsers();
            System.out.println("activeUsers*******"+activeUsers);
        } catch (IOException e) {
            e.printStackTrace();
        }

        renderRequest.setAttribute("analyticsData", data);
    }
    }