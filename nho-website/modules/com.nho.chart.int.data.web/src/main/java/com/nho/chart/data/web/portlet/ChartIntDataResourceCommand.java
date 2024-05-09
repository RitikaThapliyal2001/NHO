package com.nho.chart.data.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.chart.data.web.constants.ChartIntDataPortletKeys;
import com.nho.service.model.IntmChartInt;
import com.nho.service.service.IntmChartIntLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ChartIntDataPortletKeys.CHARTINTDATA,

		"mvc.command.name=/chart/int/data" }, service = MVCResourceCommand.class)
public class ChartIntDataResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		String intNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "intNum"));
		String editionTitle = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "editionTitle"));
		String publishedOn = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publishedOn"));

		IntmChartInt chartIntData = null;
		chartIntData = IntmChartIntLocalServiceUtil.createIntmChartInt(CounterLocalServiceUtil.increment());
		chartIntData.setChartNum(chartNum);
		chartIntData.setIntNum(intNum);
		chartIntData.setEditionTitle(editionTitle);
		chartIntData.setPublishedOn(publishedOn);
		IntmChartIntLocalServiceUtil.updateIntmChartInt(chartIntData);
		return false;
	}

}
