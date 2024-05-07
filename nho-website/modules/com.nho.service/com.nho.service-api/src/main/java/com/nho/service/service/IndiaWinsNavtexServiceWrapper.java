/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiaWinsNavtexService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexService
 * @generated
 */
public class IndiaWinsNavtexServiceWrapper
	implements IndiaWinsNavtexService, ServiceWrapper<IndiaWinsNavtexService> {

	public IndiaWinsNavtexServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavtexServiceWrapper(
		IndiaWinsNavtexService indiaWinsNavtexService) {

		_indiaWinsNavtexService = indiaWinsNavtexService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavtexService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiaWinsNavtexService getWrappedService() {
		return _indiaWinsNavtexService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavtexService indiaWinsNavtexService) {

		_indiaWinsNavtexService = indiaWinsNavtexService;
	}

	private IndiaWinsNavtexService _indiaWinsNavtexService;

}