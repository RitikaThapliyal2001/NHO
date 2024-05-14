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
 * The table class for the &quot;nho_india_wins_navtex_Add&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAdd
 * @generated
 */
public class IndiaWinsNavtexAddTable
	extends BaseTable<IndiaWinsNavtexAddTable> {

	public static final IndiaWinsNavtexAddTable INSTANCE =
		new IndiaWinsNavtexAddTable();

	public final Column<IndiaWinsNavtexAddTable, Long> indiaWinsNavtexAddId =
		createColumn(
			"indiaWinsNavtexAddId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IndiaWinsNavtexAddTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> latitude =
		createColumn(
			"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String>
		latitudeAndLatitudeMin = createColumn(
			"latitudeAndLatitudeMin", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> longitude =
		createColumn(
			"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String>
		longitudeAndLongitudeMinute = createColumn(
			"longitudeAndLongitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, String> counter = createColumn(
		"counter", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsNavtexAddTable, Long> indiaWinsNavtexId =
		createColumn(
			"indiaWinsNavtexId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);

	private IndiaWinsNavtexAddTable() {
		super("nho_india_wins_navtex_Add", IndiaWinsNavtexAddTable::new);
	}

}