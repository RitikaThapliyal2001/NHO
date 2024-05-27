package com.nho.nautical.publication.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.nautical.publication.constants.NauticalPublicationPortletKeys;
import com.nho.service.model.NauticalPublication;
import com.nho.service.service.NauticalPublicationLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + NauticalPublicationPortletKeys.NAUTICALPUBLICATION,

		"mvc.command.name=/nautical/publication" }, service = MVCResourceCommand.class)
public class NauticalPublicationResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(NauticalPublicationResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("Intm Signle Notice Resource Command Startred");
		String name = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "name"));
		String description = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "description"));
		String details = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "details"));
		String pubNo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "pubNo"));
		String edition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "edition"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		long nauticalPublicationId = ParamUtil.getLong(resourceRequest, "nauticalPublicationId");

		NauticalPublication nauticalPubData = null;
		try {
			nauticalPubData = NauticalPublicationLocalServiceUtil.getNauticalPublication(nauticalPublicationId);
		} catch (Exception e) {
		}
		if (nauticalPubData == null) {
			nauticalPubData = NauticalPublicationLocalServiceUtil
					.createNauticalPublication(CounterLocalServiceUtil.increment());
		}
		nauticalPubData.setName(name);
		nauticalPubData.setDescription(description);
		nauticalPubData.setDetails(details);
		nauticalPubData.setPubNum(pubNo);
		nauticalPubData.setEdition(edition);
		nauticalPubData.setStatusInNauticalPublication(status);
		NauticalPublicationLocalServiceUtil.updateNauticalPublication(nauticalPubData);
		return false;
	}

}