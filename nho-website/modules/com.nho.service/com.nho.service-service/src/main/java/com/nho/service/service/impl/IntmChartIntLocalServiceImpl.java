/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIntmChartIntException;
import com.nho.service.model.IntmChartInt;
import com.nho.service.service.base.IntmChartIntLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IntmChartInt", service = AopService.class)
public class IntmChartIntLocalServiceImpl extends IntmChartIntLocalServiceBaseImpl {
	public List<IntmChartInt> getIntChartData_byStatus(String status) {
		return intmChartIntPersistence.findBygetIntChartData_byStatus(status);
	}
	public IntmChartInt getIntChartData_byChartNumber(String chartNum) throws NoSuchIntmChartIntException {
		return intmChartIntPersistence.findBygetIntChartData_chartNum(chartNum);
	}
	public IntmChartInt getIntChartData_byChartNumberStatus(String chartNum) throws NoSuchIntmChartIntException {
		return intmChartIntPersistence.findBygetIntChartData_chartNumStatus(chartNum,"1");
	}
}