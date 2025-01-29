/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiawinsNavareaAddService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddService
 * @generated
 */
public class IndiawinsNavareaAddServiceWrapper
	implements IndiawinsNavareaAddService,
			   ServiceWrapper<IndiawinsNavareaAddService> {

	public IndiawinsNavareaAddServiceWrapper() {
		this(null);
	}

	public IndiawinsNavareaAddServiceWrapper(
		IndiawinsNavareaAddService indiawinsNavareaAddService) {

		_indiawinsNavareaAddService = indiawinsNavareaAddService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiawinsNavareaAddService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiawinsNavareaAddService getWrappedService() {
		return _indiawinsNavareaAddService;
	}

	@Override
	public void setWrappedService(
		IndiawinsNavareaAddService indiawinsNavareaAddService) {

		_indiawinsNavareaAddService = indiawinsNavareaAddService;
	}

	private IndiawinsNavareaAddService _indiawinsNavareaAddService;

}