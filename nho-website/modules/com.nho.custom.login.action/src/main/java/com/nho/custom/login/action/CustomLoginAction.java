package com.nho.custom.login.action;


import com.liferay.captcha.util.CaptchaUtil;
import com.liferay.portal.kernel.captcha.CaptchaException;
import com.liferay.portal.kernel.exception.CompanyMaxUsersException;
import com.liferay.portal.kernel.exception.CookieNotSupportedException;
import com.liferay.portal.kernel.exception.NoSuchUserException;
import com.liferay.portal.kernel.exception.PasswordExpiredException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserLockoutException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.LiferayPortletRequest;
import com.liferay.portal.kernel.portlet.PortletURLFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.custom.login.constants.LoginPortletKeys;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletException;
import javax.portlet.PortletRequest;
import javax.portlet.PortletURL;
import javax.portlet.WindowState;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
		property = {
			"javax.portlet.name=" + LoginPortletKeys.LOGIN,
			"javax.portlet.name=" + LoginPortletKeys.FAST_LOGIN,
			"mvc.command.name=/login/login",
			"service.ranking:Integer=100"
		},
		service = MVCActionCommand.class
	)
public class CustomLoginAction extends BaseMVCActionCommand {
	
	@Override
	protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {
		// TODO Auto-generated method stub
		_log.info("Custom Login invoked.................................................................................");
		ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest
				.getAttribute(com.liferay.portal.kernel.util.WebKeys.THEME_DISPLAY);
		try {

			CaptchaUtil.check(actionRequest);
		}
		catch (CaptchaException captchaException) {
			throw new PortletException(captchaException);
		}
		try {
			
			String login = ParamUtil.getString(actionRequest, "login");
			User user = UserLocalServiceUtil.getUserByEmailAddress(themeDisplay.getCompanyId(),login);
					
			long id=user.getUserId();
			if (id != 0) {
				boolean doActionAfterLogin = true;
				if (doActionAfterLogin) {
					mvcActionCommand.processAction(actionRequest, actionResponse);
				}
			}
		}catch (Exception e) {
			if (e instanceof AuthException) {
				_log.error(e, e);
				Throwable cause = e.getCause();
				if (cause instanceof PasswordExpiredException ||
					cause instanceof UserLockoutException) {
					SessionErrors.add(actionRequest, cause.getClass());
				}else {
					_log.info("Authentication failed");
					SessionErrors.add(actionRequest, e.getClass());
				}
			}else if (e instanceof CompanyMaxUsersException ||
					 e instanceof CookieNotSupportedException ||
					 e instanceof NoSuchUserException ||
					 e instanceof PasswordExpiredException ||
					 e instanceof UserEmailAddressException ||
					 e instanceof UserIdException ||
					 e instanceof UserLockoutException ||
					 e instanceof UserPasswordException ||
					 e instanceof UserScreenNameException) {
				_log.error(e, e);	
				SessionErrors.add(actionRequest, e.getClass());
			}else {
				_log.error(e, e);
				PortalUtil.sendError(e, actionRequest, actionResponse);
				return;
			}
			postProcessAuthFailure(actionRequest, actionResponse);
		}
		
	}
	
	protected void postProcessAuthFailure(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		LiferayPortletRequest liferayPortletRequest =
			_portal.getLiferayPortletRequest(actionRequest);

		String portletName = liferayPortletRequest.getPortletName();

		Layout layout = (Layout)actionRequest.getAttribute(WebKeys.LAYOUT);

		PortletURL portletURL = PortletURLFactoryUtil.create(
			actionRequest, liferayPortletRequest.getPortlet(), layout,
			PortletRequest.RENDER_PHASE);

		portletURL.setParameter("saveLastPath", Boolean.FALSE.toString());

		String redirect = ParamUtil.getString(actionRequest, "redirect");
		portletURL.setParameter("loginFailed", "true");
		if (Validator.isNotNull(redirect)) {
			portletURL.setParameter("redirect", redirect);
		}

		String login = ParamUtil.getString(actionRequest, "login");

		if (Validator.isNotNull(login)) {
			SessionErrors.add(actionRequest, "login", login);
		}

		if (portletName.equals(LoginPortletKeys.LOGIN)) {
			portletURL.setWindowState(WindowState.NORMAL);
		}
		else {
			portletURL.setWindowState(actionRequest.getWindowState());
		}

		actionResponse.sendRedirect(portletURL.toString());
	}
	
	
	
	@Reference
	private Portal _portal;
	
	@Reference(target = "(&(mvc.command.name=/login/login)(javax.portlet.name=com_liferay_login_web_portlet_LoginPortlet)(javax.portlet.name=com_liferay_login_web_portlet_FastLoginPortlet)(component.name=com.liferay.login.web.internal.portlet.action.LoginMVCActionCommand))")
	protected MVCActionCommand mvcActionCommand;
	private static Log _log = LogFactoryUtil.getLog(CustomLoginAction.class);


}