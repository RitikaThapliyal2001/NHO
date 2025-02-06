package com.nho.indiawins.tp.notices.portlet;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsTPNoticesPortletKeys.INDIAWINSTPNOTICES,

"mvc.command.name=/add/p/and/t/data/counter" }, service = MVCResourceCommand.class)
public class AddPAndTDataCounterResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		int indiawinsCounter = ParamUtil.getInteger(resourceRequest, "indiawinsCounter");
		resourceRequest.setAttribute("indiawinsCounter", indiawinsCounter);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsTAndPNotice.jsp").include(resourceRequest,
					resourceResponse);
		} catch (IOException e) {
		}
		return false;
	}

}
