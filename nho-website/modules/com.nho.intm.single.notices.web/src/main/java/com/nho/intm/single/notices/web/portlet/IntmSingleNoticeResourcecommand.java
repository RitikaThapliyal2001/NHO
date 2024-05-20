//package com.nho.intm.single.notices.web.portlet;
//
//import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
//import com.liferay.portal.kernel.log.Log;
//import com.liferay.portal.kernel.log.LogFactoryUtil;
//import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
//import com.liferay.portal.kernel.util.HtmlUtil;
//import com.liferay.portal.kernel.util.ParamUtil;
//import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
//import com.nho.intm.single.notices.web.constants.IntmSingleNoticesWorkflowConstants;
//import com.nho.service.model.IntmSingleNotice;
//import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;
//
//import javax.portlet.PortletException;
//import javax.portlet.ResourceRequest;
//import javax.portlet.ResourceResponse;
//
//import org.osgi.service.component.annotations.Component;
//
//@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,
//
//		"mvc.command.name=/intm/single/notice" }, service = MVCResourceCommand.class)
//public class IntmSingleNoticeResourcecommand implements MVCResourceCommand {
//	private static Log _log = LogFactoryUtil.getLog(IntmSingleNoticeResourcecommand.class.getName());
//
//	@Override
//	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
//			throws PortletException {
//		_log.info("Intm Signle Notice Resource Command Startred");
//		String year = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "year"));
//		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
//		String noticeNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "noticeNum"));
//		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
//
//		IntmSingleNotice intmsigleNotice = null;
//		try {
//			intmsigleNotice = IntmSingleNoticeLocalServiceUtil
//					.createIntmSingleNotice(CounterLocalServiceUtil.increment());
//		} catch (Exception e) {
//		}
//		intmsigleNotice.setYear(year);
//		intmsigleNotice.setEdition(edition);
//		intmsigleNotice.setNoticeNum(noticeNum);
//		intmsigleNotice.setChartNum(chartNum);
//		intmsigleNotice.setStatus(IntmSingleNoticesWorkflowConstants.SUBMITTED_Label);
//		IntmSingleNoticeLocalServiceUtil.updateIntmSingleNotice(intmsigleNotice);
//		return false;
//	}
//
//}
