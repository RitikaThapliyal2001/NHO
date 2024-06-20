/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.petra.sql.dsl.DSLQueryFactoryUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.json.JSONArray;
import com.nho.service.exception.NoSuchIntmChartIntException;
import com.nho.service.model.IntmChartInt;
import com.nho.service.model.IntmMonthlyReport;
import com.nho.service.model.IntmMonthlyReportTable;
import com.nho.service.service.IntmChartIntLocalServiceUtil;
import com.nho.service.service.base.IntmMonthlyReportLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IntmMonthlyReport", service = AopService.class)
public class IntmMonthlyReportLocalServiceImpl extends IntmMonthlyReportLocalServiceBaseImpl {
	public List<IntmMonthlyReport> getIntMonthlyReportData_byStatus(String status) {
		return intmMonthlyReportPersistence.findBygetIntMonthlyReportData_byStatus(status);
	}
	public List<String> getDistinctYears() {
		DSLQuery dslQuery = DSLQueryFactoryUtil.selectDistinct(IntmMonthlyReportTable.INSTANCE.year).from(IntmMonthlyReportTable.INSTANCE);
		return dslQuery(dslQuery);
	}
	public List<String> getEditionsByYear(String year) {
		DSLQuery dslQuery = DSLQueryFactoryUtil.select(IntmMonthlyReportTable.INSTANCE.edition).from(IntmMonthlyReportTable.INSTANCE).where(IntmMonthlyReportTable.INSTANCE.year.eq(year));
		return dslQuery(dslQuery);
	}
	public long getIntmMonthReportIdByYearEdition(String year,String edition) {
		DSLQuery dslQuery = DSLQueryFactoryUtil.select(IntmMonthlyReportTable.INSTANCE.intmMonthlyReportId).from(IntmMonthlyReportTable.INSTANCE).where(IntmMonthlyReportTable.INSTANCE.year.eq(year).and(IntmMonthlyReportTable.INSTANCE.edition.eq(edition)));
		return dslQuery(dslQuery);
	}
	public List<IntmMonthlyReport> getSearchResultsByYear(String year){
		DSLQuery DslQuery = DSLQueryFactoryUtil.select().from(IntmMonthlyReportTable.INSTANCE).where(IntmMonthlyReportTable.INSTANCE.year.eq(year)).orderBy(IntmMonthlyReportTable.INSTANCE.edition.ascending());
		List<IntmMonthlyReport> intmMonthlyReports = dslQuery(DslQuery);
		return intmMonthlyReports;
	}
}
