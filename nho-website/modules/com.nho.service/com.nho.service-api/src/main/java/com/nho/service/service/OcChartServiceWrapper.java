/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link OcChartService}.
 *
 * @author Brian Wing Shun Chan
 * @see OcChartService
 * @generated
 */
public class OcChartServiceWrapper
	implements OcChartService, ServiceWrapper<OcChartService> {

	public OcChartServiceWrapper() {
		this(null);
	}

	public OcChartServiceWrapper(OcChartService ocChartService) {
		_ocChartService = ocChartService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _ocChartService.getOSGiServiceIdentifier();
	}

	@Override
	public OcChartService getWrappedService() {
		return _ocChartService;
	}

	@Override
	public void setWrappedService(OcChartService ocChartService) {
		_ocChartService = ocChartService;
	}

	private OcChartService _ocChartService;

}