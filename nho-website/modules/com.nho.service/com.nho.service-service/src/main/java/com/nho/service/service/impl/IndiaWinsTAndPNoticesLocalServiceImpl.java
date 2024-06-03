/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.service.base.IndiaWinsTAndPNoticesLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IndiaWinsTAndPNotices", service = AopService.class)
public class IndiaWinsTAndPNoticesLocalServiceImpl extends IndiaWinsTAndPNoticesLocalServiceBaseImpl {
	public List<IndiaWinsTAndPNotices> getTandPNoticeData_byStatus(String status) {
		return indiaWinsTAndPNoticesPersistence.findBygetTandPNoticeData_byStatus(status);
	}

	public List<IndiaWinsTAndPNotices> getTandPNotices(String status) {
		return indiaWinsTAndPNoticesPersistence.findBystatusOfTAndPNotice(status);
	}

	public List<IndiaWinsTAndPNotices> getTandPNoticeData_byChartNum(String ChartNum) {
		return indiaWinsTAndPNoticesPersistence.findBygetTandPNoticeData_byChartNum(ChartNum);
	}

	public IndiaWinsTAndPNotices getTandPData_byChartNum(String ChartNum) throws NoSuchIndiaWinsTAndPNoticesException {
		return indiaWinsTAndPNoticesPersistence.findBygetTandPData_byChartNum(ChartNum);
	}

	public IndiaWinsTAndPNotices getTandPData_byChartNumAndId(String ChartNum, long indiaWinsTAndPNoticesId)
			throws NoSuchIndiaWinsTAndPNoticesException {
		return indiaWinsTAndPNoticesPersistence.findBygetTandPData_byChartNumAndId(ChartNum, indiaWinsTAndPNoticesId);
	}
}