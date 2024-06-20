package com.nho.search.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.search.web.constants.SearchPortletKeys;
import com.nho.service.model.IntmMonthlyReport;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + SearchPortletKeys.SEARCH,

		"mvc.command.name=/show/year/searchResults/" }, service = MVCResourceCommand.class)
public class YearSearchResourceCommand implements MVCResourceCommand {
	Log _logger = LogFactoryUtil.getLog(INTSearchResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		String year = ParamUtil.getString(resourceRequest, "year");
		List<IntmMonthlyReport> intmMonthlyReports = null;
		try {
			intmMonthlyReports = IntmMonthlyReportLocalServiceUtil.getSearchResultsByYear(year);
			_logger.info("intmMonthlyReports********" + intmMonthlyReports);
		} catch (Exception e) {
			_logger.info("error for getting list by year ****" + e.getMessage());
		}
		ArrayList<String> gettingValues = new ArrayList<String>();
		if (intmMonthlyReports != null) {
			for (IntmMonthlyReport data : intmMonthlyReports) {
				String edition = data.getEdition();
				String yearInIntmMonthlyData = data.getYear();
				String pdfFileEntry = data.getFileEntryId();
				gettingValues.add(edition);
				gettingValues.add(yearInIntmMonthlyData);
				gettingValues.add(pdfFileEntry);
			}
			_logger.info("gettingValues*****" + gettingValues);
		} else {
			_logger.info("intmMonthlyReports is null");
		}
		resourceRequest.setAttribute("gettingValues", gettingValues);
		try {
			resourceRequest.getPortletContext().getRequestDispatcher("/searchByYears.jsp").include(resourceRequest,
					resourceResponse);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}
}
