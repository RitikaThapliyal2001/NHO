package com.nho.qr.code.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.qr.code.web.constants.ComNhoQrCodeWebPortletKeys;
import com.nho.service.model.OcChart;
import com.nho.service.service.OcChartLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoQrCodeWebPortletKeys.COMNHOQRCODEWEB,

		"mvc.command.name=/chart/detail" }, service = MVCResourceCommand.class)
public class AddChartDetailsResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddChartDetailsResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long ocChartId=ParamUtil.getLong(resourceRequest, "ocChartId");
		System.out.println("ocChartId***"+ocChartId);
		OcChart ocChart=null;
		try {
			ocChart=OcChartLocalServiceUtil.getOcChart(ocChartId);
			System.out.println("ocChart*******"+ocChart);
		}catch (Exception e) {
			e.printStackTrace();
		}
		resourceRequest.setAttribute("ocChart",ocChart);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addChartDetails.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}