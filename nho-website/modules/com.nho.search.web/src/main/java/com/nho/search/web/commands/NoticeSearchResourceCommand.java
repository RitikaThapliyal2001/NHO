package com.nho.search.web.commands;
import com.fasterxml.jackson.databind.deser.impl.CreatorCandidate;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.search.web.constants.SearchPortletKeys;
import com.nho.service.service.IntmSingleNoticeLocalServiceUtil;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

@Component(immediate = true, property = { "javax.portlet.name=" + SearchPortletKeys.SEARCH,

        "mvc.command.name=/show/noticeYear/searchResults/" }, service = MVCResourceCommand.class)
public class NoticeSearchResourceCommand implements MVCResourceCommand{
    Log _logger = LogFactoryUtil.getLog(ChartSearchResourceCommand.class);
    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException {
        try {
            String noticeNumber = ParamUtil.getString(resourceRequest,"noticeNumber");
            String bi_year = ParamUtil.getString(resourceRequest,"bi_year");
            JSONArray jsonArray = IntmSingleNoticeLocalServiceUtil.getSearchResultsByNoticeAndYear(noticeNumber,bi_year);
            _logger.info("Search Results =========="+jsonArray.toString());
            resourceRequest.setAttribute("searchResults",jsonArray.toString());
            resourceRequest.getPortletContext().getRequestDispatcher("/searchByINT.jsp").include(resourceRequest, resourceResponse);
        }catch(Exception e){
            _logger.info(e.getMessage());
        }
        return false;
    }

}