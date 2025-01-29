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
 * The table class for the &quot;nho_india_wins_navarea_add&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAdd
 * @generated
 */
public class IndiawinsNavareaAddTable
	extends BaseTable<IndiawinsNavareaAddTable> {

	public static final IndiawinsNavareaAddTable INSTANCE =
		new IndiawinsNavareaAddTable();

	public final Column<IndiawinsNavareaAddTable, Long> indiawinsNavareaAddId =
		createColumn(
			"indiawinsNavareaAddId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IndiawinsNavareaAddTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> latitude =
		createColumn(
			"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> latitudeMinute =
		createColumn(
			"latitudeMinute", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> longitude =
		createColumn(
			"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> longitudeMinute =
		createColumn(
			"longitudeMinute", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, String> counter =
		createColumn(
			"counter", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IndiawinsNavareaAddTable, Long> indiaWinsNavareaId =
		createColumn(
			"indiaWinsNavareaId", Long.class, Types.BIGINT,
			Column.FLAG_DEFAULT);

	private IndiawinsNavareaAddTable() {
		super("nho_india_wins_navarea_add", IndiawinsNavareaAddTable::new);
	}

}