/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;nho_Intm_monthly_report&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReport
 * @generated
 */
public class IntmMonthlyReportTable extends BaseTable<IntmMonthlyReportTable> {

	public static final IntmMonthlyReportTable INSTANCE =
		new IntmMonthlyReportTable();

	public final Column<IntmMonthlyReportTable, Long> intmMonthlyReportId =
		createColumn(
			"intmMonthlyReportId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IntmMonthlyReportTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, String> edition = createColumn(
		"edition", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, String> year = createColumn(
		"year", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmMonthlyReportTable, String> fileEntryId =
		createColumn(
			"fileEntryId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IntmMonthlyReportTable() {
		super("nho_Intm_monthly_report", IntmMonthlyReportTable::new);
	}

}