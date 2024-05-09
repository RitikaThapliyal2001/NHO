package com.nho.indiawins.navarea.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.service.IndiaWinsNavareaLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

		"mvc.command.name=/india/wins/nav/area/data" }, service = MVCResourceCommand.class)
public class IndiaWinsNavareaResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IndiaWinsNavareaResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("IndiaWins NavArea Resource Command Startred");
		String feature = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "feature"));
		String typeOfNavArea = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "typeOfNavArea"));
		String dateOfCreation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dateOfCreation"));
		String dtg = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dtg"));
		String identifier = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "identifier"));
		String generalArea = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "generalArea"));
		String latitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitude"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String place = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "place"));
		String charts = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "charts"));
		String saveAsNavtex = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "saveAsNavtex"));
		String message = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "message"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));

		IndiaWinsNavarea navAreaData = null;
		try {
			navAreaData = IndiaWinsNavareaLocalServiceUtil.createIndiaWinsNavarea(CounterLocalServiceUtil.increment());
		} catch (Exception e) {
		}
		navAreaData.setFeature(feature);
		navAreaData.setNavAreaType(typeOfNavArea);
		try {
			if (Validator.isNotNull(dateOfCreation)) {
				navAreaData.setDateOfCreation(new SimpleDateFormat("yyyy-MM-dd").parse(dateOfCreation));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		navAreaData.setDtg(dtg);
		navAreaData.setIdentifier(identifier);
		navAreaData.setGeneralArea(generalArea);
		navAreaData.setLatitude(latitude);
		navAreaData.setLatitudeMinute(latitudeMinute);
		navAreaData.setLongitude(longitude);
		navAreaData.setLongitudeMinute(longitudeMinute);
		navAreaData.setPlace(place);
		navAreaData.setCharts(charts);
		navAreaData.setSaveAsNavtex(saveAsNavtex);
		navAreaData.setMessage(message);
		navAreaData.setStatus(status);
		IndiaWinsNavareaLocalServiceUtil.updateIndiaWinsNavarea(navAreaData);
		_log.info("IndiaWins NavArea Resource Command ended with the updated values");
		return false;
	}
}