<%--
/**
 * SPDX-FileCopyrightText: (c) 2000 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

--%>

<%@page import="com.liferay.portal.kernel.util.JavaConstants"%>
<%@page import="javax.portlet.PortletRequest"%>
<style>
.taglib-captcha{
padding-left:50px;
}
.nho-sign-in label{
display:none;
}

.nho-sign-in input{
border-top: 0;
border-radius:0;
    border-right: 0;
    border-left: 0;
    padding-left:25px;
    border-color: #E8E8E8;
    min-width:30rem;
}

.nho-sign-in h1{
font-size:45px;
font-weight:700;
color:#002E72;
}
.nho-sign-in .form-group {
width: 100%;

}
.nho-sign-in .icon-field {
display:flex;
align-items: baseline;
}
.nho-sign-in .icon-field span{
    left: 20px;
    position: relative;
    right: 0;
    bottom: 4px;
}

.nho-sign-in .button-holder button{
	background-color:#002E72;
	border-radius:6px;
	width:100%
}
.nho-sign-in .button-holder{
padding-left:2rem;
}

.nho-login-container .navigation{
align-items: center;
    justify-content: center;
    display: flex;
}
</style>

<%@ include file="/init.jsp" %>
<%@page import="com.liferay.captcha.util.CaptchaUtil"%>
<%
PortletRequest portletRequest = (PortletRequest)request.getAttribute(JavaConstants.JAVAX_PORTLET_REQUEST);

%>

<liferay-ui:error exception="<%= CaptchaConfigurationException.class %>" message="a-captcha-error-occurred-please-contact-an-administrator" />
<liferay-ui:error exception="<%= CaptchaException.class %>" message="captcha-verification-failed" />
<liferay-ui:error exception="<%= CaptchaTextException.class %>" message="text-verification-failed" />
<c:choose>
	<c:when test="<%= themeDisplay.isSignedIn() %>">

		<%
		String signedInAs = HtmlUtil.escape(user.getFullName());

		if (themeDisplay.isShowMyAccountIcon() && (themeDisplay.getURLMyAccount() != null)) {
			String myAccountURL = String.valueOf(themeDisplay.getURLMyAccount());

			signedInAs = "<a class=\"signed-in\" href=\"" + HtmlUtil.escape(myAccountURL) + "\">" + signedInAs + "</a>";
		}
		%>

		<liferay-ui:message arguments="<%= signedInAs %>" key="you-are-signed-in-as-x" translateArguments="<%= false %>" />
	</c:when>
	<c:otherwise>

		<%
		String formName = "loginForm";

		if (windowState.equals(LiferayWindowState.EXCLUSIVE)) {
			formName += "Modal";
		}

		String redirect = ParamUtil.getString(request, "redirect");

		String login = (String)SessionErrors.get(renderRequest, "login");

		if (Validator.isNull(login)) {
			login = LoginUtil.getLogin(request, "login", company);
		}

		String password = StringPool.BLANK;
		boolean rememberMe = ParamUtil.getBoolean(request, "rememberMe");

		if (Validator.isNull(authType)) {
			authType = company.getAuthType();
		}
		%>

		<div class="nho-login-container">
			<portlet:actionURL name="/login/login" secure="<%= request.isSecure() %>" var="loginURL">
				<portlet:param name="mvcRenderCommandName" value="/login/login" />
			</portlet:actionURL>

			<aui:form action="<%= loginURL %>" autocomplete='<%= PropsValues.COMPANY_SECURITY_LOGIN_FORM_AUTOCOMPLETE ? "on" : "off" %>' cssClass="sign-in-form nho-sign-in" method="post" name="<%= formName %>" onSubmit="event.preventDefault();" validateOnBlur="<%= false %>">

				  <aui:input name="saveLastPath" type="hidden" value="<%= false %>" />
				<aui:input name="redirect" type="hidden" value="<%= redirect %>" />
				<aui:input name="doActionAfterLogin" type="hidden" value="<%= portletName.equals(PortletKeys.FAST_LOGIN) ? true : false %>" />

				<div class="inline-alert-container lfr-alert-container"></div>

				<liferay-util:dynamic-include key="com.liferay.login.web#/login.jsp#alertPre" />

				<c:choose>
					<c:when test='<%= SessionMessages.contains(request, "forgotPasswordSent") %>'>
						<div class="alert alert-success">
							<liferay-ui:message key="your-request-completed-successfully" />
						</div>
					</c:when>
					<c:when test='<%= SessionMessages.contains(request, "userAdded") %>'>

						<%
						String userEmailAddress = (String)SessionMessages.get(request, "userAdded");
						%>

						<div class="alert alert-success">
							<liferay-ui:message key="thank-you-for-creating-an-account" />

							<c:if test="<%= company.isStrangersVerify() %>">
								<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="your-email-verification-code-was-sent-to-x" translateArguments="<%= false %>" />
							</c:if>

							<c:if test="<%= PrefsPropsUtil.getBoolean(company.getCompanyId(), PropsKeys.ADMIN_EMAIL_USER_ADDED_ENABLED) %>">
								<c:choose>
									<c:when test="<%= PrefsPropsUtil.getBoolean(company.getCompanyId(), PropsKeys.LOGIN_CREATE_ACCOUNT_ALLOW_CUSTOM_PASSWORD, PropsValues.LOGIN_CREATE_ACCOUNT_ALLOW_CUSTOM_PASSWORD) %>">
										<liferay-ui:message key="use-your-password-to-login" />
									</c:when>
									<c:otherwise>
										<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="you-can-set-your-password-following-instructions-sent-to-x" translateArguments="<%= false %>" />
									</c:otherwise>
								</c:choose>
							</c:if>
						</div>
					</c:when>
					<c:when test='<%= SessionMessages.contains(request, "userPending") %>'>

						<%
						String userEmailAddress = (String)SessionMessages.get(request, "userPending");
						%>

						<div class="alert alert-success">
							<liferay-ui:message arguments="<%= HtmlUtil.escape(userEmailAddress) %>" key="thank-you-for-creating-an-account.-you-will-be-notified-via-email-at-x-when-your-account-has-been-approved" translateArguments="<%= false %>" />
						</div>
					</c:when>
				</c:choose>

				<c:if test="<%= PropsValues.SESSION_ENABLE_PERSISTENT_COOKIES && PropsValues.SESSION_TEST_COOKIE_SUPPORT %>">
					<div class="alert alert-danger" id="<portlet:namespace />cookieDisabled" style="display: none;">
						<liferay-ui:message key="authentication-failed-please-enable-browser-cookies" />
					</div>
				</c:if>

				<liferay-ui:error exception="<%= AuthException.class %>" message="authentication-failed" />
				<liferay-ui:error exception="<%= CompanyMaxUsersException.class %>" message="unable-to-log-in-because-the-maximum-number-of-users-has-been-reached" />
				<liferay-ui:error exception="<%= CookieNotSupportedException.class %>" message="authentication-failed-please-enable-browser-cookies" />
				<liferay-ui:error exception="<%= NoSuchUserException.class %>" message="authentication-failed" />
				<liferay-ui:error exception="<%= PasswordExpiredException.class %>" message="your-password-has-expired" />
				<liferay-ui:error exception="<%= UserEmailAddressException.MustNotBeNull.class %>" message="please-enter-an-email-address" />
				<liferay-ui:error exception="<%= UserLockoutException.LDAPLockout.class %>" message="this-account-is-locked" />

				<liferay-ui:error exception="<%= UserLockoutException.PasswordPolicyLockout.class %>">

					<%
					UserLockoutException.PasswordPolicyLockout ule = (UserLockoutException.PasswordPolicyLockout)errorException;
					%>

					<c:choose>
						<c:when test="<%= ule.passwordPolicy.isRequireUnlock() %>">
							<liferay-ui:message key="this-account-is-locked" />
						</c:when>
						<c:otherwise>

							<%
							Format dateFormat = FastDateFormatFactoryUtil.getDateTime(FastDateFormatConstants.SHORT, FastDateFormatConstants.LONG, locale, TimeZone.getTimeZone(ule.user.getTimeZoneId()));
							%>

							<liferay-ui:message arguments="<%= dateFormat.format(ule.user.getUnlockDate()) %>" key="this-account-is-locked-until-x" translateArguments="<%= false %>" />
						</c:otherwise>
					</c:choose>
				</liferay-ui:error>

				<liferay-ui:error exception="<%= UserPasswordException.class %>" message="authentication-failed" />
				<liferay-ui:error exception="<%= UserScreenNameException.MustNotBeNull.class %>" message="the-screen-name-cannot-be-blank" />

				<liferay-util:dynamic-include key="com.liferay.login.web#/login.jsp#alertPost" />

				<aui:fieldset>

					<%
					String loginLabel = null;

					if (authType.equals(CompanyConstants.AUTH_TYPE_EA)) {
						loginLabel = "email-address";
					}
					else if (authType.equals(CompanyConstants.AUTH_TYPE_SN)) {
						loginLabel = "screen-name";
					}
					else if (authType.equals(CompanyConstants.AUTH_TYPE_ID)) {
						loginLabel = "id";
					}
					%>
					<div class="mb-3 d-flex justify-content-center">
						<svg width="166" height="166" viewBox="0 0 166 166" fill="none" xmlns="http://www.w3.org/2000/svg">
						<path d="M83.1544 13.285C44.5602 13.285 13.2735 44.5693 13.2735 83.1605C13.2735 121.752 44.5602 153.037 83.1544 153.037C121.748 153.037 153.035 121.752 153.035 83.1605C153.035 44.5693 121.748 13.285 83.1544 13.285Z" fill="white"/>
						<path d="M132.28 23.0586V33.4545H121.879M33.6133 142.957V132.557H44.009" stroke="#002E72" stroke-linecap="round" stroke-linejoin="round"/>
						<path d="M22.3261 117.777C13.8504 103.097 11.0006 85.8352 14.3074 69.2091C17.6143 52.583 26.8525 37.726 40.3008 27.4058C53.7507 17.0842 70.4945 12.0046 87.4121 13.1136C104.33 14.2226 120.267 21.4445 132.254 33.4336M143.672 48.223C152.149 62.9042 155 80.1671 151.693 96.7943C148.386 113.422 139.147 128.279 125.697 138.6C112.248 148.921 95.5038 154.001 78.5862 152.892C61.6686 151.783 45.7312 144.561 33.7438 132.572" stroke="#002E72" stroke-linecap="round" stroke-linejoin="round"/>
						<path d="M52.0664 71.5874H113.933V122.949H52.0664V71.5874Z" fill="#002E72" stroke="#002E72" stroke-linecap="square" stroke-linejoin="round"/>
						<path d="M82.9992 98.3705C86.4172 98.3705 89.1879 95.6187 89.1879 92.2237C89.1879 88.8287 86.4172 86.0762 82.9992 86.0762C79.5813 86.0762 76.8105 88.8287 76.8105 92.2237C76.8105 95.6187 79.5813 98.3705 82.9992 98.3705Z" fill="#7D9EC7" stroke="#002E72" stroke-linecap="square" stroke-linejoin="round"/>
						<path d="M83 97.748V113.726" stroke="white"/>
						<path d="M63.3125 71.5876V62.6652C63.3118 60.0834 63.8211 57.5268 64.8111 55.1423C65.8012 52.7579 67.2525 50.5927 69.0817 48.7707C70.911 46.9487 73.0821 45.506 75.4704 44.5254C77.8588 43.5448 80.4173 43.0454 82.9991 43.0563C85.5809 43.0454 88.1394 43.5448 90.5277 44.5254C92.9161 45.506 95.0872 46.9487 96.9164 48.7707C98.7456 50.5927 100.197 52.7579 101.187 55.1423C102.177 57.5268 102.686 60.0834 102.686 62.6652V71.5876" stroke="#002E72" stroke-linecap="square" stroke-linejoin="round"/>
						</svg>
		  
					</div>
						<div class="mb-3 d-flex justify-content-center">
						<h1>login</h1>
						</div>
					<div class="icon-field">
					<span>
					<svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
					<g clip-path="url(#clip0_2299_3976)">
					<path d="M9 11.25C11.4853 11.25 13.5 9.23528 13.5 6.75C13.5 4.26472 11.4853 2.25 9 2.25C6.51472 2.25 4.5 4.26472 4.5 6.75C4.5 9.23528 6.51472 11.25 9 11.25Z" stroke="#A1A1A1" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
					<path d="M2.17969 15.1868C2.87125 13.9898 3.86565 12.9959 5.06298 12.3048C6.26031 11.6138 7.61841 11.25 9.00085 11.25C10.3833 11.25 11.7414 11.6138 12.9387 12.3049C14.136 12.996 15.1304 13.9899 15.8219 15.187" stroke="#A1A1A1" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
					</g>
					<defs>
					<clipPath id="clip0_2299_3976">
					<rect width="18" height="18" fill="white"/>
					</clipPath>
					</defs>
					</svg>
					
					</span>
					<aui:input cssClass="clearable" placeholder="email-address" name="login" required="<%= true %>" showRequiredLabel="<%= false %>" type="text" >
						<c:if test="<%= authType.equals(CompanyConstants.AUTH_TYPE_EA) %>">
							<aui:validator name="email" />
						</c:if>
					</aui:input>
				</div>
				<div class="icon-field">
				<span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
					<g clip-path="url(#clip0_2299_3972)">
					<path d="M13.5 6H12.75V4.5C12.75 2.43 11.07 0.75 9 0.75C6.93 0.75 5.25 2.43 5.25 4.5V6H4.5C3.67125 6 3 6.67125 3 7.5V15C3 15.8287 3.67125 16.5 4.5 16.5H13.5C14.3288 16.5 15 15.8287 15 15V7.5C15 6.67125 14.3288 6 13.5 6ZM9 2.175C10.2825 2.175 11.325 3.2175 11.325 4.5V6H6.75V4.5H6.675C6.675 3.2175 7.7175 2.175 9 2.175ZM13.5 15H4.5V7.5H13.5V15ZM9 12.75C9.82875 12.75 10.5 12.0787 10.5 11.25C10.5 10.4213 9.82875 9.75 9 9.75C8.17125 9.75 7.5 10.4213 7.5 11.25C7.5 12.0787 8.17125 12.75 9 12.75Z" fill="#A1A1A1"/>
					</g>
					<defs>
					<clipPath id="clip0_2299_3972">
					<rect width="18" height="18" fill="white"/>
					</clipPath>
					</defs>
					</svg>
				</span>
					<aui:input name="password" placeholder="Enter password" required="<%= true %>" showRequiredLabel="<%= false %>" type="password" value="<%= password %>" />

					<span id="<portlet:namespace />passwordCapsLockSpan" style="display: none;"><liferay-ui:message key="caps-lock-is-on" /></span>
</div>
					<c:if test="<%= company.isAutoLogin() %>">
						<aui:input checked="<%= rememberMe %>" name="rememberMe" type="checkbox" />
					</c:if>
				</aui:fieldset>
				
				<!--Captcha Field  -->
				<liferay-captcha:captcha />
				<aui:button-row>
					<aui:button type="submit" value="LOGIN"  />
				</aui:button-row>
			</aui:form>
		</div>

		<aui:script sandbox="<%= true %>">
			var form = document.getElementById('<portlet:namespace /><%= formName %>');

			if (form) {
				form.addEventListener('submit', (event) => {
					<c:if test="<%= PropsValues.SESSION_ENABLE_PERSISTENT_COOKIES && PropsValues.SESSION_TEST_COOKIE_SUPPORT %>">
						if (!navigator.cookieEnabled) {
							document.getElementById(
								'<portlet:namespace />cookieDisabled'
							).style.display = '';

							return;
						}
					</c:if>

					<c:if test="<%= Validator.isNotNull(redirect) %>">
						var redirect = form.querySelector('#<portlet:namespace />redirect');

						if (redirect) {
							var redirectVal = redirect.getAttribute('value');

							redirect.setAttribute('value', redirectVal + window.location.hash);
						}
					</c:if>

					submitForm(form);
				});

				var password = form.querySelector('#<portlet:namespace />password');

				if (password) {
					password.addEventListener('keypress', (event) => {
						Liferay.Util.showCapsLock(
							event,
							'<portlet:namespace />passwordCapsLockSpan'
						);
					});
				}
			}
		</aui:script>
	</c:otherwise>
</c:choose>