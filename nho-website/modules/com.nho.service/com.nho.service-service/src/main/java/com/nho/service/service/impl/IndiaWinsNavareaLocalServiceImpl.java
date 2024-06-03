/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiaWinsNavareaException;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.service.base.IndiaWinsNavareaLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IndiaWinsNavarea", service = AopService.class)
public class IndiaWinsNavareaLocalServiceImpl extends IndiaWinsNavareaLocalServiceBaseImpl {
	public List<IndiaWinsNavarea> getIndiaWinNavareaData_byStatus(String status) {
		return indiaWinsNavareaPersistence.findBygetIndiaWinNavareaData_byStatus(status);
	}

	public List<IndiaWinsNavarea> getIndiaWinNavarea(String status) {
		return indiaWinsNavareaPersistence.findBystatusOfNavarea(status);
	}

	public List<IndiaWinsNavarea> getIndiaWinNavareaData_byChartNum(String ChartNum) {
		return indiaWinsNavareaPersistence.findBygetIndiaWinNavareaData_byChartNum(ChartNum);
	}

	public IndiaWinsNavarea getNavareaData_byChartNum(String ChartNum) throws NoSuchIndiaWinsNavareaException {
		return indiaWinsNavareaPersistence.findBygetNavareaData_byChartNum(ChartNum);
	}

	public IndiaWinsNavarea getNavareaData_byChartNumAndId(String ChartNum, long indiaWinsNavareaId)
			throws NoSuchIndiaWinsNavareaException {
		return indiaWinsNavareaPersistence.fetchBygetNavareaData_byChartNumAndId(ChartNum, indiaWinsNavareaId);
	}
}