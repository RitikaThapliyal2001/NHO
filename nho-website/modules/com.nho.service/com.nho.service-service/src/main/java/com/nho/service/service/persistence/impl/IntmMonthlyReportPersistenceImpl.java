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

import com.nho.service.exception.NoSuchIntmMonthlyReportException;
import com.nho.service.model.IntmMonthlyReport;
import com.nho.service.model.IntmMonthlyReportTable;
import com.nho.service.model.impl.IntmMonthlyReportImpl;
import com.nho.service.model.impl.IntmMonthlyReportModelImpl;
import com.nho.service.service.persistence.IntmMonthlyReportPersistence;
import com.nho.service.service.persistence.IntmMonthlyReportUtil;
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
 * The persistence implementation for the intm monthly report service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IntmMonthlyReportPersistence.class)
public class IntmMonthlyReportPersistenceImpl
	extends BasePersistenceImpl<IntmMonthlyReport>
	implements IntmMonthlyReportPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IntmMonthlyReportUtil</code> to access the intm monthly report persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IntmMonthlyReportImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetIntMonthlyReportData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIntMonthlyReportData_byStatus;
	private FinderPath _finderPathCountBygetIntMonthlyReportData_byStatus;

	/**
	 * Returns all the intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findBygetIntMonthlyReportData_byStatus(
		String status) {

		return findBygetIntMonthlyReportData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @return the range of matching intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findBygetIntMonthlyReportData_byStatus(
		String status, int start, int end) {

		return findBygetIntMonthlyReportData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findBygetIntMonthlyReportData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return findBygetIntMonthlyReportData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findBygetIntMonthlyReportData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIntMonthlyReportData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIntMonthlyReportData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IntmMonthlyReport> list = null;

		if (useFinderCache) {
			list = (List<IntmMonthlyReport>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IntmMonthlyReport intmMonthlyReport : list) {
					if (!status.equals(intmMonthlyReport.getStatus())) {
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

			sb.append(_SQL_SELECT_INTMMONTHLYREPORT_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IntmMonthlyReportModelImpl.ORDER_BY_JPQL);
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

				list = (List<IntmMonthlyReport>)QueryUtil.list(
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
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport findBygetIntMonthlyReportData_byStatus_First(
			String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws NoSuchIntmMonthlyReportException {

		IntmMonthlyReport intmMonthlyReport =
			fetchBygetIntMonthlyReportData_byStatus_First(
				status, orderByComparator);

		if (intmMonthlyReport != null) {
			return intmMonthlyReport;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmMonthlyReportException(sb.toString());
	}

	/**
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byStatus_First(
		String status, OrderByComparator<IntmMonthlyReport> orderByComparator) {

		List<IntmMonthlyReport> list = findBygetIntMonthlyReportData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport findBygetIntMonthlyReportData_byStatus_Last(
			String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws NoSuchIntmMonthlyReportException {

		IntmMonthlyReport intmMonthlyReport =
			fetchBygetIntMonthlyReportData_byStatus_Last(
				status, orderByComparator);

		if (intmMonthlyReport != null) {
			return intmMonthlyReport;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmMonthlyReportException(sb.toString());
	}

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byStatus_Last(
		String status, OrderByComparator<IntmMonthlyReport> orderByComparator) {

		int count = countBygetIntMonthlyReportData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IntmMonthlyReport> list = findBygetIntMonthlyReportData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm monthly reports before and after the current intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param intmMonthlyReportId the primary key of the current intm monthly report
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport[]
			findBygetIntMonthlyReportData_byStatus_PrevAndNext(
				long intmMonthlyReportId, String status,
				OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws NoSuchIntmMonthlyReportException {

		status = Objects.toString(status, "");

		IntmMonthlyReport intmMonthlyReport = findByPrimaryKey(
			intmMonthlyReportId);

		Session session = null;

		try {
			session = openSession();

			IntmMonthlyReport[] array = new IntmMonthlyReportImpl[3];

			array[0] = getBygetIntMonthlyReportData_byStatus_PrevAndNext(
				session, intmMonthlyReport, status, orderByComparator, true);

			array[1] = intmMonthlyReport;

			array[2] = getBygetIntMonthlyReportData_byStatus_PrevAndNext(
				session, intmMonthlyReport, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IntmMonthlyReport
		getBygetIntMonthlyReportData_byStatus_PrevAndNext(
			Session session, IntmMonthlyReport intmMonthlyReport, String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator,
			boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INTMMONTHLYREPORT_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_2);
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
			sb.append(IntmMonthlyReportModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(
						intmMonthlyReport)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IntmMonthlyReport> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm monthly reports where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetIntMonthlyReportData_byStatus(String status) {
		for (IntmMonthlyReport intmMonthlyReport :
				findBygetIntMonthlyReportData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(intmMonthlyReport);
		}
	}

	/**
	 * Returns the number of intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm monthly reports
	 */
	@Override
	public int countBygetIntMonthlyReportData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath =
			_finderPathCountBygetIntMonthlyReportData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMMONTHLYREPORT_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_2 =
			"intmMonthlyReport.status = ?";

	private static final String
		_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYSTATUS_STATUS_3 =
			"(intmMonthlyReport.status IS NULL OR intmMonthlyReport.status = '')";

	private FinderPath _finderPathFetchBygetIntMonthlyReportData_byUserId;
	private FinderPath _finderPathCountBygetIntMonthlyReportData_byUserId;

	/**
	 * Returns the intm monthly report where userId = &#63; or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport findBygetIntMonthlyReportData_byUserId(long userId)
		throws NoSuchIntmMonthlyReportException {

		IntmMonthlyReport intmMonthlyReport =
			fetchBygetIntMonthlyReportData_byUserId(userId);

		if (intmMonthlyReport == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("userId=");
			sb.append(userId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIntmMonthlyReportException(sb.toString());
		}

		return intmMonthlyReport;
	}

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId) {

		return fetchBygetIntMonthlyReportData_byUserId(userId, true);
	}

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	@Override
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId, boolean useFinderCache) {

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {userId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetIntMonthlyReportData_byUserId, finderArgs,
				this);
		}

		if (result instanceof IntmMonthlyReport) {
			IntmMonthlyReport intmMonthlyReport = (IntmMonthlyReport)result;

			if (userId != intmMonthlyReport.getUserId()) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INTMMONTHLYREPORT_WHERE);

			sb.append(_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYUSERID_USERID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userId);

				List<IntmMonthlyReport> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetIntMonthlyReportData_byUserId,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {userId};
							}

							_log.warn(
								"IntmMonthlyReportPersistenceImpl.fetchBygetIntMonthlyReportData_byUserId(long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IntmMonthlyReport intmMonthlyReport = list.get(0);

					result = intmMonthlyReport;

					cacheResult(intmMonthlyReport);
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
			return (IntmMonthlyReport)result;
		}
	}

	/**
	 * Removes the intm monthly report where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the intm monthly report that was removed
	 */
	@Override
	public IntmMonthlyReport removeBygetIntMonthlyReportData_byUserId(
			long userId)
		throws NoSuchIntmMonthlyReportException {

		IntmMonthlyReport intmMonthlyReport =
			findBygetIntMonthlyReportData_byUserId(userId);

		return remove(intmMonthlyReport);
	}

	/**
	 * Returns the number of intm monthly reports where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching intm monthly reports
	 */
	@Override
	public int countBygetIntMonthlyReportData_byUserId(long userId) {
		FinderPath finderPath =
			_finderPathCountBygetIntMonthlyReportData_byUserId;

		Object[] finderArgs = new Object[] {userId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMMONTHLYREPORT_WHERE);

			sb.append(_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYUSERID_USERID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userId);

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
		_FINDER_COLUMN_GETINTMONTHLYREPORTDATA_BYUSERID_USERID_2 =
			"intmMonthlyReport.userId = ?";

	public IntmMonthlyReportPersistenceImpl() {
		setModelClass(IntmMonthlyReport.class);

		setModelImplClass(IntmMonthlyReportImpl.class);
		setModelPKClass(long.class);

		setTable(IntmMonthlyReportTable.INSTANCE);
	}

	/**
	 * Caches the intm monthly report in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReport the intm monthly report
	 */
	@Override
	public void cacheResult(IntmMonthlyReport intmMonthlyReport) {
		entityCache.putResult(
			IntmMonthlyReportImpl.class, intmMonthlyReport.getPrimaryKey(),
			intmMonthlyReport);

		finderCache.putResult(
			_finderPathFetchBygetIntMonthlyReportData_byUserId,
			new Object[] {intmMonthlyReport.getUserId()}, intmMonthlyReport);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the intm monthly reports in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReports the intm monthly reports
	 */
	@Override
	public void cacheResult(List<IntmMonthlyReport> intmMonthlyReports) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (intmMonthlyReports.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IntmMonthlyReport intmMonthlyReport : intmMonthlyReports) {
			if (entityCache.getResult(
					IntmMonthlyReportImpl.class,
					intmMonthlyReport.getPrimaryKey()) == null) {

				cacheResult(intmMonthlyReport);
			}
		}
	}

	/**
	 * Clears the cache for all intm monthly reports.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IntmMonthlyReportImpl.class);

		finderCache.clearCache(IntmMonthlyReportImpl.class);
	}

	/**
	 * Clears the cache for the intm monthly report.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IntmMonthlyReport intmMonthlyReport) {
		entityCache.removeResult(
			IntmMonthlyReportImpl.class, intmMonthlyReport);
	}

	@Override
	public void clearCache(List<IntmMonthlyReport> intmMonthlyReports) {
		for (IntmMonthlyReport intmMonthlyReport : intmMonthlyReports) {
			entityCache.removeResult(
				IntmMonthlyReportImpl.class, intmMonthlyReport);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IntmMonthlyReportImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IntmMonthlyReportImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IntmMonthlyReportModelImpl intmMonthlyReportModelImpl) {

		Object[] args = new Object[] {intmMonthlyReportModelImpl.getUserId()};

		finderCache.putResult(
			_finderPathCountBygetIntMonthlyReportData_byUserId, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetIntMonthlyReportData_byUserId, args,
			intmMonthlyReportModelImpl);
	}

	/**
	 * Creates a new intm monthly report with the primary key. Does not add the intm monthly report to the database.
	 *
	 * @param intmMonthlyReportId the primary key for the new intm monthly report
	 * @return the new intm monthly report
	 */
	@Override
	public IntmMonthlyReport create(long intmMonthlyReportId) {
		IntmMonthlyReport intmMonthlyReport = new IntmMonthlyReportImpl();

		intmMonthlyReport.setNew(true);
		intmMonthlyReport.setPrimaryKey(intmMonthlyReportId);

		intmMonthlyReport.setCompanyId(CompanyThreadLocal.getCompanyId());

		return intmMonthlyReport;
	}

	/**
	 * Removes the intm monthly report with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report that was removed
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport remove(long intmMonthlyReportId)
		throws NoSuchIntmMonthlyReportException {

		return remove((Serializable)intmMonthlyReportId);
	}

	/**
	 * Removes the intm monthly report with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the intm monthly report
	 * @return the intm monthly report that was removed
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport remove(Serializable primaryKey)
		throws NoSuchIntmMonthlyReportException {

		Session session = null;

		try {
			session = openSession();

			IntmMonthlyReport intmMonthlyReport =
				(IntmMonthlyReport)session.get(
					IntmMonthlyReportImpl.class, primaryKey);

			if (intmMonthlyReport == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIntmMonthlyReportException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(intmMonthlyReport);
		}
		catch (NoSuchIntmMonthlyReportException noSuchEntityException) {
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
	protected IntmMonthlyReport removeImpl(
		IntmMonthlyReport intmMonthlyReport) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(intmMonthlyReport)) {
				intmMonthlyReport = (IntmMonthlyReport)session.get(
					IntmMonthlyReportImpl.class,
					intmMonthlyReport.getPrimaryKeyObj());
			}

			if (intmMonthlyReport != null) {
				session.delete(intmMonthlyReport);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (intmMonthlyReport != null) {
			clearCache(intmMonthlyReport);
		}

		return intmMonthlyReport;
	}

	@Override
	public IntmMonthlyReport updateImpl(IntmMonthlyReport intmMonthlyReport) {
		boolean isNew = intmMonthlyReport.isNew();

		if (!(intmMonthlyReport instanceof IntmMonthlyReportModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(intmMonthlyReport.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					intmMonthlyReport);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in intmMonthlyReport proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IntmMonthlyReport implementation " +
					intmMonthlyReport.getClass());
		}

		IntmMonthlyReportModelImpl intmMonthlyReportModelImpl =
			(IntmMonthlyReportModelImpl)intmMonthlyReport;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (intmMonthlyReport.getCreateDate() == null)) {
			if (serviceContext == null) {
				intmMonthlyReport.setCreateDate(date);
			}
			else {
				intmMonthlyReport.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!intmMonthlyReportModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				intmMonthlyReport.setModifiedDate(date);
			}
			else {
				intmMonthlyReport.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(intmMonthlyReport);
			}
			else {
				intmMonthlyReport = (IntmMonthlyReport)session.merge(
					intmMonthlyReport);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IntmMonthlyReportImpl.class, intmMonthlyReportModelImpl, false,
			true);

		cacheUniqueFindersCache(intmMonthlyReportModelImpl);

		if (isNew) {
			intmMonthlyReport.setNew(false);
		}

		intmMonthlyReport.resetOriginalValues();

		return intmMonthlyReport;
	}

	/**
	 * Returns the intm monthly report with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIntmMonthlyReportException {

		IntmMonthlyReport intmMonthlyReport = fetchByPrimaryKey(primaryKey);

		if (intmMonthlyReport == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIntmMonthlyReportException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return intmMonthlyReport;
	}

	/**
	 * Returns the intm monthly report with the primary key or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport findByPrimaryKey(long intmMonthlyReportId)
		throws NoSuchIntmMonthlyReportException {

		return findByPrimaryKey((Serializable)intmMonthlyReportId);
	}

	/**
	 * Returns the intm monthly report with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report, or <code>null</code> if a intm monthly report with the primary key could not be found
	 */
	@Override
	public IntmMonthlyReport fetchByPrimaryKey(long intmMonthlyReportId) {
		return fetchByPrimaryKey((Serializable)intmMonthlyReportId);
	}

	/**
	 * Returns all the intm monthly reports.
	 *
	 * @return the intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @return the range of intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findAll(
		int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm monthly reports
	 */
	@Override
	public List<IntmMonthlyReport> findAll(
		int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator,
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

		List<IntmMonthlyReport> list = null;

		if (useFinderCache) {
			list = (List<IntmMonthlyReport>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INTMMONTHLYREPORT);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INTMMONTHLYREPORT;

				sql = sql.concat(IntmMonthlyReportModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IntmMonthlyReport>)QueryUtil.list(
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
	 * Removes all the intm monthly reports from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IntmMonthlyReport intmMonthlyReport : findAll()) {
			remove(intmMonthlyReport);
		}
	}

	/**
	 * Returns the number of intm monthly reports.
	 *
	 * @return the number of intm monthly reports
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INTMMONTHLYREPORT);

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
		return "intmMonthlyReportId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INTMMONTHLYREPORT;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IntmMonthlyReportModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the intm monthly report persistence.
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

		_finderPathWithPaginationFindBygetIntMonthlyReportData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIntMonthlyReportData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetIntMonthlyReportData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIntMonthlyReportData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetIntMonthlyReportData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntMonthlyReportData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathFetchBygetIntMonthlyReportData_byUserId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetIntMonthlyReportData_byUserId",
			new String[] {Long.class.getName()}, new String[] {"userId"}, true);

		_finderPathCountBygetIntMonthlyReportData_byUserId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntMonthlyReportData_byUserId",
			new String[] {Long.class.getName()}, new String[] {"userId"},
			false);

		IntmMonthlyReportUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IntmMonthlyReportUtil.setPersistence(null);

		entityCache.removeCache(IntmMonthlyReportImpl.class.getName());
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

	private static final String _SQL_SELECT_INTMMONTHLYREPORT =
		"SELECT intmMonthlyReport FROM IntmMonthlyReport intmMonthlyReport";

	private static final String _SQL_SELECT_INTMMONTHLYREPORT_WHERE =
		"SELECT intmMonthlyReport FROM IntmMonthlyReport intmMonthlyReport WHERE ";

	private static final String _SQL_COUNT_INTMMONTHLYREPORT =
		"SELECT COUNT(intmMonthlyReport) FROM IntmMonthlyReport intmMonthlyReport";

	private static final String _SQL_COUNT_INTMMONTHLYREPORT_WHERE =
		"SELECT COUNT(intmMonthlyReport) FROM IntmMonthlyReport intmMonthlyReport WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "intmMonthlyReport.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IntmMonthlyReport exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IntmMonthlyReport exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IntmMonthlyReportPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}