package com.nho.indiawins.tp.notices.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsTPNoticesPortletKeys.INDIAWINSTPNOTICES,

		"mvc.command.name=/edit/form/data/in/indiawins/pandtnotice" }, service = MVCResourceCommand.class)
public class EditFormDataInIndiawinsPAndTNoticeResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditFormDataInIndiawinsPAndTNoticeResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsTAndPNoticesId = ParamUtil.getLong(resourceRequest, "indiaWinsTAndPNoticesId");
		IndiaWinsTAndPNotices dataForEdit = null;
		try {
			dataForEdit = IndiaWinsTAndPNoticesLocalServiceUtil.getIndiaWinsTAndPNotices(indiaWinsTAndPNoticesId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("dataForEdit", dataForEdit);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsTAndPNotice.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}