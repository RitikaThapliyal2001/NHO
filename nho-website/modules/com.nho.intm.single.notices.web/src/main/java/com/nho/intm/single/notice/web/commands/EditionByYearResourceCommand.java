package com.nho.intm.single.notice.web.commands;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.nho.intm.single.notices.web.constants.IntmSingleNoticesPortletKeys;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import java.io.IOException;
import java.util.List;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmSingleNoticesPortletKeys.INTMSINGLENOTICES,

        "mvc.command.name=/edition/year" }, service = MVCResourceCommand.class)
public class EditionByYearResourceCommand implements MVCResourceCommand{
    Log _log = LogFactoryUtil.getLog(EditionByYearResourceCommand.class);
    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException {
        JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
        String year = ParamUtil.getString(resourceRequest,"yearSel");
        JSONArray editionsArr = JSONFactoryUtil.getJSONFactory()
                .createJSONArray();
        List<String> editions = IntmMonthlyReportLocalServiceUtil.getEditionsByYear(year);
        for(String edition : editions){
            editionsArr.put(edition + ":" + edition);
        }
        jsonFeed.put("edition", editionsArr);
        _log.info(editionsArr.toString());
        resourceResponse.setContentType("application/json");
        try {
            resourceResponse.getWriter().write(jsonFeed.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
}
