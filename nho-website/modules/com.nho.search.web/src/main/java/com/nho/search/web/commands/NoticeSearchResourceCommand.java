package com.nho.search.web.commands;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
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
			String noticeNumber = ParamUtil.getString(resourceRequest, "noticeNumber");
			String bi_year = ParamUtil.getString(resourceRequest, "bi_year");
			JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByNoticeAndYear(noticeNumber,
					bi_year);
			String noticeNum = "";
			String charts = "";
			String edition = "";
			String fileEntryId = "";
			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				noticeNum = jsonObject.getString("noticeNum");
				charts = jsonObject.getString("Charts");
				edition = jsonObject.getString("edition");
				fileEntryId = jsonObject.getString("fileEntryId");
			}
			_logger.info("Search Results ==========" + jsonArray.toString());
			_logger.info("noticeNum ==========" + noticeNum);
			_logger.info("charts ==========" + charts);
			_logger.info("edition ==========" + edition);
			_logger.info("fileEntryId ==========" + fileEntryId);
			resourceRequest.setAttribute("noticeNum", noticeNum);
			resourceRequest.setAttribute("charts", charts);
			resourceRequest.setAttribute("edition", edition);
			resourceRequest.setAttribute("fileEntryId", fileEntryId);
			resourceRequest.getPortletContext().getRequestDispatcher("/searchByNotices.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}

}