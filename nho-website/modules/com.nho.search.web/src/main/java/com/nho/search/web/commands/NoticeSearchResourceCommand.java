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
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

import java.util.List;

@Component(immediate = true, property = { "javax.portlet.name=" + SearchPortletKeys.SEARCH,

		"mvc.command.name=/show/noticeYear/searchResults/" }, service = MVCResourceCommand.class)
public class NoticeSearchResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(NoticeSearchResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
			String noticeNumber = ParamUtil.getString(resourceRequest, "noticeNumber");
			String bi_year = ParamUtil.getString(resourceRequest, "bi_year");
			List<IntmSingleNotice> intmSingleNotices = null;
			try {
				intmSingleNotices = IntmSingleNoticeLocalServiceUtil.getIntmData_byChartNum(noticeNumber);
			} catch (Exception e) {
			}
			if(intmSingleNotices.size()>0) {
			JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByNoticeAndYear(noticeNumber,
					bi_year);
				if (jsonArray != null) {
					String noticeNum = "";
					String charts = "";
					String edition = "";
					String fileEntryId = "";
					for (int i = 0; i < jsonArray.length(); i++) {
						JSONObject jsonObject = jsonArray.getJSONObject(i);
						if (jsonObject != null) {
							noticeNum = jsonObject.getString("noticeNum");
							charts = jsonObject.getString("Charts");
							edition = jsonObject.getString("edition");
							fileEntryId = jsonObject.getString("fileEntryId");
						}
					}
					String fileEntry = "";
					try {
						DLFolder dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87553,
								bi_year);
						DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId)
								.from(DLFileEntryTable.INSTANCE)
								.where(DLFileEntryTable.INSTANCE.fileName.eq(fileEntryId)
										.and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
						List<Long> dlFileEntryIds = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
						_logger.info("dlFileEntryIds******" + dlFileEntryIds.toString());
						resourceRequest.setAttribute("fileEntryId",
								dlFileEntryIds.size() > 0 ? String.valueOf(dlFileEntryIds.get(0)) : 0);
					} catch (Exception e) {
						_logger.info("error for dlFolder******" + e.getMessage());
					}
					resourceRequest.setAttribute("noticeNum", noticeNum);
					resourceRequest.setAttribute("charts", charts);
					resourceRequest.setAttribute("edition", edition);
					resourceRequest.getPortletContext().getRequestDispatcher("/searchByNotices.jsp")
							.include(resourceRequest, resourceResponse);
				} else {
					_logger.warn("jsonArray is null");
				}
			}
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}

}