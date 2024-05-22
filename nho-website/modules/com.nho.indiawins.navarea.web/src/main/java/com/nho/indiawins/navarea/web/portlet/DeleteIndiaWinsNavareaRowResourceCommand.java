package com.nho.indiawins.navarea.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.service.IndiaWinsNavareaLocalServiceUtil;
import com.nho.service.service.OcEncLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

		"mvc.command.name=/india/wins/nav/area/data" }, service = MVCResourceCommand.class)
public class DeleteIndiaWinsNavareaRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsNavareaId = ParamUtil.getLong(resourceRequest, "indiaWinsNavareaId");
		try {
			IndiaWinsNavareaLocalServiceUtil.deleteIndiaWinsNavarea(indiaWinsNavareaId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}

}
