package com.nho.nautical.publication.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.nautical.publication.constants.NauticalPublicationPortletKeys;
import com.nho.service.service.NauticalPublicationLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + NauticalPublicationPortletKeys.NAUTICALPUBLICATION,

		"mvc.command.name=/delete/row/in/nautical/publication" }, service = MVCResourceCommand.class)
public class DeleteNauticalPublicationRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long nauticalPublicationId = ParamUtil.getLong(resourceRequest, "nauticalPublicationId");
		try {
			NauticalPublicationLocalServiceUtil.deleteNauticalPublication(nauticalPublicationId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}
}
