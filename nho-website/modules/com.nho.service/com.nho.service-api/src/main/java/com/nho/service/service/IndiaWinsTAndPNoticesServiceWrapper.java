/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiaWinsTAndPNoticesService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticesService
 * @generated
 */
public class IndiaWinsTAndPNoticesServiceWrapper
	implements IndiaWinsTAndPNoticesService,
			   ServiceWrapper<IndiaWinsTAndPNoticesService> {

	public IndiaWinsTAndPNoticesServiceWrapper() {
		this(null);
	}

	public IndiaWinsTAndPNoticesServiceWrapper(
		IndiaWinsTAndPNoticesService indiaWinsTAndPNoticesService) {

		_indiaWinsTAndPNoticesService = indiaWinsTAndPNoticesService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsTAndPNoticesService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiaWinsTAndPNoticesService getWrappedService() {
		return _indiaWinsTAndPNoticesService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsTAndPNoticesService indiaWinsTAndPNoticesService) {

		_indiaWinsTAndPNoticesService = indiaWinsTAndPNoticesService;
	}

	private IndiaWinsTAndPNoticesService _indiaWinsTAndPNoticesService;

}