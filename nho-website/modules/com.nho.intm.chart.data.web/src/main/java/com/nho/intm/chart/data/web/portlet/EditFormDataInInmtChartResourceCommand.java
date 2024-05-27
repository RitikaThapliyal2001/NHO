package com.nho.intm.chart.data.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.chart.data.web.constants.IntmChartDataPortletKeys;
import com.nho.service.model.IntmChartInt;
import com.nho.service.service.IntmChartIntLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmChartDataPortletKeys.INTMCHARTDATA,

		"mvc.command.name=/edit/form/data/in/intm/chart" }, service = MVCResourceCommand.class)
public class EditFormDataInInmtChartResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(EditFormDataInInmtChartResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long intmChartIntId = ParamUtil.getLong(resourceRequest, "intmChartIntId");
		IntmChartInt data = null;
		try {
			data = IntmChartIntLocalServiceUtil.getIntmChartInt(intmChartIntId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("data", data);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmChart.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}