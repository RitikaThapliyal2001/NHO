//package com.nho.intm.monthly.data.web.portlet;
//
//import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
//import com.liferay.portal.kernel.log.Log;
//import com.liferay.portal.kernel.log.LogFactoryUtil;
//import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
//import com.liferay.portal.kernel.util.HtmlUtil;
//import com.liferay.portal.kernel.util.ParamUtil;
//import com.nho.intm.monthly.data.upload.document.commands.IntmMonthlyDocumentResourceCommand;
//import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;
//import com.nho.intm.monthly.data.web.constants.IntmMontlyDataWorkflowConstants;
//import com.nho.service.model.IntmMonthlyReport;
//import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;
//
//import javax.portlet.PortletException;
//import javax.portlet.ResourceRequest;
//import javax.portlet.ResourceResponse;
//
//import org.osgi.service.component.annotations.Component;
//
//@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,
//
//		"mvc.command.name=/intm/monthly/data" }, service = MVCResourceCommand.class)
//public class IntmMonthlyResourceCommand implements MVCResourceCommand {
//	private static Log _log = LogFactoryUtil.getLog(IntmMonthlyResourceCommand.class.getName());
//
//	@Override
//	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
//			throws PortletException {
//
//		_log.info("Intm Monthly Resource Command Startred");
//		String year = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "year"));
//		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
//		String fileId = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "fileID"));
//
//		IntmMonthlyReport intmdata = null;
//		try {
//			intmdata = IntmMonthlyReportLocalServiceUtil.createIntmMonthlyReport(CounterLocalServiceUtil.increment());
//		} catch (Exception e) {
//		}
//		intmdata.setYear(year);
//		intmdata.setEdition(edition);
//		intmdata.setStatus(IntmMontlyDataWorkflowConstants.SUBMITTED_Label);
//		_log.info("Intm Monthly Resource Command end");
//		IntmMonthlyDocumentResourceCommand.uploadFolder(intmdata.getIntmMonthlyReportId(), resourceRequest,
//				fileId, "Intm Monthly Supported Documents",intmdata,intmdata.getIntmMonthlyReportId());
//		IntmMonthlyReportLocalServiceUtil.updateIntmMonthlyReport(intmdata);
//		return false;
//	}
//
//}
