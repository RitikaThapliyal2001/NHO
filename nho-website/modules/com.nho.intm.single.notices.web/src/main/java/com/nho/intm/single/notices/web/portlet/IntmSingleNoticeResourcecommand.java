package com.nho.intm.single.notices.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesWorkflowConstants;
import com.nho.service.model.INTMCharts;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.INTMChartsLocalServiceUtil;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,

		"mvc.command.name=/intm/single/notice" }, service = MVCResourceCommand.class)
public class IntmSingleNoticeResourcecommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IntmSingleNoticeResourcecommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("Intm Signle Notice Resource Command Started");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		String year = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "year"));
		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
		String noticeNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "noticeNum"));
		String checkboxStateOfPandT = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "checkboxStateOfPandT"));
		String oldNoticeNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "oldNoticeNum"));
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		_log.info("checkboxStateOfPandT****" + checkboxStateOfPandT);
		long intmSingleNoticeId = ParamUtil.getLong(resourceRequest, "intmSingleNoticeId");

		IntmSingleNotice intmsigleNotice = null;
		long intmMonthlyReportId = 0;
		try {
			intmsigleNotice = IntmSingleNoticeLocalServiceUtil.getIntmSingleNotice(intmSingleNoticeId);
			intmMonthlyReportId = IntmMonthlyReportLocalServiceUtil.getIntmMonthReportIdByYearEdition(year, edition);
		} catch (Exception e) {
		}
		if (intmsigleNotice == null) {
			intmsigleNotice = IntmSingleNoticeLocalServiceUtil
					.createIntmSingleNotice(CounterLocalServiceUtil.increment());
		}
		intmsigleNotice.setYear(year);
		intmsigleNotice.setEdition(edition);
		intmsigleNotice.setNoticeNum(noticeNum);
		intmsigleNotice.setPAndT(checkboxStateOfPandT);
		intmsigleNotice.setOldNoticeNum(oldNoticeNum);
		intmsigleNotice.setChartNum(chartNum);
//		intmsigleNotice.setIntmSingleNoticeId(intmMonthlyReportId);
		intmsigleNotice.setStatus(IntmSingleNoticesWorkflowConstants.SUBMITTED_Label);
		IntmSingleNoticeLocalServiceUtil.updateIntmSingleNotice(intmsigleNotice);
		jsonOBJ.put("intmSingleNoticeId", intmsigleNotice.getIntmSingleNoticeId());
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			addIntmChartData(chartNum, intmSingleNoticeId);
		} catch (JSONException e) {
			throw new RuntimeException(e);
		}
		return false;
	}

	private void addIntmChartData(String chartNum, long intmSingleNoticeId) throws JSONException {
		if (Validator.isNotNull(chartNum)) {
			JSONArray jsonArray = JSONFactoryUtil.createJSONArray(chartNum);
			INTMCharts intmCharts = null;
			for (int i = 0; i < jsonArray.length(); i++) {
				if (Validator.isNotNull(jsonArray.getString(i))) {
					intmCharts = INTMChartsLocalServiceUtil
							.createINTMCharts(CounterLocalServiceUtil.increment(INTMCharts.class.getName()));
					intmCharts.setIntmChartsId(Long.valueOf(jsonArray.getString(i)));
					intmCharts.setNoticeId(intmSingleNoticeId);
					intmCharts.setStatus("1");
					INTMChartsLocalServiceUtil.updateINTMCharts(intmCharts);
				}
				System.out.println();
			}
		}
	}

}
