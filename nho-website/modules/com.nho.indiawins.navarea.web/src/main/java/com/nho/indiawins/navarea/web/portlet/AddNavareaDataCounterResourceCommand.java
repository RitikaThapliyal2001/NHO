package com.nho.indiawins.navarea.web.portlet;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

"mvc.command.name=/add/navarea/data/counter" }, service = MVCResourceCommand.class)
public class AddNavareaDataCounterResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		int indiawinsCounter = ParamUtil.getInteger(resourceRequest, "indiawinsCounter");
		resourceRequest.setAttribute("indiawinsCounter", indiawinsCounter);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsNavarea.jsp").include(resourceRequest,
					resourceResponse);
		} catch (IOException e) {
		}
		return false;
	}

}
