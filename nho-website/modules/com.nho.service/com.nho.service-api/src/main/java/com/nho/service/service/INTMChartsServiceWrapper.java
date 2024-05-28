/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link INTMChartsService}.
 *
 * @author Brian Wing Shun Chan
 * @see INTMChartsService
 * @generated
 */
public class INTMChartsServiceWrapper
	implements INTMChartsService, ServiceWrapper<INTMChartsService> {

	public INTMChartsServiceWrapper() {
		this(null);
	}

	public INTMChartsServiceWrapper(INTMChartsService intmChartsService) {
		_intmChartsService = intmChartsService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmChartsService.getOSGiServiceIdentifier();
	}

	@Override
	public INTMChartsService getWrappedService() {
		return _intmChartsService;
	}

	@Override
	public void setWrappedService(INTMChartsService intmChartsService) {
		_intmChartsService = intmChartsService;
	}

	private INTMChartsService _intmChartsService;

}