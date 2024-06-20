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

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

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
				_logger.info("Search Results ==========" + jsonArray.toString());
				_logger.info("noticeNum ==========" + noticeNum);
				_logger.info("charts ==========" + charts);
				_logger.info("edition ==========" + edition);
				_logger.info("fileEntryId ==========" + fileEntryId);
				String fileEntry ="";
				try {
				DLFolder dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87553,bi_year);
				DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId).from(DLFileEntryTable.INSTANCE).where(DLFileEntryTable.INSTANCE.title.eq(fileEntryId).and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
				fileEntry  = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
				}catch (Exception e) {
				}
				resourceRequest.setAttribute("fileEntryId", fileEntry);
				resourceRequest.setAttribute("noticeNum", noticeNum);
				resourceRequest.setAttribute("charts", charts);
				resourceRequest.setAttribute("edition", edition);
				resourceRequest.setAttribute("fileEntryId", fileEntryId);
				resourceRequest.getPortletContext().getRequestDispatcher("/searchByNotices.jsp")
						.include(resourceRequest, resourceResponse);
			} else {
				_logger.warn("jsonArray is null");
			}
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}

}