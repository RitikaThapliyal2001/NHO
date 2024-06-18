package com.nho.login.web;

import com.liferay.captcha.util.CaptchaUtil;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import org.osgi.service.component.annotations.Component;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component(
        immediate = true,
        property = {
                "osgi.http.whiteboard.servlet.name=/",
                "osgi.http.whiteboard.servlet.pattern=/captcha-servlet/*"
        },
        service = HttpServlet.class
)
public class CaptchaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setHeader(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate");
        response.setHeader(HttpHeaders.PRAGMA, "no-cache");
        response.setDateHeader(HttpHeaders.EXPIRES, 0);

        response.setContentType("image/jpeg");

        ServletOutputStream outputStream = response.getOutputStream();
        try {
            CaptchaUtil.serveImage(request, response);
        } finally {
            outputStream.close();
        }
    }
}
