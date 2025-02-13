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
 * The table class for the &quot;nho_registration_form&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationForm
 * @generated
 */
public class RegistrationFormTable extends BaseTable<RegistrationFormTable> {

	public static final RegistrationFormTable INSTANCE =
		new RegistrationFormTable();

	public final Column<RegistrationFormTable, Long> registrationFormId =
		createColumn(
			"registrationFormId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<RegistrationFormTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> nameOfTheShip =
		createColumn(
			"nameOfTheShip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> address = createColumn(
		"address", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> emailAddress =
		createColumn(
			"emailAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> mobileNumber =
		createColumn(
			"mobileNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> registrationNumber =
		createColumn(
			"registrationNumber", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<RegistrationFormTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private RegistrationFormTable() {
		super("nho_registration_form", RegistrationFormTable::new);
	}

}