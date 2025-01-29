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
 * The table class for the &quot;nho_hydrographic_note_ih&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIh
 * @generated
 */
public class HydrographicNoteIhTable
	extends BaseTable<HydrographicNoteIhTable> {

	public static final HydrographicNoteIhTable INSTANCE =
		new HydrographicNoteIhTable();

	public final Column<HydrographicNoteIhTable, Long> hydrographicNoteIhId =
		createColumn(
			"hydrographicNoteIhId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<HydrographicNoteIhTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> date = createColumn(
		"date_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> refNumber =
		createColumn(
			"refNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> nameOfShip =
		createColumn(
			"nameOfShip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> address = createColumn(
		"address", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> telFaxEmailAddress =
		createColumn(
			"telFaxEmailAddress", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String>
		observationDataAndTime = createColumn(
			"observationDataAndTime", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String>
		objectOfChangesObserved = createColumn(
			"objectOfChangesObserved", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String>
		geographicalPositionLatitude = createColumn(
			"geographicalPositionLatitude", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String>
		geographicalPositionLongitude = createColumn(
			"geographicalPositionLongitude", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> positionMethod =
		createColumn(
			"positionMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> datumUsed =
		createColumn(
			"datumUsed", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> chartsAffected =
		createColumn(
			"chartsAffected", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> encsAffected =
		createColumn(
			"encsAffected", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> latestEditionOfIndian =
		createColumn(
			"latestEditionOfIndian", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> tracingPlotPhotograph =
		createColumn(
			"tracingPlotPhotograph", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> latestUpdateDiskHeld =
		createColumn(
			"latestUpdateDiskHeld", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String>
		publicationAffectedEdition = createColumn(
			"publicationAffectedEdition", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> pageNum = createColumn(
		"pageNum", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> publicationAffected =
		createColumn(
			"publicationAffected", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> detailsOfDocuments =
		createColumn(
			"detailsOfDocuments", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> details = createColumn(
		"details", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteIhTable, String> limitationsReporting =
		createColumn(
			"limitationsReporting", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);

	private HydrographicNoteIhTable() {
		super("nho_hydrographic_note_ih", HydrographicNoteIhTable::new);
	}

}