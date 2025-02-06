/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.model.BaseModel;

import com.nho.service.model.IndiaWinsTAndPNoticesTable;
import com.nho.service.model.impl.IndiaWinsTAndPNoticesImpl;
import com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;

/**
 * The arguments resolver class for retrieving value from IndiaWinsTAndPNotices.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	property = {
		"class.name=com.nho.service.model.impl.IndiaWinsTAndPNoticesImpl",
		"table.name=nho_india_wins_t_and_p_notice"
	},
	service = ArgumentsResolver.class
)
public class IndiaWinsTAndPNoticesModelArgumentsResolver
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

		IndiaWinsTAndPNoticesModelImpl indiaWinsTAndPNoticesModelImpl =
			(IndiaWinsTAndPNoticesModelImpl)baseModel;

		long columnBitmask = indiaWinsTAndPNoticesModelImpl.getColumnBitmask();

		if (!checkColumn || (columnBitmask == 0)) {
			return _getValue(
				indiaWinsTAndPNoticesModelImpl, columnNames, original);
		}

		Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
			finderPath);

		if (finderPathColumnBitmask == null) {
			finderPathColumnBitmask = 0L;

			for (String columnName : columnNames) {
				finderPathColumnBitmask |=
					indiaWinsTAndPNoticesModelImpl.getColumnBitmask(columnName);
			}

			if (finderPath.isBaseModelResult() &&
				(IndiaWinsTAndPNoticesPersistenceImpl.
					FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION ==
						finderPath.getCacheName())) {

				finderPathColumnBitmask |= _ORDER_BY_COLUMNS_BITMASK;
			}

			_finderPathColumnBitmasksCache.put(
				finderPath, finderPathColumnBitmask);
		}

		if ((columnBitmask & finderPathColumnBitmask) != 0) {
			return _getValue(
				indiaWinsTAndPNoticesModelImpl, columnNames, original);
		}

		return null;
	}

	@Override
	public String getClassName() {
		return IndiaWinsTAndPNoticesImpl.class.getName();
	}

	@Override
	public String getTableName() {
		return IndiaWinsTAndPNoticesTable.INSTANCE.getTableName();
	}

	private static Object[] _getValue(
		IndiaWinsTAndPNoticesModelImpl indiaWinsTAndPNoticesModelImpl,
		String[] columnNames, boolean original) {

		Object[] arguments = new Object[columnNames.length];

		for (int i = 0; i < arguments.length; i++) {
			String columnName = columnNames[i];

			if (original) {
				arguments[i] =
					indiaWinsTAndPNoticesModelImpl.getColumnOriginalValue(
						columnName);
			}
			else {
				arguments[i] = indiaWinsTAndPNoticesModelImpl.getColumnValue(
					columnName);
			}
		}

		return arguments;
	}

	private static final Map<FinderPath, Long> _finderPathColumnBitmasksCache =
		new ConcurrentHashMap<>();

	private static final long _ORDER_BY_COLUMNS_BITMASK;

	static {
		long orderByColumnsBitmask = 0;

		orderByColumnsBitmask |=
			IndiaWinsTAndPNoticesModelImpl.getColumnBitmask("createDate");

		_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
	}

}