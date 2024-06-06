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
 * The table class for the &quot;nho_Intm_chart_iInt&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartInt
 * @generated
 */
public class IntmChartIntTable extends BaseTable<IntmChartIntTable> {

	public static final IntmChartIntTable INSTANCE = new IntmChartIntTable();

	public final Column<IntmChartIntTable, Long> intmChartIntId = createColumn(
		"intmChartIntId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<IntmChartIntTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> chartNum = createColumn(
		"chartNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> intNum = createColumn(
		"intNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> editionTitle = createColumn(
		"editionTitle", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, Date> publishedOn = createColumn(
		"publishedOn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> eDate = createColumn(
		"eDate", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> statusInChartInt =
		createColumn(
			"statusInChartInt", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IntmChartIntTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IntmChartIntTable() {
		super("nho_Intm_chart_iInt", IntmChartIntTable::new);
	}

}