package com.nho.intm.chart.data.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.intm.chart.data.web.constants.IntmChartDataPortletKeys;
import com.nho.intm.chart.data.web.constants.IntmChartDataWorkflowConstants;
import com.nho.service.model.IntmChartInt;
import com.nho.service.service.IntmChartIntLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmChartDataPortletKeys.INTMCHARTDATA,

		"mvc.command.name=/chart/int/data" }, service = MVCResourceCommand.class)
public class IntmChartDataResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IntmChartDataResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("Chart intm Data Resource Command Startred");
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		String intNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "intNum"));
		String editionTitle = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "editionTitle"));
		String publishedOn = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publishedOn"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		long intmChartIntId=ParamUtil.getLong(resourceRequest, "intmChartIntId");

		IntmChartInt chartIntData = null;
		try {
			chartIntData=IntmChartIntLocalServiceUtil.getIntmChartInt(intmChartIntId);
		} catch (Exception e) {
		}
		if(chartIntData==null) {
			chartIntData = IntmChartIntLocalServiceUtil.createIntmChartInt(CounterLocalServiceUtil.increment());
		}
		chartIntData.setChartNum(chartNum);
		chartIntData.setIntNum(intNum);
		chartIntData.setEditionTitle(editionTitle);
		try {
			if (Validator.isNotNull(publishedOn)) {
				chartIntData.setPublishedOn(new SimpleDateFormat("yyyy-MM-dd").parse(publishedOn));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		chartIntData.setStatusInChartInt(status);
		IntmChartIntLocalServiceUtil.updateIntmChartInt(chartIntData);
		_log.info("Chart intm Data Resource Command ended with the updated values");
		return false;
	}

}
