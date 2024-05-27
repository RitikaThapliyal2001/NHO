package com.nho.enc.data.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.enc.data.web.constants.EncsDataPortletKeys;
import com.nho.service.model.OcEnc;
import com.nho.service.service.OcEncLocalServiceUtil;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + EncsDataPortletKeys.ENCSDATA,

		"mvc.command.name=/edit/form/data/in/ocEnc" }, service = MVCResourceCommand.class)
public class EditOcEncFormDataResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditOcEncFormDataResourceCommand.class);
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long ocEncId = ParamUtil.getLong(resourceRequest, "ocEncId");
		OcEnc data = null;
		try {
			data = OcEncLocalServiceUtil.getOcEnc(ocEncId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("data", data);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addOcEnc.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}