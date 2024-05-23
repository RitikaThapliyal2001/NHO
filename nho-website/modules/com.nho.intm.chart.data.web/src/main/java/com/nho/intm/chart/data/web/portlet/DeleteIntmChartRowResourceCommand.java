package com.nho.intm.chart.data.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.chart.data.web.constants.IntmChartDataPortletKeys;
import com.nho.service.service.IntmChartIntLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmChartDataPortletKeys.INTMCHARTDATA,

		"mvc.command.name=/delete/row/in/intm/charts" }, service = MVCResourceCommand.class)
public class DeleteIntmChartRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long intmChartIntId = ParamUtil.getLong(resourceRequest, "intmChartIntId");
		try {
			IntmChartIntLocalServiceUtil.deleteIntmChartInt(intmChartIntId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}
}
