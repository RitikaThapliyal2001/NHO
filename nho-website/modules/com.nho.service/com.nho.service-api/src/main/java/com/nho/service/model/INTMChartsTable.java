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
 * The table class for the &quot;nho_intm_charts&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see INTMCharts
 * @generated
 */
public class INTMChartsTable extends BaseTable<INTMChartsTable> {

	public static final INTMChartsTable INSTANCE = new INTMChartsTable();

	public final Column<INTMChartsTable, Long> intmChartsId = createColumn(
		"intmChartsId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<INTMChartsTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Long> noticeId = createColumn(
		"noticeId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, Long> intmChartIntId = createColumn(
		"intmChartIntId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<INTMChartsTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private INTMChartsTable() {
		super("nho_intm_charts", INTMChartsTable::new);
	}

}