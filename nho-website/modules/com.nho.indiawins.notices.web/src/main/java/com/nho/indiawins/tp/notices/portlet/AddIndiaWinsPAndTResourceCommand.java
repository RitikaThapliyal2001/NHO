package com.nho.indiawins.tp.notices.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.indiawins.tp.notices.constants.IndiaWinsTPNoticesPortletKeys;
import com.nho.service.model.IndiaWinsTAndPNoticeAdd;
import com.nho.service.service.IndiaWinsTAndPNoticeAddLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsTPNoticesPortletKeys.INDIAWINSTPNOTICES,

"mvc.command.name=/add/p/and/t/data" }, service = MVCResourceCommand.class)
public class AddIndiaWinsPAndTResourceCommand implements MVCResourceCommand {

	private static Log _log = LogFactoryUtil.getLog(AddIndiaWinsPAndTResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("IndiaWins TANdP add Resource Command Started");

		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String indiawinsCounter = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "indiawinsCounter"));
		long primaryKeyOfIndiaWinsPAndTData = ParamUtil.getLong(resourceRequest, "primaryKey");
		long DeleteCounter = Long.parseLong(indiawinsCounter);
		// Attempt to delete records if the DeleteCounter is 1
		if (DeleteCounter == 1) {
			try {
				// Call the method to remove all records created by this unique ID
				IndiaWinsTAndPNoticeAddLocalServiceUtil.removeAllByIndiaWinsTAndPNoticeAddId(primaryKeyOfIndiaWinsPAndTData);
				_log.info("Successfully deleted all records created by indiaWinsNavareaId: "+ primaryKeyOfIndiaWinsPAndTData);
			} catch (Exception e) {
				_log.error("Error deleting records for indiaWinsNavareaId: " + primaryKeyOfIndiaWinsPAndTData, e);
			}
		}
		IndiaWinsTAndPNoticeAdd addPAndTData = null;
		if (Validator.isNull(addPAndTData)) {
			addPAndTData = IndiaWinsTAndPNoticeAddLocalServiceUtil.createIndiaWinsTAndPNoticeAdd(CounterLocalServiceUtil.increment());
		}
		addPAndTData.setLatitude(latitute);
		addPAndTData.setLatitudeMinute(latitudeMinute);
		addPAndTData.setLongitude(longitude);
		addPAndTData.setLongitudeMinute(longitudeMinute);
		addPAndTData.setCounter(indiawinsCounter);
		addPAndTData.setIndiaWinsTAndPNoticesId(primaryKeyOfIndiaWinsPAndTData);
		IndiaWinsTAndPNoticeAddLocalServiceUtil.updateIndiaWinsTAndPNoticeAdd(addPAndTData);
		_log.info("IndiaWins TANdP add Resource Command ended with the updated values");
		return false;
	}
}