package com.nho.indiawins.navtex.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.model.IndiaWinsNavtexAdd;
import com.nho.service.service.IndiaWinsNavtexAddLocalServiceUtil;
import com.nho.service.service.IndiaWinsNavtexLocalServiceUtil;

import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,

		"mvc.command.name=/edit/form/data/in/indiawins/navtex" }, service = MVCResourceCommand.class)
public class EditFormDataInIndiawinsNavtexResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditFormDataInIndiawinsNavtexResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsNavtexId = ParamUtil.getLong(resourceRequest, "indiaWinsNavtexId");
		IndiaWinsNavtex dataOfIndiawinsNavtex = null;
		List<IndiaWinsNavtexAdd> dataOfIndiawinsNavtexAdd=null; 
		try {
			dataOfIndiawinsNavtex = IndiaWinsNavtexLocalServiceUtil.getIndiaWinsNavtex(indiaWinsNavtexId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		try {
			dataOfIndiawinsNavtexAdd=IndiaWinsNavtexAddLocalServiceUtil.getlatitude_longitude(indiaWinsNavtexId);
		}catch (Exception e) {
			e.printStackTrace();
		}
		resourceRequest.setAttribute("dataOfIndiawinsNavtex", dataOfIndiawinsNavtex);
		 resourceRequest.setAttribute("dataOfIndiawinsNavtexAdd",dataOfIndiawinsNavtexAdd);
		
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIndiawinsNavtex.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}