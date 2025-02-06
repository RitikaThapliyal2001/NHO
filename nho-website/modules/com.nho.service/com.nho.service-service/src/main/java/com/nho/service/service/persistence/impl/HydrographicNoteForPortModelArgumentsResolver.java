/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.model.BaseModel;

import com.nho.service.model.HydrographicNoteForPortTable;
import com.nho.service.model.impl.HydrographicNoteForPortImpl;
import com.nho.service.model.impl.HydrographicNoteForPortModelImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.osgi.service.component.annotations.Component;

/**
 * The arguments resolver class for retrieving value from HydrographicNoteForPort.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	property = {
		"class.name=com.nho.service.model.impl.HydrographicNoteForPortImpl",
		"table.name=nho_hydrographic_note_for_port"
	},
	service = ArgumentsResolver.class
)
public class HydrographicNoteForPortModelArgumentsResolver
	implements ArgumentsResolver {

	@Override
	public Object[] getArguments(
		FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn,
		boolean original) {

		String[] columnNames = finderPath.getColumnNames();

		if ((columnNames == null) || (columnNames.length == 0)) {
			if (baseModel.isNew()) {
				return new Object[0];
			}

			return null;
		}

		HydrographicNoteForPortModelImpl hydrographicNoteForPortModelImpl =
			(HydrographicNoteForPortModelImpl)baseModel;

		if (!checkColumn ||
			_hasModifiedColumns(
				hydrographicNoteForPortModelImpl, columnNames) ||
			_hasModifiedColumns(
				hydrographicNoteForPortModelImpl, _ORDER_BY_COLUMNS)) {

			return _getValue(
				hydrographicNoteForPortModelImpl, columnNames, original);
		}

		return null;
	}

	@Override
	public String getClassName() {
		return HydrographicNoteForPortImpl.class.getName();
	}

	@Override
	public String getTableName() {
		return HydrographicNoteForPortTable.INSTANCE.getTableName();
	}

	private static Object[] _getValue(
		HydrographicNoteForPortModelImpl hydrographicNoteForPortModelImpl,
		String[] columnNames, boolean original) {

		Object[] arguments = new Object[columnNames.length];

		for (int i = 0; i < arguments.length; i++) {
			String columnName = columnNames[i];

			if (original) {
				arguments[i] =
					hydrographicNoteForPortModelImpl.getColumnOriginalValue(
						columnName);
			}
			else {
				arguments[i] = hydrographicNoteForPortModelImpl.getColumnValue(
					columnName);
			}
		}

		return arguments;
	}

	private static boolean _hasModifiedColumns(
		HydrographicNoteForPortModelImpl hydrographicNoteForPortModelImpl,
		String[] columnNames) {

		if (columnNames.length == 0) {
			return false;
		}

		for (String columnName : columnNames) {
			if (!Objects.equals(
					hydrographicNoteForPortModelImpl.getColumnOriginalValue(
						columnName),
					hydrographicNoteForPortModelImpl.getColumnValue(
						columnName))) {

				return true;
			}
		}

		return false;
	}

	private static final String[] _ORDER_BY_COLUMNS;

	static {
		List<String> orderByColumns = new ArrayList<String>();

		orderByColumns.add("createDate");

		_ORDER_BY_COLUMNS = orderByColumns.toArray(new String[0]);
	}

}