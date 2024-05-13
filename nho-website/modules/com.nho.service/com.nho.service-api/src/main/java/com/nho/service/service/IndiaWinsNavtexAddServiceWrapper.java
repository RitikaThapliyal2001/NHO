/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiaWinsNavtexAddService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAddService
 * @generated
 */
public class IndiaWinsNavtexAddServiceWrapper
	implements IndiaWinsNavtexAddService,
			   ServiceWrapper<IndiaWinsNavtexAddService> {

	public IndiaWinsNavtexAddServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavtexAddServiceWrapper(
		IndiaWinsNavtexAddService indiaWinsNavtexAddService) {

		_indiaWinsNavtexAddService = indiaWinsNavtexAddService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavtexAddService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiaWinsNavtexAddService getWrappedService() {
		return _indiaWinsNavtexAddService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavtexAddService indiaWinsNavtexAddService) {

		_indiaWinsNavtexAddService = indiaWinsNavtexAddService;
	}

	private IndiaWinsNavtexAddService _indiaWinsNavtexAddService;

}