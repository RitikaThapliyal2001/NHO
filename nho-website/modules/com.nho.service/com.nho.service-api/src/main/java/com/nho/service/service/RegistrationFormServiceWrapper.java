/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link RegistrationFormService}.
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationFormService
 * @generated
 */
public class RegistrationFormServiceWrapper
	implements RegistrationFormService,
			   ServiceWrapper<RegistrationFormService> {

	public RegistrationFormServiceWrapper() {
		this(null);
	}

	public RegistrationFormServiceWrapper(
		RegistrationFormService registrationFormService) {

		_registrationFormService = registrationFormService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _registrationFormService.getOSGiServiceIdentifier();
	}

	@Override
	public RegistrationFormService getWrappedService() {
		return _registrationFormService;
	}

	@Override
	public void setWrappedService(
		RegistrationFormService registrationFormService) {

		_registrationFormService = registrationFormService;
	}

	private RegistrationFormService _registrationFormService;

}