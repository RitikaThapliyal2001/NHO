package com.nho.intm.single.notices.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,

		"mvc.command.name=/edit/form/data/in/intm/single/notice" }, service = MVCResourceCommand.class)
public class EditFormDataInIntmSingleNotice implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		Log _logger = LogFactoryUtil.getLog(EditFormDataInIntmSingleNotice.class);
		long intmSingleNoticeId = ParamUtil.getLong(resourceRequest, "intmSingleNoticeId");

		IntmSingleNotice data = null;
		try {
			data = IntmSingleNoticeLocalServiceUtil.getIntmSingleNotice(intmSingleNoticeId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("data", data);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmSingleNotices.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}