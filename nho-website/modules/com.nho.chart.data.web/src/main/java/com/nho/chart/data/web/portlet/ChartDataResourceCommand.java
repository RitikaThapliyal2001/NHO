package com.nho.chart.data.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.chart.data.web.constants.ChartDataPortletKeys;
import com.nho.service.model.OcChart;
import com.nho.service.service.OcChartLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ChartDataPortletKeys.CHARTDATA,

		"mvc.command.name=/chart/data" }, service = MVCResourceCommand.class)
public class ChartDataResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(ChartDataResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("Chart Data Resource Command Startred");
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		String chartInt = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "INT"));
		String folio = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "folio"));
		String name = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "name"));
		String category = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "category"));
		String generalArea = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "generalArea"));
		String Dpub = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "Dpub"));
		String reprint = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "reprint"));
		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
		String scale = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "scale"));
		String enc = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "enc"));
		String latFrom = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latFrom"));
		String longFrom = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longFrom"));
		String latTo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latTo"));
		String longTo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longTo"));
		long ocChartId = ParamUtil.getLong(resourceRequest, "ocChartId");
		OcChart ocChart = null;
		try {
		ocChart=OcChartLocalServiceUtil.getOcChart(ocChartId);
		}catch (Exception e) {
		}
		if(Validator.isNull(ocChart)) {
			ocChart = OcChartLocalServiceUtil.createOcChart(CounterLocalServiceUtil.increment());
		}
		ocChart.setChartNo(chartNum);
		ocChart.setIntValue(chartInt);
		ocChart.setFolio(folio);
		ocChart.setName(name);
		ocChart.setCategory(category);
		ocChart.setGeneralArea(generalArea);
		try {
			if (Validator.isNotNull(Dpub)) {
				ocChart.setDpub(new SimpleDateFormat("yyyy-MM-dd").parse(Dpub));
			}
		} catch (ParseException e) {
		}
		ocChart.setReprint(reprint);
		ocChart.setEdition(edition);
		ocChart.setScale(scale);
		ocChart.setEnc(enc);
		ocChart.setLatFrom(latFrom);
		ocChart.setLongFrom(longFrom);
		ocChart.setLatTo(latTo);
		ocChart.setLongTo(longTo);
		OcChartLocalServiceUtil.updateOcChart(ocChart);
		_log.info("Chart Data Resource Command ended with the updated values");
		return false;
	}

}
