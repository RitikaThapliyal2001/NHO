package com.nho.search.web.commands;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.search.web.constants.SearchPortletKeys;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + SearchPortletKeys.SEARCH,

		"mvc.command.name=/show/chart/searchResults/" }, service = MVCResourceCommand.class)
public class ChartSearchResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(ChartSearchResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			String chartNumber = ParamUtil.getString(resourceRequest, "chartNumber");
			JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByCharNumber(chartNumber);
			_logger.info("Search Results ==========" + jsonArray.toString());
//			 Initializes a map to group notices by year
			Map<String, List<String>> groupedByYear = new HashMap<>();
//			 Initializes a list to store processed values
			ArrayList<String> gettingValues = new ArrayList<String>();
//iterate loop
			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject supportingDocumentObject = jsonArray.getJSONObject(i);
				String noticeNum = supportingDocumentObject.getString("noticeNum");
				String year = supportingDocumentObject.getString("year");
				String fileEntryId = supportingDocumentObject.getString("fileEntryId");
				String noticeEntry = noticeNum + "(" + fileEntryId + ")";
				System.out.println("noticeEntry****" + noticeEntry);
				groupedByYear.computeIfAbsent(year, k -> new ArrayList<>()).add(noticeEntry);
			}
			for (Map.Entry<String, List<String>> entry : groupedByYear.entrySet()) {
				String year = entry.getKey();
				List<String> noticesList = entry.getValue();
				String noticeNumAndFileEntries = String.join(", ", noticesList);
				gettingValues.add(year);
				gettingValues.add(noticeNumAndFileEntries);
				System.out.println("year*********" + year);
				System.out.println("noticeNumAndFileEntries*********" + noticeNumAndFileEntries);
				System.out.println("groupedByYear*********" + groupedByYear);

			}
			resourceRequest.setAttribute("chartNumber", chartNumber);
			resourceRequest.setAttribute("searchResults", groupedByYear);
			resourceRequest.getPortletContext().getRequestDispatcher("/searchByChart.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}

}
