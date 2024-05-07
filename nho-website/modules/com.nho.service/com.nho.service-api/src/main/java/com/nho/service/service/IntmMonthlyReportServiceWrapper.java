/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link IntmMonthlyReportService}.
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReportService
 * @generated
 */
public class IntmMonthlyReportServiceWrapper
	implements IntmMonthlyReportService,
			   ServiceWrapper<IntmMonthlyReportService> {

	public IntmMonthlyReportServiceWrapper() {
		this(null);
	}

	public IntmMonthlyReportServiceWrapper(
		IntmMonthlyReportService intmMonthlyReportService) {

		_intmMonthlyReportService = intmMonthlyReportService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmMonthlyReportService.getOSGiServiceIdentifier();
	}

	@Override
	public IntmMonthlyReportService getWrappedService() {
		return _intmMonthlyReportService;
	}

	@Override
	public void setWrappedService(
		IntmMonthlyReportService intmMonthlyReportService) {

		_intmMonthlyReportService = intmMonthlyReportService;
	}

	private IntmMonthlyReportService _intmMonthlyReportService;

}