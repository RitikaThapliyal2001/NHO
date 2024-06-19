package com.nho.search.web.commands;

import com.liferay.document.library.kernel.model.DLFileEntryTable;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.petra.sql.dsl.DSLQueryFactoryUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;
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
			ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
			String chartNumber = ParamUtil.getString(resourceRequest, "chartNumber");
			JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByCharNumber(chartNumber);
			if (jsonArray == null) {
                _logger.error("Search results are null.");
                return false;
            }
			_logger.info("Search Results ==========" + jsonArray.toString());
//			 Initializes a map to group notices by year
			Map<String, List<String>> groupedByYear = new HashMap<>();
//			 Initializes a list to store processed values
			ArrayList<String> gettingValues = new ArrayList<String>();
//iterate loop
			for (int i = 0; i < jsonArray.length(); i++) {
				try {
				JSONObject supportingDocumentObject = jsonArray.getJSONObject(i);
				String noticeNum = supportingDocumentObject.getString("noticeNum");
				String year = supportingDocumentObject.getString("year");
				String fileEntryId = supportingDocumentObject.getString("fileEntryId");
				DLFolder dlFolder =null;
				String fileEntry=null;
				try {
				dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87553,year);
				DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId).from(DLFileEntryTable.INSTANCE).where(DLFileEntryTable.INSTANCE.title.eq(fileEntryId).and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
				fileEntry  = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
				}catch (Exception e) {
					 _logger.info("error for dlFolder******"+e.getMessage());
				}
				String noticeEntry = noticeNum + " (<a href=\"" + fileEntry + "/" + fileEntryId + "\">" + fileEntryId + "</a>)";
				System.out.println("noticeEntry****" + noticeEntry);
				System.out.println("noticeEntry****"+noticeEntry);
				groupedByYear.computeIfAbsent(year, k -> new ArrayList<>()).add(noticeEntry);
				System.out.println("groupedByYear****" + groupedByYear);
				}catch (Exception e) {
					_logger.info("error******"+e.getMessage());
				}
			}
			try {
			for (Map.Entry<String, List<String>> entry : groupedByYear.entrySet()) {
				String year = entry.getKey();
				List<String> noticesList = entry.getValue();
				String noticeNumAndFileEntries = String.join(", ", noticesList);
				gettingValues.add(year);
				gettingValues.add(noticeNumAndFileEntries);
				_logger.info("year*********" + year);
				_logger.info("noticeNumAndFileEntries*********" + noticeNumAndFileEntries);
				_logger.info("groupedByYear*********" + groupedByYear);
				
			}}catch (Exception e) {
			}
			try {
			resourceRequest.setAttribute("chartNumber", chartNumber);
			resourceRequest.setAttribute("searchResults", groupedByYear);
			resourceRequest.getPortletContext().getRequestDispatcher("/searchByChart.jsp").include(resourceRequest,
					resourceResponse);
			   } catch (Exception e) {
	                _logger.error("Error forwarding to JSP", e);
	            }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}