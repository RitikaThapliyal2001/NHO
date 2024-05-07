/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IntmChartIntService}.
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartIntService
 * @generated
 */
public class IntmChartIntServiceWrapper
	implements IntmChartIntService, ServiceWrapper<IntmChartIntService> {

	public IntmChartIntServiceWrapper() {
		this(null);
	}

	public IntmChartIntServiceWrapper(IntmChartIntService intmChartIntService) {
		_intmChartIntService = intmChartIntService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmChartIntService.getOSGiServiceIdentifier();
	}

	@Override
	public IntmChartIntService getWrappedService() {
		return _intmChartIntService;
	}

	@Override
	public void setWrappedService(IntmChartIntService intmChartIntService) {
		_intmChartIntService = intmChartIntService;
	}

	private IntmChartIntService _intmChartIntService;

}