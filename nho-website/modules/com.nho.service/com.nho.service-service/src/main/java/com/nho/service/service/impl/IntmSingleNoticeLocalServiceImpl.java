/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.base.IntmSingleNoticeLocalServiceBaseImpl;

import java.util.List;

import com.nho.service.service.persistence.IntmSingleNoticeFinder;
import com.nho.service.service.persistence.impl.IntmSingleNoticeFinderImpl;
import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IntmSingleNotice", service = AopService.class)
public class IntmSingleNoticeLocalServiceImpl extends IntmSingleNoticeLocalServiceBaseImpl {
	public List<IntmSingleNotice> getIntSingleNoticeData_byStatus(String status) {
		return intmSingleNoticePersistence.findBygetIntSingleNoticeData_byStatus(status);
	}

	public List<Object> getSearchResultsByCharNumber(String chartNumber){
		return intmSingleNoticeFinder.searchByChartNumber(chartNumber);
	}

}