package com.nho.intm.chart.data.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.intm.chart.data.web.constants.IntmChartDataPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmChartDataPortletKeys.INTMCHARTDATA,

		"mvc.command.name=/add/intm/charts" }, service = MVCResourceCommand.class)
public class AddIntmChartResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddIntmChartResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmChart.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}