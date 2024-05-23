package com.nho.chart.data.web.commands;

import com.ctc.wstx.sw.EncodingXmlWriter;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.chart.data.web.constants.ChartDataPortletKeys;
import com.nho.service.service.OcChartLocalServiceUtil;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import java.rmi.server.ExportException;

@Component(immediate = true, property = { "javax.portlet.name=" + ChartDataPortletKeys.CHARTDATA,

        "mvc.command.name=/add/ocChart" }, service = MVCResourceCommand.class)
public class AddOcChartsResourceCommand implements MVCResourceCommand{
    Log _logger = LogFactoryUtil.getLog(AddOcChartsResourceCommand.class);
    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException {
       try {
           resourceRequest.getPortletContext().getRequestDispatcher("/addOCCharts.jsp").include(resourceRequest, resourceResponse);
       }catch(Exception e){
           _logger.info(e.getMessage());
       }
        return false;
    }
}

