package com.nho.indiawins.navarea.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.model.IndiawinsNavareaAdd;
import com.nho.service.service.IndiawinsNavareaAddLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

		"mvc.command.name=/add/indiawins/navarea/data" }, service = MVCResourceCommand.class)
public class AddIndiaWinsNavareaResourceCommand implements MVCResourceCommand {

	private static Log _log = LogFactoryUtil.getLog(AddIndiaWinsNavareaResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("IndiaWins Navarea add Resource Command Started");

		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String indiawinsCounter = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "indiawinsCounter"));
		long primaryKeyOfIndiaWinsNavareaData = ParamUtil.getLong(resourceRequest, "primaryKey");
		long DeleteCounter = Long.parseLong(indiawinsCounter);
		// Attempt to delete records if the DeleteCounter is 1
		if (DeleteCounter == 1) {
			try {
				// Call the method to remove all records created by this unique ID
			IndiawinsNavareaAddLocalServiceUtil.removeAllByIndiaWinsNavareaId(primaryKeyOfIndiaWinsNavareaData);
				_log.info("Successfully deleted all records created by indiaWinsNavareaId: "+ primaryKeyOfIndiaWinsNavareaData);
			} catch (Exception e) {
				_log.error("Error deleting records for indiaWinsNavareaId: " + primaryKeyOfIndiaWinsNavareaData, e);
			}
		}
		IndiawinsNavareaAdd addIndiaWinsData = null;
		if (Validator.isNull(addIndiaWinsData)) {
			addIndiaWinsData = IndiawinsNavareaAddLocalServiceUtil.createIndiawinsNavareaAdd(CounterLocalServiceUtil.increment());
		}
		addIndiaWinsData.setLatitude(latitute);
		addIndiaWinsData.setLatitudeMinute(latitudeMinute);
		addIndiaWinsData.setLongitude(longitude);
		addIndiaWinsData.setLongitudeMinute(longitudeMinute);
		addIndiaWinsData.setCounter(indiawinsCounter);
		addIndiaWinsData.setIndiaWinsNavareaId(primaryKeyOfIndiaWinsNavareaData);
		IndiawinsNavareaAddLocalServiceUtil.updateIndiawinsNavareaAdd(addIndiaWinsData);
		_log.info("IndiaWins Navarea add Resource Command ended with the updated values");
		return false;
	}
}