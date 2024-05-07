/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiaWinsNavareaService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavareaService
 * @generated
 */
public class IndiaWinsNavareaServiceWrapper
	implements IndiaWinsNavareaService,
			   ServiceWrapper<IndiaWinsNavareaService> {

	public IndiaWinsNavareaServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavareaServiceWrapper(
		IndiaWinsNavareaService indiaWinsNavareaService) {

		_indiaWinsNavareaService = indiaWinsNavareaService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavareaService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiaWinsNavareaService getWrappedService() {
		return _indiaWinsNavareaService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavareaService indiaWinsNavareaService) {

		_indiaWinsNavareaService = indiaWinsNavareaService;
	}

	private IndiaWinsNavareaService _indiaWinsNavareaService;

}