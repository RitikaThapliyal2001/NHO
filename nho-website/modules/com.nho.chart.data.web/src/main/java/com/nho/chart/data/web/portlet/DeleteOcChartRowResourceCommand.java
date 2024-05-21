//package com.nho.chart.data.web.portlet;
//
//import com.liferay.portal.kernel.exception.PortalException;
//import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
//import com.liferay.portal.kernel.util.ParamUtil;
//import com.nho.chart.data.web.constants.ChartDataPortletKeys;
//import com.nho.service.service.OcChartLocalServiceUtil;
//
//import javax.portlet.PortletException;
//import javax.portlet.ResourceRequest;
//import javax.portlet.ResourceResponse;
//
//import org.osgi.service.component.annotations.Component;
//
//@Component(immediate = true, property = { "javax.portlet.name=" + ChartDataPortletKeys.CHARTDATA,
//
//		"mvc.command.name=/delete/row/in/oc/chart" }, service = MVCResourceCommand.class)
//public class DeleteOcChartRowResourceCommand implements MVCResourceCommand {
//
//	@Override
//	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
//			throws PortletException {
//		long ocChartId = ParamUtil.getLong(resourceRequest, "ocChartId");
//		try {
//			OcChartLocalServiceUtil.deleteOcChart(ocChartId);
//		} catch (PortalException e) {
//			e.printStackTrace();
//		}
//		return false;
//	}
//
//}
