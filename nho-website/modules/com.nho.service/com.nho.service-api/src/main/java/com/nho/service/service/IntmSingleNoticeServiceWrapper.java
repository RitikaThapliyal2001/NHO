/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IntmSingleNoticeService}.
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNoticeService
 * @generated
 */
public class IntmSingleNoticeServiceWrapper
	implements IntmSingleNoticeService,
			   ServiceWrapper<IntmSingleNoticeService> {

	public IntmSingleNoticeServiceWrapper() {
		this(null);
	}

	public IntmSingleNoticeServiceWrapper(
		IntmSingleNoticeService intmSingleNoticeService) {

		_intmSingleNoticeService = intmSingleNoticeService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmSingleNoticeService.getOSGiServiceIdentifier();
	}

	@Override
	public IntmSingleNoticeService getWrappedService() {
		return _intmSingleNoticeService;
	}

	@Override
	public void setWrappedService(
		IntmSingleNoticeService intmSingleNoticeService) {

		_intmSingleNoticeService = intmSingleNoticeService;
	}

	private IntmSingleNoticeService _intmSingleNoticeService;

}