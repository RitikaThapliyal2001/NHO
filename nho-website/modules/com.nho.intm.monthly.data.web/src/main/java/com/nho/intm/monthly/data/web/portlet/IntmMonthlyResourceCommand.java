package com.nho.intm.monthly.data.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,

"mvc.command.name=/chart/data" }, service = MVCResourceCommand.class)
public class IntmMonthlyResourceCommand implements MVCResourceCommand{
	private static Log _log = LogFactoryUtil.getLog(IntmMonthlyResourceCommand.class.getName());
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		
		
		
		
		return false;
	}

}
