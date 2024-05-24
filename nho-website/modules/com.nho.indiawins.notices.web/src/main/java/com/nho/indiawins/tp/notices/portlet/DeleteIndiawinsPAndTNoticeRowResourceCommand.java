package com.nho.indiawins.tp.notices.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;
import com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsTPNoticesPortletKeys.INDIAWINSTPNOTICES,

		"mvc.command.name=/delete/row/in/indiawins/notice" }, service = MVCResourceCommand.class)
public class DeleteIndiawinsPAndTNoticeRowResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long indiaWinsTAndPNoticesId = ParamUtil.getLong(resourceRequest, "indiaWinsTAndPNoticesId");
		try {
			IndiaWinsTAndPNoticesLocalServiceUtil.deleteIndiaWinsTAndPNotices(indiaWinsTAndPNoticesId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}
}
