/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiaWinsNavtexException;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.service.base.IndiaWinsNavtexLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IndiaWinsNavtex", service = AopService.class)
public class IndiaWinsNavtexLocalServiceImpl extends IndiaWinsNavtexLocalServiceBaseImpl {
	public List<IndiaWinsNavtex> getIndiaWinNavtexData_byStatus(String status) {
		return indiaWinsNavtexPersistence.findBygetIndiaWinNavtexData_byStatus(status);
	}

	public List<IndiaWinsNavtex> getIndiaWinNavtex(String status) {
		return indiaWinsNavtexPersistence.findBystatusofNavtex(status);
	}

	public List<IndiaWinsNavtex> getIndiaWinNavtexData_byChartNum(String ChartNum) {
		return indiaWinsNavtexPersistence.findBygetIndiaWinNavtexData_byChartNum(ChartNum);
	}

	public IndiaWinsNavtex getNavtexData_byChartNum(String ChartNum) throws NoSuchIndiaWinsNavtexException {
		return indiaWinsNavtexPersistence.findBygetNavtexData_byChartNum(ChartNum);
	}

	public IndiaWinsNavtex getNavtexData_byChartNumAndId(String ChartNum, long indiaWinsNavtexId)
			throws NoSuchIndiaWinsNavtexException {
		return indiaWinsNavtexPersistence.fetchBygetNavtexData_byChartNumAndId(ChartNum, indiaWinsNavtexId);
	}
}