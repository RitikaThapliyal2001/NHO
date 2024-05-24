package com.nho.indiawins.navtex.data.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,

		"mvc.command.name=/add/indiawins/navtex" }, service = MVCResourceCommand.class)
public class AddIndiawinsNavtexResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddIndiawinsNavtexResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsNavtex.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}