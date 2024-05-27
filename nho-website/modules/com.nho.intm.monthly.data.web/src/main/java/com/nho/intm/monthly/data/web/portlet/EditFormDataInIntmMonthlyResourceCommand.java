package com.nho.intm.monthly.data.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;
import com.nho.service.model.IntmMonthlyReport;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,

		"mvc.command.name=/edit/form/data/in/intm/monthly" }, service = MVCResourceCommand.class)
public class EditFormDataInIntmMonthlyResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		Log _logger = LogFactoryUtil.getLog(EditFormDataInIntmMonthlyResourceCommand.class);
		long intmMonthlyReportId = ParamUtil.getLong(resourceRequest, "intmMonthlyReportId");

		IntmMonthlyReport data = null;
		try {
			data = IntmMonthlyReportLocalServiceUtil.getIntmMonthlyReport(intmMonthlyReportId);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		resourceRequest.setAttribute("data", data);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmMonthlyData.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}