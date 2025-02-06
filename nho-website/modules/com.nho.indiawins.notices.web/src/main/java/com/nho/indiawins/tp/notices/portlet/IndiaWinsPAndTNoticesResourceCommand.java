package com.nho.indiawins.tp.notices.portlet;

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
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsTPNoticesPortletKeys.INDIAWINSTPNOTICES,

		"mvc.command.name=/india/wins/t/and/p/notices/data" }, service = MVCResourceCommand.class)
public class IndiaWinsPAndTNoticesResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IndiaWinsPAndTNoticesResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("inside IndiaWinsPAndTNotices  Resource Command Startred");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		String feature = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "feature"));
		String radius = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "radius"));
		String dateOfCreation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dateOfCreation"));
		String source = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "source"));
		String identifier = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "identifier"));
		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String place = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "place"));
		String charts = ParamUtil.getString(resourceRequest, "charts");
		String notice = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "notice"));
		String status = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "status"));
		String message = ParamUtil.getString(resourceRequest, "message");
		String valueOfData = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "valueOfData"));
		long indiaWinsTAndPNoticesId=ParamUtil.getLong(resourceRequest, "indiaWinsTAndPNoticesId");
		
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
		
		IndiaWinsTAndPNotices noticeData = null;
		try {
			noticeData = IndiaWinsTAndPNoticesLocalServiceUtil
					.getIndiaWinsTAndPNotices(indiaWinsTAndPNoticesId);
		} catch (Exception e) {
		}
		if(noticeData==null) {
			noticeData = IndiaWinsTAndPNoticesLocalServiceUtil
					.createIndiaWinsTAndPNotices(CounterLocalServiceUtil.increment());
		}
		noticeData.setFeature(feature);
		noticeData.setRadius(radius);
		try {
			if (Validator.isNotNull(dateOfCreation)) {
				noticeData.setDateOfCreation(new SimpleDateFormat("yyyy-MM-dd").parse(dateOfCreation));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		noticeData.setSource(source);
		noticeData.setIdentifier(identifier);
		noticeData.setLatitude(latitute);
		noticeData.setLatitudeMinute(latitudeMinute);
		noticeData.setLongitude(longitude);
		noticeData.setLongitudeMinute(longitudeMinute);
		noticeData.setPlace(place);
		noticeData.setCharts(charts);
		noticeData.setNotice(notice);
		noticeData.setStatusOfTAndPNotice(status);
		noticeData.setMessage(message);
		noticeData.setCoordinates(jsoArray.toString());
		IndiaWinsTAndPNoticesLocalServiceUtil.updateIndiaWinsTAndPNotices(noticeData);
		jsonOBJ.put("primaryKey", noticeData.getIndiaWinsTAndPNoticesId());
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
		}
		_log.info("IndiaWinsPAndTNotices Resource Command ended with the updated values");
		return false;
	}
}