/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.model.BaseModel;

import com.nho.service.model.IndiaWinsNavtexAddTable;
import com.nho.service.model.impl.IndiaWinsNavtexAddImpl;
import com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;

/**
 * The arguments resolver class for retrieving value from IndiaWinsNavtexAdd.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	property = {
		"class.name=com.nho.service.model.impl.IndiaWinsNavtexAddImpl",
		"table.name=nho_india_wins_navtex_Add"
	},
	service = ArgumentsResolver.class
)
public class IndiaWinsNavtexAddModelArgumentsResolver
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

		IndiaWinsNavtexAddModelImpl indiaWinsNavtexAddModelImpl =
			(IndiaWinsNavtexAddModelImpl)baseModel;

		long columnBitmask = indiaWinsNavtexAddModelImpl.getColumnBitmask();

		if (!checkColumn || (columnBitmask == 0)) {
			return _getValue(
				indiaWinsNavtexAddModelImpl, columnNames, original);
		}

		Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
			finderPath);

		if (finderPathColumnBitmask == null) {
			finderPathColumnBitmask = 0L;

			for (String columnName : columnNames) {
				finderPathColumnBitmask |=
					indiaWinsNavtexAddModelImpl.getColumnBitmask(columnName);
			}

			_finderPathColumnBitmasksCache.put(
				finderPath, finderPathColumnBitmask);
		}

		if ((columnBitmask & finderPathColumnBitmask) != 0) {
			return _getValue(
				indiaWinsNavtexAddModelImpl, columnNames, original);
		}

		return null;
	}

	@Override
	public String getClassName() {
		return IndiaWinsNavtexAddImpl.class.getName();
	}

	@Override
	public String getTableName() {
		return IndiaWinsNavtexAddTable.INSTANCE.getTableName();
	}

	private static Object[] _getValue(
		IndiaWinsNavtexAddModelImpl indiaWinsNavtexAddModelImpl,
		String[] columnNames, boolean original) {

		Object[] arguments = new Object[columnNames.length];

		for (int i = 0; i < arguments.length; i++) {
			String columnName = columnNames[i];

			if (original) {
				arguments[i] =
					indiaWinsNavtexAddModelImpl.getColumnOriginalValue(
						columnName);
			}
			else {
				arguments[i] = indiaWinsNavtexAddModelImpl.getColumnValue(
					columnName);
			}
		}

		return arguments;
	}

	private static final Map<FinderPath, Long> _finderPathColumnBitmasksCache =
		new ConcurrentHashMap<>();

}