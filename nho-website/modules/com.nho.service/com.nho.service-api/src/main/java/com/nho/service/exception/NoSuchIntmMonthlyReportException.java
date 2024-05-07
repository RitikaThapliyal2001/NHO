/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */
package com.nho.service.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;

/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchIntmMonthlyReportException extends NoSuchModelException {

	public NoSuchIntmMonthlyReportException() {
	}

	public NoSuchIntmMonthlyReportException(String msg) {
		super(msg);
	}

	public NoSuchIntmMonthlyReportException(String msg, Throwable throwable) {
		super(msg, throwable);
	}

	public NoSuchIntmMonthlyReportException(Throwable throwable) {
		super(throwable);
	}

}