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
 * The table class for the &quot;nho_abridged_hydro_note&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNote
 * @generated
 */
public class AbridgedHydrographicNoteTable
	extends BaseTable<AbridgedHydrographicNoteTable> {

	public static final AbridgedHydrographicNoteTable INSTANCE =
		new AbridgedHydrographicNoteTable();

	public final Column<AbridgedHydrographicNoteTable, Long>
		abridgedHydrographicNoteId = createColumn(
			"abridgedHydrographicNoteId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<AbridgedHydrographicNoteTable, Long> groupId =
		createColumn("groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, Long> userId =
		createColumn("userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> generalLocality =
		createColumn(
			"generalLocality", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> chartAffected =
		createColumn(
			"chartAffected", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> editionNumber =
		createColumn(
			"editionNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> EncAffected =
		createColumn(
			"EncAffected", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String>
		latestUpdateHeld = createColumn(
			"latestUpdateHeld", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String>
		dateTimeOfObservation = createColumn(
			"dateTimeOfObservation", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String>
		detailsOfChanges = createColumn(
			"detailsOfChanges", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String>
		positionOfDangerLatitude = createColumn(
			"positionOfDangerLatitude", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String>
		positionOfDangerLongitude = createColumn(
			"positionOfDangerLongitude", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> datum =
		createColumn("datum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> nameAndAddress =
		createColumn(
			"nameAndAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> faxNum =
		createColumn(
			"faxNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> email =
		createColumn("email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AbridgedHydrographicNoteTable, String> phoneNumber =
		createColumn(
			"phoneNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private AbridgedHydrographicNoteTable() {
		super("nho_abridged_hydro_note", AbridgedHydrographicNoteTable::new);
	}

}