package com.nho.search.web.commands;

import com.liferay.document.library.kernel.model.DLFileEntryTable;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.sql.dsl.DSLQueryFactoryUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.search.web.constants.SearchPortletKeys;
import com.nho.service.model.IntmSingleNotice;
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
			List<IntmSingleNotice> intmSingleNotices = null;
			try {
				intmSingleNotices = IntmSingleNoticeLocalServiceUtil.getIntmData_byChartNum(chartNumber);
			} catch (Exception e) {
			}
			if (intmSingleNotices != null) {
				JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByCharNumber(chartNumber);
				if (jsonArray == null) {
					_logger.error("Search results are null.");
					return false;
				}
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
						DLFolder dlFolder = null;
						long dlFileEntryId = 0;
						String pdfFileUrl = "";
						try {
							dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87553, year);
							DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId)
									.from(DLFileEntryTable.INSTANCE)
									.where(DLFileEntryTable.INSTANCE.fileName.eq(fileEntryId)
											.and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
							List<Long> dlFileEntryIds = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
							try {
								FileEntry pdffileEntry = DLAppLocalServiceUtil
										.getFileEntry(dlFileEntryIds.size() > 0 ? dlFileEntryIds.get(0) : 0);
								pdfFileUrl = DLURLHelperUtil.getPreviewURL(pdffileEntry, pdffileEntry.getFileVersion(),
										themeDisplay, StringPool.BLANK, false, true);
							} catch (Exception e) {
								_logger.info("error for DLFILE URL******" + e.getMessage());
							}
						} catch (Exception e) {
							_logger.info("error for dlFolder******" + e.getMessage());
						}
						String noticeEntry = noticeNum + " (<a href=\"" + pdfFileUrl + "\" target='_blank'>"
								+ fileEntryId + "</a>)";
						groupedByYear.computeIfAbsent(year, k -> new ArrayList<>()).add(noticeEntry);
					} catch (Exception e) {
						_logger.info("error******" + e.getMessage());
					}
				}
				try {
					for (Map.Entry<String, List<String>> entry : groupedByYear.entrySet()) {
						String year = entry.getKey();
						List<String> noticesList = entry.getValue();
						String noticeNumAndFileEntries = String.join(", ", noticesList);
						gettingValues.add(year);
						gettingValues.add(noticeNumAndFileEntries);
					}
				} catch (Exception e) {
				}
				try {
					resourceRequest.setAttribute("chartNumber", chartNumber);
					resourceRequest.setAttribute("searchResults", groupedByYear);
					resourceRequest.getPortletContext().getRequestDispatcher("/searchByChart.jsp")
							.include(resourceRequest, resourceResponse);
				} catch (Exception e) {
					_logger.error("Error forwarding to JSP", e);
				}
			}
		} catch (Exception e) {
		}
		return false;
	}
}