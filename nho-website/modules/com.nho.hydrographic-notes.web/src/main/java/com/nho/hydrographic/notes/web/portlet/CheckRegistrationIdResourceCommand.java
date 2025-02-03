package com.nho.hydrographic.notes.web.portlet;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;
import com.nho.service.model.RegistrationForm;
import com.nho.service.service.RegistrationFormLocalServiceUtil;

import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,
        "mvc.command.name=/check/registration/id" }, service = MVCResourceCommand.class)
public class CheckRegistrationIdResourceCommand implements MVCResourceCommand {

    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
            throws PortletException {
        
        String registrationId = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "registrationId"));
        
        // Check if registrationId exists in the database
        boolean isRegistered = isRegistrationIdExists(registrationId);
        
        // Prepare JSON response
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
        jsonResponse.put("isRegistered", isRegistered);
        
        try {
            // Return JSON response to the front-end
            resourceResponse.setContentType("application/json");
            resourceResponse.getWriter().write(jsonResponse.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Check if the registration ID exists in the database
    private boolean isRegistrationIdExists(String registrationId) {
        try {
            // Fetch all registration forms from the service (you can optimize this query)
            List<RegistrationForm> registrationForms = RegistrationFormLocalServiceUtil.getRegistrationForms(-1, -1);
            for (RegistrationForm registrationForm : registrationForms) {
                if (registrationForm.getRegistrationNumber().equals(registrationId)) {
                    return true;  // Registration ID exists
                }
            }
            return false;  // Registration ID does not exist
        } catch (Exception e) {
            return false;  // If there was an error, return false
        }
    }
}
