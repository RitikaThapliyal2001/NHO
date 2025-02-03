package com.nho.hydrographic.notes.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;
import com.nho.service.model.RegistrationForm;
import com.nho.service.service.RegistrationFormLocalServiceUtil;

import java.util.Random;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,
        "mvc.command.name=/registration/form" }, service = MVCResourceCommand.class)
public class RegistrationFormResourceCommand implements MVCResourceCommand {
    private static Log _log = LogFactoryUtil.getLog(RegistrationFormResourceCommand.class.getName());

    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
            throws PortletException {
        _log.info("inside RegistrationFormResourceCommand ResourceCommand-----------------------");
        ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
        String nameOfTheShip = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameOfTheShip"));
        String address = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "address"));
        String emailAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "emailAddress"));
        String mobileNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "mobileNumber"));
        
        RegistrationForm registrationForm = null;
        if (Validator.isNull(registrationForm)) {
            registrationForm = RegistrationFormLocalServiceUtil.createRegistrationForm(CounterLocalServiceUtil.increment());
        }
        registrationForm.setUserName(themeDisplay.getUser().getFullName());
        registrationForm.setNameOfTheShip(nameOfTheShip);
        registrationForm.setAddress(address);
        registrationForm.setEmailAddress(emailAddress);
        registrationForm.setMobileNumber(mobileNumber);

        // Generate a unique 4-digit registration number (between 1000 and 9999)
        Random random = new Random();
        int randomNumber = 1000 + random.nextInt(9000); // Random 4-digit number
        String registrationNumber = "ID-" + randomNumber;

        registrationForm.setRegistrationNumber(registrationNumber); // Set the generated registration number
        _log.info("Generated Registration Number: " + registrationNumber);

        // Save the registration form
        RegistrationFormLocalServiceUtil.updateRegistrationForm(registrationForm);

        return false;
    }
}
