/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */
package com.nho.service.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;

/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchIntmChartIntException extends NoSuchModelException {

	public NoSuchIntmChartIntException() {
	}

	public NoSuchIntmChartIntException(String msg) {
		super(msg);
	}

	public NoSuchIntmChartIntException(String msg, Throwable throwable) {
		super(msg, throwable);
	}

	public NoSuchIntmChartIntException(Throwable throwable) {
		super(throwable);
	}

}