/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.model.BaseModel;

import com.nho.service.model.IndiawinsNavareaAddTable;
import com.nho.service.model.impl.IndiawinsNavareaAddImpl;
import com.nho.service.model.impl.IndiawinsNavareaAddModelImpl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;

/**
 * The arguments resolver class for retrieving value from IndiawinsNavareaAdd.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	property = {
		"class.name=com.nho.service.model.impl.IndiawinsNavareaAddImpl",
		"table.name=nho_india_wins_navarea_add"
	},
	service = ArgumentsResolver.class
)
public class IndiawinsNavareaAddModelArgumentsResolver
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

		IndiawinsNavareaAddModelImpl indiawinsNavareaAddModelImpl =
			(IndiawinsNavareaAddModelImpl)baseModel;

		long columnBitmask = indiawinsNavareaAddModelImpl.getColumnBitmask();

		if (!checkColumn || (columnBitmask == 0)) {
			return _getValue(
				indiawinsNavareaAddModelImpl, columnNames, original);
		}

		Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
			finderPath);

		if (finderPathColumnBitmask == null) {
			finderPathColumnBitmask = 0L;

			for (String columnName : columnNames) {
				finderPathColumnBitmask |=
					indiawinsNavareaAddModelImpl.getColumnBitmask(columnName);
			}

			_finderPathColumnBitmasksCache.put(
				finderPath, finderPathColumnBitmask);
		}

		if ((columnBitmask & finderPathColumnBitmask) != 0) {
			return _getValue(
				indiawinsNavareaAddModelImpl, columnNames, original);
		}

		return null;
	}

	@Override
	public String getClassName() {
		return IndiawinsNavareaAddImpl.class.getName();
	}

	@Override
	public String getTableName() {
		return IndiawinsNavareaAddTable.INSTANCE.getTableName();
	}

	private static Object[] _getValue(
		IndiawinsNavareaAddModelImpl indiawinsNavareaAddModelImpl,
		String[] columnNames, boolean original) {

		Object[] arguments = new Object[columnNames.length];

		for (int i = 0; i < arguments.length; i++) {
			String columnName = columnNames[i];

			if (original) {
				arguments[i] =
					indiawinsNavareaAddModelImpl.getColumnOriginalValue(
						columnName);
			}
			else {
				arguments[i] = indiawinsNavareaAddModelImpl.getColumnValue(
					columnName);
			}
		}

		return arguments;
	}

	private static final Map<FinderPath, Long> _finderPathColumnBitmasksCache =
		new ConcurrentHashMap<>();

}