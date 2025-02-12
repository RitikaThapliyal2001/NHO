package com.nho.hydrographic.notes.admin.web.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.hydrographic.notes.admin.web.constants.ComNhoHydrographicNotesAdminWebPortletKeys;
import com.nho.service.service.RegistrationFormLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesAdminWebPortletKeys.COMNHOHYDROGRAPHICNOTESADMINWEB,

"mvc.command.name=/delete/row/in/registration/form/detail" }, service = MVCResourceCommand.class)
public class DeleteRegistrationFormRowResourceCommand implements MVCResourceCommand{

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		long registrationFormId = ParamUtil.getLong(resourceRequest, "registrationFormId");
		try {
			RegistrationFormLocalServiceUtil.deleteRegistrationForm(registrationFormId);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		return false;
	}

}
