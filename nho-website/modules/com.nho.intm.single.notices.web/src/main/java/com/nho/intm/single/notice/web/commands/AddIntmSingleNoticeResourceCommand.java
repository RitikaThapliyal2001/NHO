package com.nho.intm.single.notice.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,

		"mvc.command.name=/add/intm/single/notice" }, service = MVCResourceCommand.class)
public class AddIntmSingleNoticeResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddIntmSingleNoticeResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmSingleNotices.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}