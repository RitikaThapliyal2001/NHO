package com.nho.enc.data.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.enc.data.web.constants.EncsDataPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + EncsDataPortletKeys.ENCSDATA,

		"mvc.command.name=/add/ocEnc" }, service = MVCResourceCommand.class)
public class AddOcEncResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddOcEncResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addOcEnc.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}