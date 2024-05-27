package com.nho.enc.data.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.nho.enc.data.web.constants.EncDataWorkflowConstants;
import com.nho.enc.data.web.constants.EncsDataPortletKeys;
import com.nho.service.model.OcEnc;
import com.nho.service.service.OcEncLocalServiceUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + EncsDataPortletKeys.ENCSDATA,

		"mvc.command.name=/enc/data/url" }, service = MVCResourceCommand.class)
public class EncDataResourceCommad implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(EncDataResourceCommad.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("inside Enc Resource Command Startred");
		String encNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "encNum"));
		String chartNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartNum"));
		String name = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "name"));
		String scale = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "scale"));
		String dpub = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dpub"));
		String category = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "category"));
		String enc = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "enc"));
		String latFrom = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latFrom"));
		String longFrom = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longFrom"));
		String latTo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latTo"));
		String longTo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longTo"));
		long ocEncId=ParamUtil.getLong(resourceRequest, "ocEncId");

		OcEnc encData = null;
		if(encData==null) {
		encData = OcEncLocalServiceUtil.createOcEnc(CounterLocalServiceUtil.increment());
		}
		try {
			encData=OcEncLocalServiceUtil.getOcEnc(ocEncId);
		} catch (Exception e) {
		}
		encData.setEncNum(encNum);
		encData.setChartNum(chartNum);
		encData.setName(name);
		encData.setScale(scale);
		try {
			if(Validator.isNotNull(dpub)) {
			encData.setDpub(new SimpleDateFormat("yyyy-MM-dd").parse(dpub));
			}
		} catch (ParseException e) {
		}
		encData.setCategory(category);
		encData.setEnc(enc);
		encData.setLatFrom(latFrom);
		encData.setLongFrom(longFrom);
		encData.setLatTo(latTo);
		encData.setLongTo(longTo);
//		encData.setStatus(EncDataWorkflowConstants.SUBMITTED_Label);
		OcEncLocalServiceUtil.updateOcEnc(encData);
		_log.info("Enc Resource Command ended with the updated values");
		return false;
	}

}
