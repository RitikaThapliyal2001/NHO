package com.nho.chart.data.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.chart.data.web.constants.ChartDataPortletKeys;
import com.nho.service.model.OcChart;
import com.nho.service.service.OcChartLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ChartDataPortletKeys.CHARTDATA,

"mvc.command.name=/edit/form/data/in/ocChart" }, service = MVCResourceCommand.class)
public class EditFormDataResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long ocChartId = ParamUtil.getLong(resourceRequest, "ocChartId");
		OcChart ocChart=null;
		try {
			ocChart=OcChartLocalServiceUtil.getOcChart(ocChartId);
		} catch (PortalException e) {
		}
		resourceRequest.setAttribute("ocChart",ocChart);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addOCCharts.jsp").include(resourceRequest, resourceResponse);
	       }catch(Exception e){
	       }
		return false;
	}

}
