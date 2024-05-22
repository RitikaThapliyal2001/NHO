package com.nho.enc.data.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.enc.data.web.constants.EncsDataPortletKeys;
import com.nho.service.service.OcEncLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + EncsDataPortletKeys.ENCSDATA,

		"mvc.command.name=/delete/row/in/oc/enc" }, service = MVCResourceCommand.class)
public class DeleteOcEncRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long ocEnctId = ParamUtil.getLong(resourceRequest, "ocEnctId");
		try {
			OcEncLocalServiceUtil.deleteOcEnc(ocEnctId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}

}
