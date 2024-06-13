/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.StringUtil;

import com.nho.service.exception.NoSuchIntmChartIntException;
import com.nho.service.model.IntmChartInt;
import com.nho.service.model.IntmChartIntTable;
import com.nho.service.model.impl.IntmChartIntImpl;
import com.nho.service.model.impl.IntmChartIntModelImpl;
import com.nho.service.service.persistence.IntmChartIntPersistence;
import com.nho.service.service.persistence.IntmChartIntUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the intm chart int service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IntmChartIntPersistence.class)
public class IntmChartIntPersistenceImpl
	extends BasePersistenceImpl<IntmChartInt>
	implements IntmChartIntPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IntmChartIntUtil</code> to access the intm chart int persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IntmChartIntImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBygetIntChartData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIntChartData_byStatus;
	private FinderPath _finderPathCountBygetIntChartData_byStatus;

	/**
	 * Returns all the intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm chart ints
	 */
	@Override
	public List<IntmChartInt> findBygetIntChartData_byStatus(String status) {
		return findBygetIntChartData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @return the range of matching intm chart ints
	 */
	@Override
	public List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end) {

		return findBygetIntChartData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chart ints
	 */
	@Override
	public List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmChartInt> orderByComparator) {

		return findBygetIntChartData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chart ints
	 */
	@Override
	public List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmChartInt> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIntChartData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIntChartData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IntmChartInt> list = null;

		if (useFinderCache) {
			list = (List<IntmChartInt>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IntmChartInt intmChartInt : list) {
					if (!status.equals(intmChartInt.getStatus())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_INTMCHARTINT_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IntmChartIntModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
				}

				list = (List<IntmChartInt>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt findBygetIntChartData_byStatus_First(
			String status, OrderByComparator<IntmChartInt> orderByComparator)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = fetchBygetIntChartData_byStatus_First(
			status, orderByComparator);

		if (intmChartInt != null) {
			return intmChartInt;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmChartIntException(sb.toString());
	}

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_byStatus_First(
		String status, OrderByComparator<IntmChartInt> orderByComparator) {

		List<IntmChartInt> list = findBygetIntChartData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt findBygetIntChartData_byStatus_Last(
			String status, OrderByComparator<IntmChartInt> orderByComparator)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = fetchBygetIntChartData_byStatus_Last(
			status, orderByComparator);

		if (intmChartInt != null) {
			return intmChartInt;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmChartIntException(sb.toString());
	}

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_byStatus_Last(
		String status, OrderByComparator<IntmChartInt> orderByComparator) {

		int count = countBygetIntChartData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IntmChartInt> list = findBygetIntChartData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm chart ints before and after the current intm chart int in the ordered set where status = &#63;.
	 *
	 * @param intmChartIntId the primary key of the current intm chart int
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt[] findBygetIntChartData_byStatus_PrevAndNext(
			long intmChartIntId, String status,
			OrderByComparator<IntmChartInt> orderByComparator)
		throws NoSuchIntmChartIntException {

		status = Objects.toString(status, "");

		IntmChartInt intmChartInt = findByPrimaryKey(intmChartIntId);

		Session session = null;

		try {
			session = openSession();

			IntmChartInt[] array = new IntmChartIntImpl[3];

			array[0] = getBygetIntChartData_byStatus_PrevAndNext(
				session, intmChartInt, status, orderByComparator, true);

			array[1] = intmChartInt;

			array[2] = getBygetIntChartData_byStatus_PrevAndNext(
				session, intmChartInt, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IntmChartInt getBygetIntChartData_byStatus_PrevAndNext(
		Session session, IntmChartInt intmChartInt, String status,
		OrderByComparator<IntmChartInt> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INTMCHARTINT_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(IntmChartIntModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindStatus) {
			queryPos.add(status);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(intmChartInt)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IntmChartInt> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm chart ints where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetIntChartData_byStatus(String status) {
		for (IntmChartInt intmChartInt :
				findBygetIntChartData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(intmChartInt);
		}
	}

	/**
	 * Returns the number of intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm chart ints
	 */
	@Override
	public int countBygetIntChartData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath = _finderPathCountBygetIntChartData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMCHARTINT_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_2 =
			"intmChartInt.status = ?";

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_BYSTATUS_STATUS_3 =
			"(intmChartInt.status IS NULL OR intmChartInt.status = '')";

	private FinderPath _finderPathFetchBygetIntChartData_chartNum;
	private FinderPath _finderPathCountBygetIntChartData_chartNum;

	/**
	 * Returns the intm chart int where chartNum = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt findBygetIntChartData_chartNum(String chartNum)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = fetchBygetIntChartData_chartNum(chartNum);

		if (intmChartInt == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("chartNum=");
			sb.append(chartNum);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIntmChartIntException(sb.toString());
		}

		return intmChartInt;
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_chartNum(String chartNum) {
		return fetchBygetIntChartData_chartNum(chartNum, true);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_chartNum(
		String chartNum, boolean useFinderCache) {

		chartNum = Objects.toString(chartNum, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {chartNum};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetIntChartData_chartNum, finderArgs, this);
		}

		if (result instanceof IntmChartInt) {
			IntmChartInt intmChartInt = (IntmChartInt)result;

			if (!Objects.equals(chartNum, intmChartInt.getChartNum())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INTMCHARTINT_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				List<IntmChartInt> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetIntChartData_chartNum,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {chartNum};
							}

							_log.warn(
								"IntmChartIntPersistenceImpl.fetchBygetIntChartData_chartNum(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IntmChartInt intmChartInt = list.get(0);

					result = intmChartInt;

					cacheResult(intmChartInt);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (IntmChartInt)result;
		}
	}

	/**
	 * Removes the intm chart int where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the intm chart int that was removed
	 */
	@Override
	public IntmChartInt removeBygetIntChartData_chartNum(String chartNum)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = findBygetIntChartData_chartNum(chartNum);

		return remove(intmChartInt);
	}

	/**
	 * Returns the number of intm chart ints where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching intm chart ints
	 */
	@Override
	public int countBygetIntChartData_chartNum(String chartNum) {
		chartNum = Objects.toString(chartNum, "");

		FinderPath finderPath = _finderPathCountBygetIntChartData_chartNum;

		Object[] finderArgs = new Object[] {chartNum};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMCHARTINT_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_2 =
			"intmChartInt.chartNum = ?";

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUM_CHARTNUM_3 =
			"(intmChartInt.chartNum IS NULL OR intmChartInt.chartNum = '')";

	private FinderPath _finderPathFetchBygetIntChartData_chartNumStatus;
	private FinderPath _finderPathCountBygetIntChartData_chartNumStatus;

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt findBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = fetchBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);

		if (intmChartInt == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("chartNum=");
			sb.append(chartNum);

			sb.append(", statusInChartInt=");
			sb.append(statusInChartInt);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIntmChartIntException(sb.toString());
		}

		return intmChartInt;
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt) {

		return fetchBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt, true);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	@Override
	public IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt, boolean useFinderCache) {

		chartNum = Objects.toString(chartNum, "");
		statusInChartInt = Objects.toString(statusInChartInt, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {chartNum, statusInChartInt};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetIntChartData_chartNumStatus, finderArgs,
				this);
		}

		if (result instanceof IntmChartInt) {
			IntmChartInt intmChartInt = (IntmChartInt)result;

			if (!Objects.equals(chartNum, intmChartInt.getChartNum()) ||
				!Objects.equals(
					statusInChartInt, intmChartInt.getStatusInChartInt())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_INTMCHARTINT_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_2);
			}

			boolean bindStatusInChartInt = false;

			if (statusInChartInt.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_3);
			}
			else {
				bindStatusInChartInt = true;

				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				if (bindStatusInChartInt) {
					queryPos.add(statusInChartInt);
				}

				List<IntmChartInt> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetIntChartData_chartNumStatus,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {
									chartNum, statusInChartInt
								};
							}

							_log.warn(
								"IntmChartIntPersistenceImpl.fetchBygetIntChartData_chartNumStatus(String, String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IntmChartInt intmChartInt = list.get(0);

					result = intmChartInt;

					cacheResult(intmChartInt);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (IntmChartInt)result;
		}
	}

	/**
	 * Removes the intm chart int where chartNum = &#63; and statusInChartInt = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the intm chart int that was removed
	 */
	@Override
	public IntmChartInt removeBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = findBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);

		return remove(intmChartInt);
	}

	/**
	 * Returns the number of intm chart ints where chartNum = &#63; and statusInChartInt = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the number of matching intm chart ints
	 */
	@Override
	public int countBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt) {

		chartNum = Objects.toString(chartNum, "");
		statusInChartInt = Objects.toString(statusInChartInt, "");

		FinderPath finderPath =
			_finderPathCountBygetIntChartData_chartNumStatus;

		Object[] finderArgs = new Object[] {chartNum, statusInChartInt};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_INTMCHARTINT_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_2);
			}

			boolean bindStatusInChartInt = false;

			if (statusInChartInt.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_3);
			}
			else {
				bindStatusInChartInt = true;

				sb.append(
					_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				if (bindStatusInChartInt) {
					queryPos.add(statusInChartInt);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_2 =
			"intmChartInt.chartNum = ? AND ";

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_CHARTNUM_3 =
			"(intmChartInt.chartNum IS NULL OR intmChartInt.chartNum = '') AND ";

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_2 =
			"intmChartInt.statusInChartInt = ?";

	private static final String
		_FINDER_COLUMN_GETINTCHARTDATA_CHARTNUMSTATUS_STATUSINCHARTINT_3 =
			"(intmChartInt.statusInChartInt IS NULL OR intmChartInt.statusInChartInt = '')";

	public IntmChartIntPersistenceImpl() {
		setModelClass(IntmChartInt.class);

		setModelImplClass(IntmChartIntImpl.class);
		setModelPKClass(long.class);

		setTable(IntmChartIntTable.INSTANCE);
	}

	/**
	 * Caches the intm chart int in the entity cache if it is enabled.
	 *
	 * @param intmChartInt the intm chart int
	 */
	@Override
	public void cacheResult(IntmChartInt intmChartInt) {
		entityCache.putResult(
			IntmChartIntImpl.class, intmChartInt.getPrimaryKey(), intmChartInt);

		finderCache.putResult(
			_finderPathFetchBygetIntChartData_chartNum,
			new Object[] {intmChartInt.getChartNum()}, intmChartInt);

		finderCache.putResult(
			_finderPathFetchBygetIntChartData_chartNumStatus,
			new Object[] {
				intmChartInt.getChartNum(), intmChartInt.getStatusInChartInt()
			},
			intmChartInt);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the intm chart ints in the entity cache if it is enabled.
	 *
	 * @param intmChartInts the intm chart ints
	 */
	@Override
	public void cacheResult(List<IntmChartInt> intmChartInts) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (intmChartInts.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IntmChartInt intmChartInt : intmChartInts) {
			if (entityCache.getResult(
					IntmChartIntImpl.class, intmChartInt.getPrimaryKey()) ==
						null) {

				cacheResult(intmChartInt);
			}
		}
	}

	/**
	 * Clears the cache for all intm chart ints.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IntmChartIntImpl.class);

		finderCache.clearCache(IntmChartIntImpl.class);
	}

	/**
	 * Clears the cache for the intm chart int.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IntmChartInt intmChartInt) {
		entityCache.removeResult(IntmChartIntImpl.class, intmChartInt);
	}

	@Override
	public void clearCache(List<IntmChartInt> intmChartInts) {
		for (IntmChartInt intmChartInt : intmChartInts) {
			entityCache.removeResult(IntmChartIntImpl.class, intmChartInt);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IntmChartIntImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IntmChartIntImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IntmChartIntModelImpl intmChartIntModelImpl) {

		Object[] args = new Object[] {intmChartIntModelImpl.getChartNum()};

		finderCache.putResult(
			_finderPathCountBygetIntChartData_chartNum, args, Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetIntChartData_chartNum, args,
			intmChartIntModelImpl);

		args = new Object[] {
			intmChartIntModelImpl.getChartNum(),
			intmChartIntModelImpl.getStatusInChartInt()
		};

		finderCache.putResult(
			_finderPathCountBygetIntChartData_chartNumStatus, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetIntChartData_chartNumStatus, args,
			intmChartIntModelImpl);
	}

	/**
	 * Creates a new intm chart int with the primary key. Does not add the intm chart int to the database.
	 *
	 * @param intmChartIntId the primary key for the new intm chart int
	 * @return the new intm chart int
	 */
	@Override
	public IntmChartInt create(long intmChartIntId) {
		IntmChartInt intmChartInt = new IntmChartIntImpl();

		intmChartInt.setNew(true);
		intmChartInt.setPrimaryKey(intmChartIntId);

		intmChartInt.setCompanyId(CompanyThreadLocal.getCompanyId());

		return intmChartInt;
	}

	/**
	 * Removes the intm chart int with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int that was removed
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt remove(long intmChartIntId)
		throws NoSuchIntmChartIntException {

		return remove((Serializable)intmChartIntId);
	}

	/**
	 * Removes the intm chart int with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the intm chart int
	 * @return the intm chart int that was removed
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt remove(Serializable primaryKey)
		throws NoSuchIntmChartIntException {

		Session session = null;

		try {
			session = openSession();

			IntmChartInt intmChartInt = (IntmChartInt)session.get(
				IntmChartIntImpl.class, primaryKey);

			if (intmChartInt == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIntmChartIntException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(intmChartInt);
		}
		catch (NoSuchIntmChartIntException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected IntmChartInt removeImpl(IntmChartInt intmChartInt) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(intmChartInt)) {
				intmChartInt = (IntmChartInt)session.get(
					IntmChartIntImpl.class, intmChartInt.getPrimaryKeyObj());
			}

			if (intmChartInt != null) {
				session.delete(intmChartInt);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (intmChartInt != null) {
			clearCache(intmChartInt);
		}

		return intmChartInt;
	}

	@Override
	public IntmChartInt updateImpl(IntmChartInt intmChartInt) {
		boolean isNew = intmChartInt.isNew();

		if (!(intmChartInt instanceof IntmChartIntModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(intmChartInt.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					intmChartInt);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in intmChartInt proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IntmChartInt implementation " +
					intmChartInt.getClass());
		}

		IntmChartIntModelImpl intmChartIntModelImpl =
			(IntmChartIntModelImpl)intmChartInt;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (intmChartInt.getCreateDate() == null)) {
			if (serviceContext == null) {
				intmChartInt.setCreateDate(date);
			}
			else {
				intmChartInt.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!intmChartIntModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				intmChartInt.setModifiedDate(date);
			}
			else {
				intmChartInt.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(intmChartInt);
			}
			else {
				intmChartInt = (IntmChartInt)session.merge(intmChartInt);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IntmChartIntImpl.class, intmChartIntModelImpl, false, true);

		cacheUniqueFindersCache(intmChartIntModelImpl);

		if (isNew) {
			intmChartInt.setNew(false);
		}

		intmChartInt.resetOriginalValues();

		return intmChartInt;
	}

	/**
	 * Returns the intm chart int with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the intm chart int
	 * @return the intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIntmChartIntException {

		IntmChartInt intmChartInt = fetchByPrimaryKey(primaryKey);

		if (intmChartInt == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIntmChartIntException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return intmChartInt;
	}

	/**
	 * Returns the intm chart int with the primary key or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt findByPrimaryKey(long intmChartIntId)
		throws NoSuchIntmChartIntException {

		return findByPrimaryKey((Serializable)intmChartIntId);
	}

	/**
	 * Returns the intm chart int with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int, or <code>null</code> if a intm chart int with the primary key could not be found
	 */
	@Override
	public IntmChartInt fetchByPrimaryKey(long intmChartIntId) {
		return fetchByPrimaryKey((Serializable)intmChartIntId);
	}

	/**
	 * Returns all the intm chart ints.
	 *
	 * @return the intm chart ints
	 */
	@Override
	public List<IntmChartInt> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @return the range of intm chart ints
	 */
	@Override
	public List<IntmChartInt> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm chart ints
	 */
	@Override
	public List<IntmChartInt> findAll(
		int start, int end, OrderByComparator<IntmChartInt> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm chart ints
	 */
	@Override
	public List<IntmChartInt> findAll(
		int start, int end, OrderByComparator<IntmChartInt> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<IntmChartInt> list = null;

		if (useFinderCache) {
			list = (List<IntmChartInt>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INTMCHARTINT);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INTMCHARTINT;

				sql = sql.concat(IntmChartIntModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IntmChartInt>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the intm chart ints from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IntmChartInt intmChartInt : findAll()) {
			remove(intmChartInt);
		}
	}

	/**
	 * Returns the number of intm chart ints.
	 *
	 * @return the number of intm chart ints
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INTMCHARTINT);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "intmChartIntId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INTMCHARTINT;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IntmChartIntModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the intm chart int persistence.
	 */
	@Activate
	public void activate() {
		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindBygetIntChartData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIntChartData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetIntChartData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIntChartData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetIntChartData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntChartData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathFetchBygetIntChartData_chartNum = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetIntChartData_chartNum",
			new String[] {String.class.getName()}, new String[] {"chartNum"},
			true);

		_finderPathCountBygetIntChartData_chartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntChartData_chartNum",
			new String[] {String.class.getName()}, new String[] {"chartNum"},
			false);

		_finderPathFetchBygetIntChartData_chartNumStatus = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetIntChartData_chartNumStatus",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"chartNum", "statusInChartInt"}, true);

		_finderPathCountBygetIntChartData_chartNumStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntChartData_chartNumStatus",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"chartNum", "statusInChartInt"}, false);

		IntmChartIntUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IntmChartIntUtil.setPersistence(null);

		entityCache.removeCache(IntmChartIntImpl.class.getName());
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_INTMCHARTINT =
		"SELECT intmChartInt FROM IntmChartInt intmChartInt";

	private static final String _SQL_SELECT_INTMCHARTINT_WHERE =
		"SELECT intmChartInt FROM IntmChartInt intmChartInt WHERE ";

	private static final String _SQL_COUNT_INTMCHARTINT =
		"SELECT COUNT(intmChartInt) FROM IntmChartInt intmChartInt";

	private static final String _SQL_COUNT_INTMCHARTINT_WHERE =
		"SELECT COUNT(intmChartInt) FROM IntmChartInt intmChartInt WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "intmChartInt.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IntmChartInt exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IntmChartInt exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IntmChartIntPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}