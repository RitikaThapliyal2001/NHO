/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IndiaWinsTAndPNoticeAddService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddService
 * @generated
 */
public class IndiaWinsTAndPNoticeAddServiceWrapper
	implements IndiaWinsTAndPNoticeAddService,
			   ServiceWrapper<IndiaWinsTAndPNoticeAddService> {

	public IndiaWinsTAndPNoticeAddServiceWrapper() {
		this(null);
	}

	public IndiaWinsTAndPNoticeAddServiceWrapper(
		IndiaWinsTAndPNoticeAddService indiaWinsTAndPNoticeAddService) {

		_indiaWinsTAndPNoticeAddService = indiaWinsTAndPNoticeAddService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsTAndPNoticeAddService.getOSGiServiceIdentifier();
	}

	@Override
	public IndiaWinsTAndPNoticeAddService getWrappedService() {
		return _indiaWinsTAndPNoticeAddService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsTAndPNoticeAddService indiaWinsTAndPNoticeAddService) {

		_indiaWinsTAndPNoticeAddService = indiaWinsTAndPNoticeAddService;
	}

	private IndiaWinsTAndPNoticeAddService _indiaWinsTAndPNoticeAddService;

}