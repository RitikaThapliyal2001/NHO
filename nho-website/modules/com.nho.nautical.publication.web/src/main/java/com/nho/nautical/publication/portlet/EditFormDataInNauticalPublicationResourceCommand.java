package com.nho.nautical.publication.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.nautical.publication.constants.NauticalPublicationPortletKeys;
import com.nho.service.model.NauticalPublication;
import com.nho.service.service.NauticalPublicationLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + NauticalPublicationPortletKeys.NAUTICALPUBLICATION,

		"mvc.command.name=/edit/form/data/in/nautical/publication" }, service = MVCResourceCommand.class)
public class EditFormDataInNauticalPublicationResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditFormDataInNauticalPublicationResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long nauticalPublicationId = ParamUtil.getLong(resourceRequest, "nauticalPublicationId");
		NauticalPublication data = null;
		try {
			data = NauticalPublicationLocalServiceUtil.getNauticalPublication(nauticalPublicationId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("data", data);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addNauticalPublication.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}