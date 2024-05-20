package com.nho.indiawins.navtex.portlet;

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
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexWorkflowConstants;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.service.IndiaWinsNavtexLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,

		"mvc.command.name=/india/wins/nav/tex/data" }, service = MVCResourceCommand.class)
public class IndiaWinsNavtexResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IndiaWinsNavtexResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("IndiaWins NavTex Resource Command Startred");
		String feature = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "feature"));
		String navtexType = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "navtexType"));
		String dateOfCreation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dateOfCreation"));
		String dtg = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dtg"));
		String identifier = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "identifier"));
		String generalArea = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "generalArea"));
		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String place = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "place"));
		String charts = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "charts"));
		String saveAsNavtex = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "saveAsNavtex"));
		String message = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "message"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		String radius = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "radius"));
		String valueOfData = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "valueOfData"));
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

		IndiaWinsNavtex navTexData = null;
		try {
			navTexData = IndiaWinsNavtexLocalServiceUtil.createIndiaWinsNavtex(CounterLocalServiceUtil.increment());
		} catch (Exception e) {
			e.printStackTrace();
		}
		navTexData.setFeature(feature);
		navTexData.setTypeOfNavTex(navtexType);
		try {
			if (Validator.isNotNull(dateOfCreation)) {
				navTexData.setDateOfCreation(new SimpleDateFormat("yyyy-MM-dd").parse(dateOfCreation));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		navTexData.setDtg(dtg);
		navTexData.setIdentifier(identifier);
		navTexData.setGeneralArea(generalArea);
		navTexData.setLatitude(latitute);
		navTexData.setLatitudeMinute(latitudeMinute);
		navTexData.setLongitude(longitude);
		navTexData.setLongitudeMinute(longitudeMinute);
		navTexData.setPlace(place);
		navTexData.setCharts(charts);
		navTexData.setSaveAsNavtex(saveAsNavtex);
		navTexData.setMessage(message);
		navTexData.setStatusofNavtex(status);
		navTexData.setRadius(radius);
		navTexData.setCoordinates(jsoArray.toString());
//		navTexData.setStatus(IndiaWinsNavtexWorkflowConstants.SUBMITTED_Label);
		IndiaWinsNavtexLocalServiceUtil.updateIndiaWinsNavtex(navTexData);
		_log.info("IndiaWins NavTex Resource Command ended with the updated values");
		return false;
	}
}