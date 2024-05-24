package com.nho.intm.single.notices.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,

		"mvc.command.name=/delete/row/in/intm/single/notice" }, service = MVCResourceCommand.class)
public class DeleteIntmSingleNoticeRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long intmSingleNoticeId = ParamUtil.getLong(resourceRequest, "intmSingleNoticeId");
		try {
			IntmSingleNoticeLocalServiceUtil.deleteIntmSingleNotice(intmSingleNoticeId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}
}
