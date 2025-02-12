package com.nho.hydrographic.notes.admin.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.hydrographic.notes.admin.web.constants.ComNhoHydrographicNotesAdminWebPortletKeys;
import com.nho.service.model.HydrographicNoteIh;
import com.nho.service.service.HydrographicNoteIhLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesAdminWebPortletKeys.COMNHOHYDROGRAPHICNOTESADMINWEB,

"mvc.command.name=/show/data/of/ih/in/click/of/view/button" }, service = MVCResourceCommand.class)
public class ShowAllTheFormDataOfIh102FormResourceCommand implements MVCResourceCommand{
	
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
        JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		long hydrographicNoteIhId = ParamUtil.getLong(resourceRequest, "hydrographicNoteIhId");
		System.out.println("hydrographicNoteIhId in java resource command-----------------"+hydrographicNoteIhId);
		HydrographicNoteIh hydroGraphicNoteIhData = null;
		try {
			hydroGraphicNoteIhData = HydrographicNoteIhLocalServiceUtil.getHydrographicNoteIh(hydrographicNoteIhId);
		}catch (Exception e) {
		}
		jsonFeed.put("APP_DATA", hydroGraphicNoteIhData);
		resourceResponse.setContentType("application/json");
			try {
				resourceResponse.getWriter().write(jsonFeed.toString());
			} catch (IOException e) {
				e.printStackTrace();
			}
		return false;
	}
}
