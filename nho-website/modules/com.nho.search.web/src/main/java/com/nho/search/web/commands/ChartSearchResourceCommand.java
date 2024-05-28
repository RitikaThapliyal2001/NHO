package com.nho.search.web.commands;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.search.web.constants.SearchPortletKeys;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

@Component(immediate = true, property = { "javax.portlet.name=" + SearchPortletKeys.SEARCH,

        "mvc.command.name=/show/searchResults/" }, service = MVCResourceCommand.class)
public class ChartSearchResourceCommand implements MVCResourceCommand{
    Log _logger = LogFactoryUtil.getLog(ChartSearchResourceCommand.class);
    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException {
        try {
            String chartType = ParamUtil.getString(resourceRequest,"searchType");

            resourceRequest.getPortletContext().getRequestDispatcher("/addOCCharts.jsp").include(resourceRequest, resourceResponse);
        }catch(Exception e){
            _logger.info(e.getMessage());
        }
        return false;
    }

}
