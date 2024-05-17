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
 * The table class for the &quot;nho_nautical_publication&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublication
 * @generated
 */
public class NauticalPublicationTable
	extends BaseTable<NauticalPublicationTable> {

	public static final NauticalPublicationTable INSTANCE =
		new NauticalPublicationTable();

	public final Column<NauticalPublicationTable, Long> nauticalPublicationId =
		createColumn(
			"nauticalPublicationId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<NauticalPublicationTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> name = createColumn(
		"name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> description =
		createColumn(
			"description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> details =
		createColumn(
			"details", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> pubNum = createColumn(
		"pubNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> edition =
		createColumn(
			"edition", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String>
		statusInNauticalPublication = createColumn(
			"statusInNauticalPublication", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<NauticalPublicationTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private NauticalPublicationTable() {
		super("nho_nautical_publication", NauticalPublicationTable::new);
	}

}