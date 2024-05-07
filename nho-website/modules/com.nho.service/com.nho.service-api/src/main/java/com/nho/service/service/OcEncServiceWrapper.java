/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link OcEncService}.
 *
 * @author Brian Wing Shun Chan
 * @see OcEncService
 * @generated
 */
public class OcEncServiceWrapper
	implements OcEncService, ServiceWrapper<OcEncService> {

	public OcEncServiceWrapper() {
		this(null);
	}

	public OcEncServiceWrapper(OcEncService ocEncService) {
		_ocEncService = ocEncService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _ocEncService.getOSGiServiceIdentifier();
	}

	@Override
	public OcEncService getWrappedService() {
		return _ocEncService;
	}

	@Override
	public void setWrappedService(OcEncService ocEncService) {
		_ocEncService = ocEncService;
	}

	private OcEncService _ocEncService;

}