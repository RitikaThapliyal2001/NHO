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
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;
import com.nho.service.model.RegistrationForm;
import com.nho.service.service.RegistrationFormLocalServiceUtil;

import java.io.IOException;
import java.util.List;
import java.util.Random;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = {
		"javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,
		"mvc.command.name=/registration/form" }, service = MVCResourceCommand.class)
public class RegistrationFormResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(RegistrationFormResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("inside RegistrationFormResourceCommand ResourceCommand-----------------------");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String nameOfTheShip = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameOfTheShip"));
		String address = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "address"));
		String emailAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "emailAddress"));
		String mobileNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "mobileNumber"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		boolean isEmailOrMobileExist = false;
		try {
			List<RegistrationForm> registrationFormDetails = RegistrationFormLocalServiceUtil.getRegistrationForms(-1,
					-1);
			for (RegistrationForm registrationFormData : registrationFormDetails) {
				if (registrationFormData.getEmailAddress().equals(emailAddress)
						&& registrationFormData.getMobileNumber().equals(mobileNumber)) {
					_log.info("Email and Mobile already exist.");
					isEmailOrMobileExist = true;
					break;
				}
			}
		} catch (Exception e) {
			_log.error("Error while checking email and mobile", e);
		}
		if (isEmailOrMobileExist) {
			jsonOBJ.put("emailAddress", emailAddress);
			jsonOBJ.put("mobileNumber", mobileNumber);
		} else {
			RegistrationForm registrationForm = RegistrationFormLocalServiceUtil
					.createRegistrationForm(CounterLocalServiceUtil.increment());
			registrationForm.setUserName(themeDisplay.getUser().getFullName());
			registrationForm.setNameOfTheShip(nameOfTheShip);
			registrationForm.setAddress(address);
			registrationForm.setEmailAddress(emailAddress);
			registrationForm.setMobileNumber(mobileNumber);
			registrationForm.setStatus(status);

			// Generate registration number
			Random random = new Random();
			String registrationNumber = "ID-" + (1000 + random.nextInt(9000));
			registrationForm.setRegistrationNumber(registrationNumber);
			RegistrationFormLocalServiceUtil.updateRegistrationForm(registrationForm);
			jsonFeed.put("message", "Registration successful.");
		}
		// Prepare JSON response
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
			_log.error("Error writing response", e);
		}
		return false;
	}
}
