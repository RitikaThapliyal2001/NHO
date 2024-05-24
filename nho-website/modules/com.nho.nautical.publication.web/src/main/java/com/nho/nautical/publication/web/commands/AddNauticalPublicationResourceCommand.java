package com.nho.nautical.publication.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.nautical.publication.constants.NauticalPublicationPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + NauticalPublicationPortletKeys.NAUTICALPUBLICATION,

		"mvc.command.name=/add/nautical/publication" }, service = MVCResourceCommand.class)
public class AddNauticalPublicationResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddNauticalPublicationResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addNauticalPublication.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}