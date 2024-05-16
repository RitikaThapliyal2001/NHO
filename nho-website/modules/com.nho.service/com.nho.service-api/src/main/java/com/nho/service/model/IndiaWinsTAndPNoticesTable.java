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
 * The table class for the &quot;nho_india_wins_t_and_p_notice&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNotices
 * @generated
 */
public class IndiaWinsTAndPNoticesTable
	extends BaseTable<IndiaWinsTAndPNoticesTable> {

	public static final IndiaWinsTAndPNoticesTable INSTANCE =
		new IndiaWinsTAndPNoticesTable();

	public final Column<IndiaWinsTAndPNoticesTable, Long>
		indiaWinsTAndPNoticesId = createColumn(
			"indiaWinsTAndPNoticesId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IndiaWinsTAndPNoticesTable, Long> groupId =
		createColumn("groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> feature =
		createColumn(
			"feature", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> typeOfTAndPNotice =
		createColumn(
			"typeOfTAndPNotice", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, Date> dateOfCreation =
		createColumn(
			"dateOfCreation", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> radius =
		createColumn(
			"radius", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> source =
		createColumn(
			"source", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> dtg = createColumn(
		"dtg", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> identifier =
		createColumn(
			"identifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> generalArea =
		createColumn(
			"generalArea", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> latitude =
		createColumn(
			"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> longitude =
		createColumn(
			"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> place =
		createColumn("place", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> charts =
		createColumn(
			"charts", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> saveAsNavtex =
		createColumn(
			"saveAsNavtex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> message =
		createColumn(
			"message", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String>
		statusOfTAndPNotice = createColumn(
			"statusOfTAndPNotice", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> status =
		createColumn(
			"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticesTable, String> coordinates =
		createColumn(
			"coordinates", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IndiaWinsTAndPNoticesTable() {
		super("nho_india_wins_t_and_p_notice", IndiaWinsTAndPNoticesTable::new);
	}

}