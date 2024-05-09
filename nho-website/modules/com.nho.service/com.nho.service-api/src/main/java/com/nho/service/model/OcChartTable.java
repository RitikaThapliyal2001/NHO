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
 * The table class for the &quot;nho_oc_chart&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OcChart
 * @generated
 */
public class OcChartTable extends BaseTable<OcChartTable> {

	public static final OcChartTable INSTANCE = new OcChartTable();

	public final Column<OcChartTable, Long> ocChartId = createColumn(
		"ocChartId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<OcChartTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> chartNo = createColumn(
		"chartNo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> intValue = createColumn(
		"intValue", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> folio = createColumn(
		"folio", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> name = createColumn(
		"name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> category = createColumn(
		"category", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> generalArea = createColumn(
		"generalArea", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> dpub = createColumn(
		"dpub", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> reprint = createColumn(
		"reprint", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> edition = createColumn(
		"edition", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> scale = createColumn(
		"scale", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> enc = createColumn(
		"enc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> latFrom = createColumn(
		"latFrom", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> longFrom = createColumn(
		"longFrom", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> latTo = createColumn(
		"latTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> longTo = createColumn(
		"longTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcChartTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private OcChartTable() {
		super("nho_oc_chart", OcChartTable::new);
	}

}