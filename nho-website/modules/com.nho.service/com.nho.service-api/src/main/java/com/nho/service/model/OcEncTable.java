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
 * The table class for the &quot;nho_oc_enc&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OcEnc
 * @generated
 */
public class OcEncTable extends BaseTable<OcEncTable> {

	public static final OcEncTable INSTANCE = new OcEncTable();

	public final Column<OcEncTable, Long> ocEncId = createColumn(
		"ocEncId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<OcEncTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> category = createColumn(
		"category", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> EncNum = createColumn(
		"EncNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> chartNum = createColumn(
		"chartNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> name = createColumn(
		"name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> scale = createColumn(
		"scale", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, Date> Dpub = createColumn(
		"Dpub", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

	public final Column<OcEncTable, String> ENC = createColumn(
		"ENC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	public final Column<OcEncTable, String> LongFrom = createColumn(
		"LongFrom", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> LatFrom = createColumn(
		"LatFrom", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> LatTo = createColumn(
		"LatTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> LongTo = createColumn(
		"LongTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<OcEncTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private OcEncTable() {
		super("nho_oc_enc", OcEncTable::new);
	}

}