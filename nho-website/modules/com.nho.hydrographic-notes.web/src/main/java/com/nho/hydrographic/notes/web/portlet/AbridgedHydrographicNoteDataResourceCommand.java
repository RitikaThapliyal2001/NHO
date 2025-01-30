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
import com.nho.service.model.AbridgedHydrographicNote;
import com.nho.service.service.AbridgedHydrographicNoteLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,

"mvc.command.name=/abridged/hydrographic/Note/Data" }, service = MVCResourceCommand.class)
public class AbridgedHydrographicNoteDataResourceCommand implements MVCResourceCommand {
	private static Log _log=LogFactoryUtil.getLog(AbridgedHydrographicNoteDataResourceCommand.class.getName());
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("inside AbridgedHydrographicNoteData ResourceCommand-----------------------");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String generalLocality = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "generalLocality"));
		String chartAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartAffected"));
		String editionNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "editionNumber"));
		String encAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "encAffected"));
		String latestUpdateHeld = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latestUpdateHeld"));
		String dateTimeOfObservation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dateTimeOfObservation"));
		String detailsOfChanges = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "detailsOfChanges"));
		String positionOfDangerLatitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "positionOfDangerLatitude"));
		String positionOfDangerLongitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "positionOfDangerLongitude"));
		String datum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "datum"));
		String nameAndAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameAndAddress"));
		String faxNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "faxNum"));
		String email = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "email"));
		String phoneNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "phoneNumber"));
		
		AbridgedHydrographicNote hydrographicNotedata=null;
		if(Validator.isNull(hydrographicNotedata)){
		   hydrographicNotedata = AbridgedHydrographicNoteLocalServiceUtil.createAbridgedHydrographicNote(CounterLocalServiceUtil.increment());
		}	
		hydrographicNotedata.setUserName(themeDisplay.getUser().getFullName());
		hydrographicNotedata.setGeneralLocality(generalLocality);
		hydrographicNotedata.setChartAffected(chartAffected);
		hydrographicNotedata.setEditionNumber(editionNumber);
		hydrographicNotedata.setEncAffected(encAffected);
		hydrographicNotedata.setLatestUpdateHeld(latestUpdateHeld);
		hydrographicNotedata.setDateTimeOfObservation(dateTimeOfObservation);
		hydrographicNotedata.setDetailsOfChanges(detailsOfChanges);
		hydrographicNotedata.setPositionOfDangerLatitude(positionOfDangerLatitude);
		hydrographicNotedata.setPositionOfDangerLongitude(positionOfDangerLongitude);
		hydrographicNotedata.setDatum(datum);
		hydrographicNotedata.setNameAndAddress(nameAndAddress);
		hydrographicNotedata.setFaxNum(faxNum);
		hydrographicNotedata.setEmail(email);
		hydrographicNotedata.setPhoneNumber(phoneNumber);
		AbridgedHydrographicNoteLocalServiceUtil.updateAbridgedHydrographicNote(hydrographicNotedata);
		jsonOBJ.put("primaryKey", hydrographicNotedata.getAbridgedHydrographicNoteId());
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}
}