package com.nho.intm.single.notices.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesWorkflowConstants;
import com.nho.service.model.IntmSingleNotice;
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
		_log.info("Intm Signle Notice Resource Command Startred");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		String year = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "year"));
		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
		String noticeNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "noticeNum"));
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		long intmSingleNoticeId = ParamUtil.getLong(resourceRequest, "intmSingleNoticeId");

		IntmSingleNotice intmsigleNotice = null;
		try {
			intmsigleNotice = IntmSingleNoticeLocalServiceUtil.getIntmSingleNotice(intmSingleNoticeId);
		} catch (Exception e) {
		}
		if (intmsigleNotice == null) {
			intmsigleNotice = IntmSingleNoticeLocalServiceUtil
					.createIntmSingleNotice(CounterLocalServiceUtil.increment());
		}
		intmsigleNotice.setYear(year);
		intmsigleNotice.setEdition(edition);
		intmsigleNotice.setNoticeNum(noticeNum);
		intmsigleNotice.setChartNum(chartNum);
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
		return false;
	}

}
