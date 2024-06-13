package com.nho.chart.data.web.portlet;

import com.google.zxing.WriterException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.nho.chart.data.web.constants.ChartDataPortletKeys;
import com.nho.chart.data.web.qr.generator.QRCodeGenerator;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component(immediate = true, property = { "javax.portlet.name=" + ChartDataPortletKeys.CHARTDATA,

        "mvc.command.name=/show/chart/QR/" }, service = MVCResourceCommand.class)
public class ChartQRCodeResourceCommand implements MVCResourceCommand {
    @Override
    public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException {

        String chartId = ParamUtil.getString(resourceRequest,"ocChartId");
        String qrText = PortalUtil.getPortalURL(resourceRequest)+"/chart-details/?chartId="+chartId;
        int width = 250;
        int height = 250;

        try {
            byte[] qrCodeImage = QRCodeGenerator.generateQRCodeImage(qrText, width, height);

            HttpServletResponse response = PortalUtil.getHttpServletResponse(resourceResponse);
            response.setContentType("image/png");
            response.setContentLength(qrCodeImage.length);

            ServletOutputStream outputStream = response.getOutputStream();
            outputStream.write(qrCodeImage);
            outputStream.flush();
            outputStream.close();
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
