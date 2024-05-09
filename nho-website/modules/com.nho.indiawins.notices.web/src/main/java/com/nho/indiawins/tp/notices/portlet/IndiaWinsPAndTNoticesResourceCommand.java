package com.nho.indiawins.tp.notices.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;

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
		String feature = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "feature"));
		String noticeType = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "noticeType"));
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

		IndiaWinsTAndPNotices noticeData = null;
		try {
			noticeData = IndiaWinsTAndPNoticesLocalServiceUtil
					.createIndiaWinsTAndPNotices(CounterLocalServiceUtil.increment());
		} catch (Exception e) {
		}
		noticeData.setFeature(feature);
		noticeData.setTypeOfTAndPNotice(noticeType);
		try {
			if (Validator.isNotNull(dateOfCreation)) {
				noticeData.setDateOfCreation(new SimpleDateFormat("yyyy-MM-dd").parse(dateOfCreation));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		noticeData.setDtg(dtg);
		noticeData.setIdentifier(identifier);
		noticeData.setGeneralArea(generalArea);
		noticeData.setLatitude(latitute);
		noticeData.setLatitudeMinute(latitudeMinute);
		noticeData.setLongitude(longitude);
		noticeData.setLongitudeMinute(longitudeMinute);
		noticeData.setPlace(place);
		noticeData.setCharts(charts);
		noticeData.setSaveAsNavtex(saveAsNavtex);
		noticeData.setMessage(message);
		noticeData.setStatus(status);
		IndiaWinsTAndPNoticesLocalServiceUtil.updateIndiaWinsTAndPNotices(noticeData);
		_log.info("IndiaWinsPAndTNotices Resource Command ended with the updated values");
		return false;
	}
}