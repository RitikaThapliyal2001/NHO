package com.nho.intm.monthly.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,

		"mvc.command.name=/add/intm/monthly" }, service = MVCResourceCommand.class)
public class AddIntmMonthlyResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(AddIntmMonthlyResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/addIntmMonthlyData.jsp").include(resourceRequest,
					resourceResponse);
		} catch (Exception e) {
			_logger.info(e.getMessage());
		}
		return false;
	}
}