package com.nho.intm.monthly.data.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,

		"mvc.command.name=/delete/row/in/intm/monthly" }, service = MVCResourceCommand.class)
public class DeleteIntmMonthlyDataRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long intmMonthlyReportId = ParamUtil.getLong(resourceRequest, "intmMonthlyReportId");
		try {
			IntmMonthlyReportLocalServiceUtil.deleteIntmMonthlyReport(intmMonthlyReportId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}
}
