package com.nho.indiawins.navtex.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;
import com.nho.service.service.IndiaWinsNavtexLocalServiceUtil;
import com.nho.service.service.OcEncLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,

		"mvc.command.name=/delete/row/in/indiawins/navtex" }, service = MVCResourceCommand.class)
public class DeleteIndiawinsNavtexRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsNavtexId = ParamUtil.getLong(resourceRequest, "indiaWinsNavtexId");
		try {
			IndiaWinsNavtexLocalServiceUtil.deleteIndiaWinsNavtex(indiaWinsNavtexId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}

}
