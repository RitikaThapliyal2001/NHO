package com.nho.indiawins.navtex.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;
import com.nho.service.model.IndiaWinsNavtexAdd;
import com.nho.service.service.IndiaWinsNavtexAddLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,

		"mvc.command.name=/india/wins/nav/tex/data/of/mul/field" }, service = MVCResourceCommand.class)
public class IndiaWinsNavTexDataofMultipleFieldResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IndiaWinsNavTexDataofMultipleFieldResourceCommand.class.getName());

	static String concatStr = "";

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		StringBuilder sb = new StringBuilder();
		String str = "";
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		_log.info("IndiaWins NavTex multiple data of Resource Command Startred");
		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String valueOfData = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "valueOfData"));
		String latitudeAndLatitudeMinute = latitute + "," + latitudeMinute;
		String longitudeAndlongitudeMinute = longitude + "," + longitudeMinute;
		String[] dataOfAddedFields = valueOfData.split(",");
		IndiaWinsNavtexAdd navTexDataOfMultiple = null;
		int i = 1;
		for (String string : dataOfAddedFields) {
			try {
				if (i == 1) {
					navTexDataOfMultiple = IndiaWinsNavtexAddLocalServiceUtil
							.createIndiaWinsNavtexAdd(CounterLocalServiceUtil.increment());
					str = StringPool.BLANK;
				}
			} catch (Exception e) {
			}

			str += string;
			str += ",";
			navTexDataOfMultiple.setLatitude(latitute);
			navTexDataOfMultiple.setLatitudeMinute(latitudeMinute);
			navTexDataOfMultiple.setLatitudeAndLatitudeMin(latitudeAndLatitudeMinute);
			navTexDataOfMultiple.setLongitude(longitude);
			navTexDataOfMultiple.setLongitudeMinute(longitudeMinute);
			navTexDataOfMultiple.setLongitudeAndLongitudeMinute(
					latitudeAndLatitudeMinute + "," + longitudeAndlongitudeMinute + "," + str);
			if (i == dataOfAddedFields.length) {
				/**/
				IndiaWinsNavtexAddLocalServiceUtil.updateIndiaWinsNavtexAdd(navTexDataOfMultiple);
			}
			i++;

		}
		JSONObject latData = JSONFactoryUtil.createJSONObject();
		JSONObject longData = JSONFactoryUtil.createJSONObject();
		JSONArray locDataArray = JSONFactoryUtil.createJSONArray();
		System.out.println("locDataArray====" + navTexDataOfMultiple.getLongitudeAndLongitudeMinute());
		String[] longitudeAndLongitudeMinute2 = navTexDataOfMultiple.getLongitudeAndLongitudeMinute().split(",");
		int locDataCounter = 1;
		String latLOcData = "";
		String longLOcData = "";
		JSONArray locDataArray2 = JSONFactoryUtil.createJSONArray();
		for (String string : longitudeAndLongitudeMinute2) {
			latLOcData += string;
			latLOcData += ",";
			String keyId = "";
			if (locDataCounter == 2 || locDataCounter == 6 || locDataCounter == 10 || locDataCounter == 14
					|| locDataCounter == 18) {
				keyId = "lat";

				latData.put(keyId, latLOcData);
				locDataArray.put(latData);
				latLOcData = StringPool.BLANK;
				latData = JSONFactoryUtil.createJSONObject();

			} else if (locDataCounter == 4 || locDataCounter == 8 || locDataCounter == 12 || locDataCounter == 16
					|| locDataCounter == 20) {
				keyId = "long";
				latData.put(keyId, latLOcData);
				locDataArray.put(latData);
				latLOcData = StringPool.BLANK;
				latData = JSONFactoryUtil.createJSONObject();

			}
			locDataCounter++;
		}
		_log.info("JSON ARRAY--" + locDataArray.toString());
//		navTexDataOfMultiple.setCounter(locDataArray.toString());
//		IndiaWinsNavtexAddLocalServiceUtil.updateIndiaWinsNavtexAdd(navTexDataOfMultiple);
		_log.info("IndiaWins NavTex multiple data of Resource Command ended with the updated values");
		return false;
	}
}