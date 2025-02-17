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
import com.nho.service.model.HydrographicNoteIh;
import com.nho.service.service.HydrographicNoteIhLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,

"mvc.command.name=/hydrographic/Note/Ih/Data" }, service = MVCResourceCommand.class)
public class HydrographicNoteIhDataResourceCommand implements MVCResourceCommand {
	private static Log _log=LogFactoryUtil.getLog(HydrographicNoteIhDataResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("started HydrographicNoteIhDataResourceCommand--------------------------");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String date = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "date"));
		String refNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "refNumber"));
		String address = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "address"));
		String telFaxEmailAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "telFaxEmailAddress"));
		String observationDataAndTime = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "observationDataAndTime"));
		String objectOfChangesObserved = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "objectOfChangesObserved"));
		String geographicalPositionLatitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "geographicalPositionLatitude"));
		String geographicalPositionLongitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "geographicalPositionLongitude"));
		String positionMethod = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "positionMethod"));
		String datumUsed = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "datumUsed"));
		String chartsAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartsAffected"));
		String encsAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "encsAffected"));
		String latestEditionOfIndian = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latestEditionOfIndian"));
		String tracingPlotPhotograph = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "tracingPlotPhotograph"));
		String latestUpdateDiskHeld = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latestUpdateDiskHeld"));
		String publicationAffectedEdition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publicationAffectedEdition"));
		String pageNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "pageNum"));
		String publicationAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publicationAffected"));
		String detailsOfDocuments = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "detailsOfDocuments"));
		String details = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "details"));
		String limitationsReporting = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "limitationsReporting"));
		String nameOfShip = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameOfShip"));
		
		HydrographicNoteIh hydrographicNoteIhData=null;
		if(Validator.isNull(hydrographicNoteIhData)) {
			hydrographicNoteIhData=HydrographicNoteIhLocalServiceUtil.createHydrographicNoteIh(CounterLocalServiceUtil.increment());
		}
		hydrographicNoteIhData.setUserName(themeDisplay.getUser().getFullName());
		hydrographicNoteIhData.setDate(date);
		hydrographicNoteIhData.setRefNumber(refNumber);
		hydrographicNoteIhData.setNameOfShip(nameOfShip);
		hydrographicNoteIhData.setAddress(address);
		hydrographicNoteIhData.setTelFaxEmailAddress(telFaxEmailAddress);
		hydrographicNoteIhData.setObservationDataAndTime(observationDataAndTime);
		hydrographicNoteIhData.setObjectOfChangesObserved(objectOfChangesObserved);
		hydrographicNoteIhData.setGeographicalPositionLatitude(geographicalPositionLatitude);
		hydrographicNoteIhData.setGeographicalPositionLongitude(geographicalPositionLongitude);
		hydrographicNoteIhData.setPositionMethod(positionMethod);
		hydrographicNoteIhData.setDatumUsed(datumUsed);
		hydrographicNoteIhData.setChartsAffected(chartsAffected);
		hydrographicNoteIhData.setEncsAffected(encsAffected);
		hydrographicNoteIhData.setLatestEditionOfIndian(latestEditionOfIndian);
		hydrographicNoteIhData.setTracingPlotPhotograph(tracingPlotPhotograph);
		hydrographicNoteIhData.setLatestUpdateDiskHeld(latestUpdateDiskHeld);
		hydrographicNoteIhData.setPublicationAffectedEdition(publicationAffectedEdition);
		hydrographicNoteIhData.setPageNum(pageNum);
		hydrographicNoteIhData.setPublicationAffected(publicationAffected);
		hydrographicNoteIhData.setDetailsOfDocuments(detailsOfDocuments);
		hydrographicNoteIhData.setDetails(details);
		hydrographicNoteIhData.setLimitationsReporting(limitationsReporting);
		HydrographicNoteIhLocalServiceUtil.updateHydrographicNoteIh(hydrographicNoteIhData);
		jsonOBJ.put("primaryKey", hydrographicNoteIhData.getHydrographicNoteIhId());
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