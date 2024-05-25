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
 * The table class for the &quot;nho_India_wins_navtex&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtex
 * @generated
 */
public class IndiaWinsNavtexTable extends BaseTable<IndiaWinsNavtexTable> {

	public static final IndiaWinsNavtexTable INSTANCE =
		new IndiaWinsNavtexTable();

	public final Column<IndiaWinsNavtexTable, Long> indiaWinsNavtexId =
		createColumn(
			"indiaWinsNavtexId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<IndiaWinsNavtexTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> feature = createColumn(
		"feature", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> typeOfNavTex =
		createColumn(
			"typeOfNavTex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, Date> dateOfCreation =
		createColumn(
			"dateOfCreation", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> radius = createColumn(
		"radius", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> bChar = createColumn(
		"bChar", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> identifier = createColumn(
		"identifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> station = createColumn(
		"station", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> latitude = createColumn(
		"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> longitude = createColumn(
		"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> place = createColumn(
		"place", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> charts = createColumn(
		"charts", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> message = createColumn(
		"message", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> statusofNavtex =
		createColumn(
			"statusofNavtex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> coordinates =
		createColumn(
			"coordinates", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> dtg = createColumn(
		"dtg", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexTable, String> generalArea =
		createColumn(
			"generalArea", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IndiaWinsNavtexTable() {
		super("nho_India_wins_navtex", IndiaWinsNavtexTable::new);
	}

}