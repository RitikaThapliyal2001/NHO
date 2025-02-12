package com.nho.hydrographic.notes.admin.web.portlet;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.hydrographic.notes.admin.web.constants.ComNhoHydrographicNotesAdminWebPortletKeys;
import com.nho.service.model.HydrographicNoteForPort;
import com.nho.service.service.HydrographicNoteForPortLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesAdminWebPortletKeys.COMNHOHYDROGRAPHICNOTESADMINWEB,

"mvc.command.name=/show/data/of/note/port/in/click/of/view/button" }, service = MVCResourceCommand.class)
public class ShowAllTheFormDataOfNotePortFormResourceCommand implements MVCResourceCommand{
	
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		long hydrographicNoteForPortId = ParamUtil.getLong(resourceRequest, "hydrographicNoteForPortId");
		System.out.println("hydrographicNoteForPortId in java resource command-----------------"+hydrographicNoteForPortId);
		HydrographicNoteForPort hydrographicNoteForPortData = null;
		try {
			hydrographicNoteForPortData = HydrographicNoteForPortLocalServiceUtil.getHydrographicNoteForPort(hydrographicNoteForPortId);
		}catch (Exception e) {
		}
		jsonFeed.put("APP_DATA", hydrographicNoteForPortData);
		resourceResponse.setContentType("application/json");
			try {
				resourceResponse.getWriter().write(jsonFeed.toString());
			} catch (IOException e) {
				e.printStackTrace();
			}
		return false;
	}
}
