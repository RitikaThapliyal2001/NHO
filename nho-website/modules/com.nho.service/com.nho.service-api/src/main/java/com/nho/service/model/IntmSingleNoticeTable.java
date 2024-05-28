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
 * The table class for the &quot;nho_Intm_single_notice&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNotice
 * @generated
 */
public class IntmSingleNoticeTable extends BaseTable<IntmSingleNoticeTable> {

	public static final IntmSingleNoticeTable INSTANCE =
		new IntmSingleNoticeTable();

	public final Column<IntmSingleNoticeTable, Long> intmSingleNoticeId =
		createColumn(
			"intmSingleNoticeId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<IntmSingleNoticeTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, Long> intmMonthlyReportId =
		createColumn(
			"intmMonthlyReportId", Long.class, Types.BIGINT,
			Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> edition = createColumn(
		"edition", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> year = createColumn(
		"year", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> noticeNum = createColumn(
		"noticeNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> chartNum = createColumn(
		"chartNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> PAndT = createColumn(
		"PAndT", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> oldNoticeNum =
		createColumn(
			"oldNoticeNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<IntmSingleNoticeTable, String> fileEntryId =
		createColumn(
			"fileEntryId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private IntmSingleNoticeTable() {
		super("nho_Intm_single_notice", IntmSingleNoticeTable::new);
	}

}