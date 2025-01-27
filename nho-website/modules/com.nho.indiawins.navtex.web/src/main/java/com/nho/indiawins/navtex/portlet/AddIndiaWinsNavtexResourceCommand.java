package com.nho.indiawins.navtex.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navtex.constants.IndiaWinsNavtexPortletKeys;
import com.nho.service.model.IndiaWinsNavtexAdd;
import com.nho.service.service.IndiaWinsNavtexAddLocalServiceUtil;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavtexPortletKeys.INDIAWINSNAVTEX,
		"mvc.command.name=/add/indiawins/navtex/data" }, service = MVCResourceCommand.class)
public class AddIndiaWinsNavtexResourceCommand implements MVCResourceCommand {

	private static Log _log = LogFactoryUtil.getLog(AddIndiaWinsNavtexResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {

		_log.info("IndiaWins NavTex add Resource Command Started");

		String latitute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitute"));
		String latitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitudeMinute"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String longitudeMinute = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitudeMinute"));
		String indiawinsCounter = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "indiawinsCounter"));
		long addIndiaWinsNavtexId = ParamUtil.getLong(resourceRequest, "addIndiaWinsNavtexId");
		long primaryKeyOfIndiaWinsNavTexData = ParamUtil.getLong(resourceRequest, "primaryKey");
		String applicationType = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "applicationType"));
		// Convert the string counter value to long
		long DeleteCounter = Long.parseLong(indiawinsCounter);
		IndiaWinsNavtexAdd addIndiaWinsData = null;

		if (DeleteCounter==1){
			try {
				// Call the method to remove all records created by this unique ID
				IndiaWinsNavtexAddLocalServiceUtil.removeAllByIndiaWinsNavtexId(primaryKeyOfIndiaWinsNavTexData);
				_log.info("Successfully deleted all records created by indiaWinsNavtexId: " + primaryKeyOfIndiaWinsNavTexData);
			} catch (Exception e) {
				_log.error("Error deleting records with indiaWinsNavtexId: " + addIndiaWinsNavtexId, e);
			}
		}

		// If the data is null
		if (addIndiaWinsData == null) {
			addIndiaWinsData = IndiaWinsNavtexAddLocalServiceUtil.createIndiaWinsNavtexAdd(CounterLocalServiceUtil.increment());
		}
		// Set the new data
		addIndiaWinsData.setLatitude(latitute);
		addIndiaWinsData.setLatitudeMinute(latitudeMinute);
		addIndiaWinsData.setLongitude(longitude);
		addIndiaWinsData.setLongitudeMinute(longitudeMinute);
		addIndiaWinsData.setCounter(indiawinsCounter);
		addIndiaWinsData.setIndiaWinsNavtexId(primaryKeyOfIndiaWinsNavTexData);

		// Update or add the new data
		IndiaWinsNavtexAddLocalServiceUtil.updateIndiaWinsNavtexAdd(addIndiaWinsData);
		_log.info("IndiaWins NavTex add Resource Command ended with the updated values");
		return false;
	}
}