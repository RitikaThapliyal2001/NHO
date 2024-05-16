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
 * The table class for the &quot;nho_India_wins_navarea&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavarea
 * @generated
 */
public class IndiaWinsNavareaTable extends BaseTable<IndiaWinsNavareaTable> {

	public static final IndiaWinsNavareaTable INSTANCE =
		new IndiaWinsNavareaTable();

	public final Column<IndiaWinsNavareaTable, Long> indiaWinsNavareaId =
		createColumn(
			"indiaWinsNavareaId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IndiaWinsNavareaTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> feature = createColumn(
		"feature", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> radius = createColumn(
		"radius", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, Date> dateOfCreation =
		createColumn(
			"dateOfCreation", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> navAreaType =
		createColumn(
			"navAreaType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> identifier =
		createColumn(
			"identifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> dtg = createColumn(
		"dtg", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> generalArea =
		createColumn(
			"generalArea", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> latitude = createColumn(
		"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> longitude = createColumn(
		"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> place = createColumn(
		"place", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> charts = createColumn(
		"charts", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> saveAsNavtex =
		createColumn(
			"saveAsNavtex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> message = createColumn(
		"message", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> statusOfNavarea =
		createColumn(
			"statusOfNavarea", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavareaTable, String> coordinates =
		createColumn(
			"coordinates", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IndiaWinsNavareaTable() {
		super("nho_India_wins_navarea", IndiaWinsNavareaTable::new);
	}

}