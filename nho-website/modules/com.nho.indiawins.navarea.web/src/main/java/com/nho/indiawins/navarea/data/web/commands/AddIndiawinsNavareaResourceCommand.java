package com.nho.indiawins.navarea.data.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

		"mvc.command.name=/add/indiawins/navarea" }, service = MVCResourceCommand.class)
public class AddIndiawinsNavareaResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddIndiawinsNavareaResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsNavarea.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}