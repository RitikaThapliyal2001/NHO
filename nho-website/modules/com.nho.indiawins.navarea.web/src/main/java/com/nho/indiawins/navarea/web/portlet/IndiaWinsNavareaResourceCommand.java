package com.nho.indiawins.navarea.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.service.IndiaWinsNavareaLocalServiceUtil;
import com.nho.service.service.IndiaWinsNavtexLocalServiceUtil;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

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
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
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
		String charts = ParamUtil.getString(resourceRequest, "charts");
		String saveAsNavtex = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "saveAsNavtex"));
		String message = ParamUtil.getString(resourceRequest, "message");
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		String radius = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "radius"));
		String valueOfData = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "valueOfData"));
		long indiaWinsNavareaId=ParamUtil.getLong(resourceRequest, "indiaWinsNavareaId");
		String[] dataOfAddedFields = valueOfData.split(",");
		double[] doubles = new double[dataOfAddedFields.length];
		JSONArray jsoArray = new JSONFactoryUtil().createJSONArray();
		for (int i = 0; i < dataOfAddedFields.length; i++) {
			doubles[i] = Double.parseDouble(dataOfAddedFields[i]);
		}

		List<double[]> pairs = new ArrayList<>();

		for (int i = 0; i < doubles.length; i += 2) {
			if (i + 1 < doubles.length) {
				double[] pair = { doubles[i], doubles[i + 1] };
				pairs.add(pair);
			} else {
				// Handle the case when the array length is odd
				double[] single = { doubles[i] };
				pairs.add(single);
				;
			}
		}
		int con = 1;
		JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
		for (double[] pair : pairs) {
			if (con % 2 != 0) {
				jsonObject.put("lat", (pair[0] + ", " + (pair.length > 1 ? pair[1] : "null")));
			} else {
				jsonObject.put("long", (pair[0] + ", " + (pair.length > 1 ? pair[1] : "null")));
				jsoArray.put(jsonObject);
				jsonObject = JSONFactoryUtil.createJSONObject();
			}

			con++;
		}
		System.out.println("Json Array----" + jsoArray);
		IndiaWinsNavarea navAreaData = null;
		try {
			navAreaData = IndiaWinsNavareaLocalServiceUtil.getIndiaWinsNavarea(indiaWinsNavareaId);
		} catch (Exception e) {
		}
		if(Validator.isNull(navAreaData)){
			navAreaData = IndiaWinsNavareaLocalServiceUtil.createIndiaWinsNavarea(CounterLocalServiceUtil.increment());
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
//		when user click on saveAsNavtex in Ui then the navarea form shouuld be save in navtex also
		if(saveAsNavtex.equals("checked")) {
			_log.info("when saveAsNavtex is selected");
			IndiaWinsNavtex navtexData=null;
			try {
				navtexData = IndiaWinsNavtexLocalServiceUtil.createIndiaWinsNavtex(CounterLocalServiceUtil.increment());
				navtexData.setFeature(feature);
				navtexData.setRadius(radius);
				navtexData.setTypeOfNavTex(typeOfNavArea);
				try {
				if(Validator.isNotNull(dateOfCreation)) {
				navtexData.setDateOfCreation(new SimpleDateFormat("yyyy-MM-dd").parse(dateOfCreation));
				}
				} catch (ParseException e) {
					e.printStackTrace();
				}
				navtexData.setDtg(dtg);
				navtexData.setIdentifier(identifier);
				navtexData.setGeneralArea(generalArea);
				navtexData.setLatitude(latitude);
				navtexData.setLatitudeMinute(latitudeMinute);
				navtexData.setLongitude(longitude);
				navtexData.setLongitudeMinute(longitudeMinute);
				navtexData.setPlace(place);
				navtexData.setCharts(charts);
				navtexData.setMessage(message);
				navtexData.setStatusofNavtex("Inactive");
				navtexData.setCoordinates(jsoArray.toString());
				IndiaWinsNavtexLocalServiceUtil.updateIndiaWinsNavtex(navtexData);
			} catch (Exception e) {
			}	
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
		navAreaData.setStatusOfNavarea(status);
		navAreaData.setRadius(radius);
		navAreaData.setCoordinates(jsoArray.toString());
		IndiaWinsNavareaLocalServiceUtil.updateIndiaWinsNavarea(navAreaData);
		jsonOBJ.put("primaryKey", navAreaData.getIndiaWinsNavareaId());
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
		}
		_log.info("IndiaWins NavArea Resource Command ended with the updated values");
		return false;
	}
}