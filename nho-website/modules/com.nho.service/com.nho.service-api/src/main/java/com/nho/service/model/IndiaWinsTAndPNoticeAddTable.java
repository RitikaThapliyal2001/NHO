/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;nbp_india_wins_t_and_p_add&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAdd
 * @generated
 */
public class IndiaWinsTAndPNoticeAddTable
	extends BaseTable<IndiaWinsTAndPNoticeAddTable> {

	public static final IndiaWinsTAndPNoticeAddTable INSTANCE =
		new IndiaWinsTAndPNoticeAddTable();

	public final Column<IndiaWinsTAndPNoticeAddTable, Long>
		indiaWinsTAndPNoticeAddId = createColumn(
			"indiaWinsTAndPNoticeAddId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IndiaWinsTAndPNoticeAddTable, Long> groupId =
		createColumn("groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, Long> userId =
		createColumn("userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> latitude =
		createColumn(
			"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> longitude =
		createColumn(
			"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, String> counter =
		createColumn(
			"counter", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiaWinsTAndPNoticeAddTable, Long>
		indiaWinsTAndPNoticesId = createColumn(
			"indiaWinsTAndPNoticesId", Long.class, Types.BIGINT,
			Column.FLAG_DEFAULT);

	private IndiaWinsTAndPNoticeAddTable() {
		super("nbp_india_wins_t_and_p_add", IndiaWinsTAndPNoticeAddTable::new);
	}

}