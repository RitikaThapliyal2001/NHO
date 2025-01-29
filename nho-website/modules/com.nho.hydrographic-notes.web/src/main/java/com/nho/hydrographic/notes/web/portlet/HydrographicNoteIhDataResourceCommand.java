package com.nho.hydrographic.notes.web.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,

"mvc.command.name=/hydrographic/Note/Ih/Data" }, service = MVCResourceCommand.class)
public class HydrographicNoteIhDataResourceCommand implements MVCResourceCommand {
	private static Log _log=LogFactoryUtil.getLog(HydrographicNoteIhDataResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("started HydrographicNoteIhDataResourceCommand--------------------------");
		
		String date = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "date"));
		String refNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "refNumber"));
		String address = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "address"));
		String TelFaxEmailAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "TelFaxEmailAddress"));
		String observationDataAndTime = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "observationDataAndTime"));
		String objectOfChangesObserved = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "objectOfChangesObserved"));
		String geographicalPositionLatitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "geographicalPositionLatitude"));
		String geographicalPositionLongitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "geographicalPositionLongitude"));
		String positionMethod = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "positionMethod"));
		String datumUsed = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "datumUsed"));
		String ChartsAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "ChartsAffected"));
		String encsAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "encsAffected"));
		String latestEditionOfIndian = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latestEditionOfIndian"));
		String tracingPlotPhotograph = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "tracingPlotPhotograph"));
		String latestUpdateDiskHeld = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latestUpdateDiskHeld"));
		String publicationAffectedEdition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publicationAffectedEdition"));
		String pageNum = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "pageNum"));
		String publicationAffected = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "publicationAffected"));
		String detailsOfDocuments = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "detailsOfDocuments"));
		String details = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "details"));
		String limitationsReporting = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "limitationsReporting"));
		
		_log.info("date----------------------------"+date);
		_log.info("refNumber----------------------------"+refNumber);
		_log.info("objectOfChangesObserved----------------------------"+objectOfChangesObserved);
		_log.info("publicationAffected----------------------------"+publicationAffected);
		_log.info("publicationAffectedEdition------------------positionMethod---------"+date);
		_log.info("positionMethod----------------------------"+date);
		_log.info("datumUsed----------------------------"+datumUsed);
		
		
		
		
		
		
		
		return false;
	}

}
