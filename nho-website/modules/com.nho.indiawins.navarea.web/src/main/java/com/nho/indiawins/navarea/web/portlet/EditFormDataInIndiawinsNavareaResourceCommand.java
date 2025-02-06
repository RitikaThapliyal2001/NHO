package com.nho.indiawins.navarea.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.model.IndiawinsNavareaAdd;
import com.nho.service.service.IndiaWinsNavareaLocalServiceUtil;
import com.nho.service.service.IndiawinsNavareaAddLocalServiceUtil;

import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

		"mvc.command.name=/edit/form/data/in/navarea" }, service = MVCResourceCommand.class)
public class EditFormDataInIndiawinsNavareaResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditFormDataInIndiawinsNavareaResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsNavareaId = ParamUtil.getLong(resourceRequest, "indiaWinsNavareaId");
		IndiaWinsNavarea data = null;
		List<IndiawinsNavareaAdd> dataOfIndiawinsNavareaAdd=null;
		try {
			data = IndiaWinsNavareaLocalServiceUtil.getIndiaWinsNavarea(indiaWinsNavareaId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		try {
			dataOfIndiawinsNavareaAdd=IndiawinsNavareaAddLocalServiceUtil.getlatitude_longitude(indiaWinsNavareaId);
		}catch (Exception e) {
			e.printStackTrace();
		}
		resourceRequest.setAttribute("data", data);
		resourceRequest.setAttribute("indiawinsNavareaAdd",dataOfIndiawinsNavareaAdd);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsNavarea.jsp")
					.include(resourceRequest, resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}