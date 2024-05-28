package com.nho.indiawins.navarea.data.web.commands;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.indiawins.navarea.web.constants.IndiaWinsNavAreaPortletKeys;
import com.nho.service.service.INTMChartsLocalServiceUtil;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import java.util.List;

@Component(immediate = true, property = { "javax.portlet.name=" + IndiaWinsNavAreaPortletKeys.INDIAWINSNAVAREA,

        "mvc.command.name=/edition/year" }, service = MVCResourceCommand.class)
public class EditionsByYearResourceCommand implements MVCResourceCommand {
    Log _logger = LogFactoryUtil.getLog(AddIndiawinsNavareaResourceCommand.class);

    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
            throws PortletException {
        try {
            try {
                JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();

                JSONArray regionNameCode = JSONFactoryUtil.getJSONFactory()
                        .createJSONArray();

                String year = ParamUtil.getString(resourceRequest, "yearSel");
                List<String> editions = IntmMonthlyReportLocalServiceUtil.getEditionsByYear( year);
                for (String edition : editions) {
                    regionNameCode.put(edition + ":" + edition);
                }
                jsonFeed.put("edition", regionNameCode);
                resourceResponse.setContentType("application/json");
                resourceResponse.getWriter().write(jsonFeed.toString());
            } catch (Exception e) {
                // _log.error(e);
            }
        } catch (Exception e) {
            _logger.info(e.getMessage());
        }
        return false;
    }
}