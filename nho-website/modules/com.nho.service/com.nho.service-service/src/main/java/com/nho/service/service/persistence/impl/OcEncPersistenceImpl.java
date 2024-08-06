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

import com.nho.service.exception.NoSuchOcEncException;
import com.nho.service.model.OcEnc;
import com.nho.service.model.OcEncTable;
import com.nho.service.model.impl.OcEncImpl;
import com.nho.service.model.impl.OcEncModelImpl;
import com.nho.service.service.persistence.OcEncPersistence;
import com.nho.service.service.persistence.OcEncUtil;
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
 * The persistence implementation for the oc enc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = OcEncPersistence.class)
public class OcEncPersistenceImpl
	extends BasePersistenceImpl<OcEnc> implements OcEncPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>OcEncUtil</code> to access the oc enc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		OcEncImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBygetOcEncData_byStatus;
	private FinderPath _finderPathWithoutPaginationFindBygetOcEncData_byStatus;
	private FinderPath _finderPathCountBygetOcEncData_byStatus;

	/**
	 * Returns all the oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEncData_byStatus(String status) {
		return findBygetOcEncData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end) {

		return findBygetOcEncData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcEnc> orderByComparator) {

		return findBygetOcEncData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcEnc> orderByComparator, boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetOcEncData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetOcEncData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<OcEnc> list = null;

		if (useFinderCache) {
			list = (List<OcEnc>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OcEnc ocEnc : list) {
					if (!status.equals(ocEnc.getStatus())) {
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

			sb.append(_SQL_SELECT_OCENC_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OcEncModelImpl.ORDER_BY_JPQL);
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

				list = (List<OcEnc>)QueryUtil.list(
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
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEncData_byStatus_First(
			String status, OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEncData_byStatus_First(
			status, orderByComparator);

		if (ocEnc != null) {
			return ocEnc;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchOcEncException(sb.toString());
	}

	/**
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byStatus_First(
		String status, OrderByComparator<OcEnc> orderByComparator) {

		List<OcEnc> list = findBygetOcEncData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEncData_byStatus_Last(
			String status, OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEncData_byStatus_Last(
			status, orderByComparator);

		if (ocEnc != null) {
			return ocEnc;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchOcEncException(sb.toString());
	}

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byStatus_Last(
		String status, OrderByComparator<OcEnc> orderByComparator) {

		int count = countBygetOcEncData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<OcEnc> list = findBygetOcEncData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where status = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc[] findBygetOcEncData_byStatus_PrevAndNext(
			long ocEncId, String status,
			OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		status = Objects.toString(status, "");

		OcEnc ocEnc = findByPrimaryKey(ocEncId);

		Session session = null;

		try {
			session = openSession();

			OcEnc[] array = new OcEncImpl[3];

			array[0] = getBygetOcEncData_byStatus_PrevAndNext(
				session, ocEnc, status, orderByComparator, true);

			array[1] = ocEnc;

			array[2] = getBygetOcEncData_byStatus_PrevAndNext(
				session, ocEnc, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected OcEnc getBygetOcEncData_byStatus_PrevAndNext(
		Session session, OcEnc ocEnc, String status,
		OrderByComparator<OcEnc> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_OCENC_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_2);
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
			sb.append(OcEncModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(ocEnc)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OcEnc> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the oc encs where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetOcEncData_byStatus(String status) {
		for (OcEnc ocEnc :
				findBygetOcEncData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(ocEnc);
		}
	}

	/**
	 * Returns the number of oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc encs
	 */
	@Override
	public int countBygetOcEncData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath = _finderPathCountBygetOcEncData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_OCENC_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_2);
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

	private static final String _FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_2 =
		"ocEnc.status = ?";

	private static final String _FINDER_COLUMN_GETOCENCDATA_BYSTATUS_STATUS_3 =
		"(ocEnc.status IS NULL OR ocEnc.status = '')";

	private FinderPath _finderPathFetchBygetOcEncData_byChartNum;
	private FinderPath _finderPathCountBygetOcEncData_byChartNum;

	/**
	 * Returns the oc enc where chartNum = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEncData_byChartNum(String chartNum)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEncData_byChartNum(chartNum);

		if (ocEnc == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("chartNum=");
			sb.append(chartNum);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchOcEncException(sb.toString());
		}

		return ocEnc;
	}

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byChartNum(String chartNum) {
		return fetchBygetOcEncData_byChartNum(chartNum, true);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byChartNum(
		String chartNum, boolean useFinderCache) {

		chartNum = Objects.toString(chartNum, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {chartNum};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetOcEncData_byChartNum, finderArgs, this);
		}

		if (result instanceof OcEnc) {
			OcEnc ocEnc = (OcEnc)result;

			if (!Objects.equals(chartNum, ocEnc.getChartNum())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_2);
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

				List<OcEnc> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetOcEncData_byChartNum,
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
								"OcEncPersistenceImpl.fetchBygetOcEncData_byChartNum(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					OcEnc ocEnc = list.get(0);

					result = ocEnc;

					cacheResult(ocEnc);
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
			return (OcEnc)result;
		}
	}

	/**
	 * Removes the oc enc where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the oc enc that was removed
	 */
	@Override
	public OcEnc removeBygetOcEncData_byChartNum(String chartNum)
		throws NoSuchOcEncException {

		OcEnc ocEnc = findBygetOcEncData_byChartNum(chartNum);

		return remove(ocEnc);
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	@Override
	public int countBygetOcEncData_byChartNum(String chartNum) {
		chartNum = Objects.toString(chartNum, "");

		FinderPath finderPath = _finderPathCountBygetOcEncData_byChartNum;

		Object[] finderArgs = new Object[] {chartNum};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_2);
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
		_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_2 =
			"ocEnc.chartNum = ?";

	private static final String
		_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUM_CHARTNUM_3 =
			"(ocEnc.chartNum IS NULL OR ocEnc.chartNum = '')";

	private FinderPath _finderPathFetchBygetOcEncData_byChartNumAndId;
	private FinderPath _finderPathCountBygetOcEncData_byChartNumAndId;

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEncData_byChartNumAndId(chartNum, ocEncId);

		if (ocEnc == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("chartNum=");
			sb.append(chartNum);

			sb.append(", ocEncId=");
			sb.append(ocEncId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchOcEncException(sb.toString());
		}

		return ocEnc;
	}

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId) {

		return fetchBygetOcEncData_byChartNumAndId(chartNum, ocEncId, true);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId, boolean useFinderCache) {

		chartNum = Objects.toString(chartNum, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {chartNum, ocEncId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetOcEncData_byChartNumAndId, finderArgs,
				this);
		}

		if (result instanceof OcEnc) {
			OcEnc ocEnc = (OcEnc)result;

			if (!Objects.equals(chartNum, ocEnc.getChartNum()) ||
				(ocEncId != ocEnc.getOcEncId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(
					_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_2);
			}

			sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_OCENCID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				queryPos.add(ocEncId);

				List<OcEnc> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetOcEncData_byChartNumAndId,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {chartNum, ocEncId};
							}

							_log.warn(
								"OcEncPersistenceImpl.fetchBygetOcEncData_byChartNumAndId(String, long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					OcEnc ocEnc = list.get(0);

					result = ocEnc;

					cacheResult(ocEnc);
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
			return (OcEnc)result;
		}
	}

	/**
	 * Removes the oc enc where chartNum = &#63; and ocEncId = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the oc enc that was removed
	 */
	@Override
	public OcEnc removeBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws NoSuchOcEncException {

		OcEnc ocEnc = findBygetOcEncData_byChartNumAndId(chartNum, ocEncId);

		return remove(ocEnc);
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63; and ocEncId = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the number of matching oc encs
	 */
	@Override
	public int countBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId) {

		chartNum = Objects.toString(chartNum, "");

		FinderPath finderPath = _finderPathCountBygetOcEncData_byChartNumAndId;

		Object[] finderArgs = new Object[] {chartNum, ocEncId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(
					_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_2);
			}

			sb.append(_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_OCENCID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindChartNum) {
					queryPos.add(chartNum);
				}

				queryPos.add(ocEncId);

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
		_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_2 =
			"ocEnc.chartNum = ? AND ";

	private static final String
		_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_CHARTNUM_3 =
			"(ocEnc.chartNum IS NULL OR ocEnc.chartNum = '') AND ";

	private static final String
		_FINDER_COLUMN_GETOCENCDATA_BYCHARTNUMANDID_OCENCID_2 =
			"ocEnc.ocEncId = ?";

	private FinderPath _finderPathWithPaginationFindBygetOcEnc_byChartNum;
	private FinderPath _finderPathWithoutPaginationFindBygetOcEnc_byChartNum;
	private FinderPath _finderPathCountBygetOcEnc_byChartNum;

	/**
	 * Returns all the oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEnc_byChartNum(String chartNum) {
		return findBygetOcEnc_byChartNum(
			chartNum, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end) {

		return findBygetOcEnc_byChartNum(chartNum, start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		OrderByComparator<OcEnc> orderByComparator) {

		return findBygetOcEnc_byChartNum(
			chartNum, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc encs
	 */
	@Override
	public List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		OrderByComparator<OcEnc> orderByComparator, boolean useFinderCache) {

		chartNum = Objects.toString(chartNum, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetOcEnc_byChartNum;
				finderArgs = new Object[] {chartNum};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetOcEnc_byChartNum;
			finderArgs = new Object[] {chartNum, start, end, orderByComparator};
		}

		List<OcEnc> list = null;

		if (useFinderCache) {
			list = (List<OcEnc>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OcEnc ocEnc : list) {
					if (!chartNum.equals(ocEnc.getChartNum())) {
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

			sb.append(_SQL_SELECT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OcEncModelImpl.ORDER_BY_JPQL);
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

				list = (List<OcEnc>)QueryUtil.list(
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
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEnc_byChartNum_First(
			String chartNum, OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEnc_byChartNum_First(
			chartNum, orderByComparator);

		if (ocEnc != null) {
			return ocEnc;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("chartNum=");
		sb.append(chartNum);

		sb.append("}");

		throw new NoSuchOcEncException(sb.toString());
	}

	/**
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEnc_byChartNum_First(
		String chartNum, OrderByComparator<OcEnc> orderByComparator) {

		List<OcEnc> list = findBygetOcEnc_byChartNum(
			chartNum, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	@Override
	public OcEnc findBygetOcEnc_byChartNum_Last(
			String chartNum, OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchBygetOcEnc_byChartNum_Last(
			chartNum, orderByComparator);

		if (ocEnc != null) {
			return ocEnc;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("chartNum=");
		sb.append(chartNum);

		sb.append("}");

		throw new NoSuchOcEncException(sb.toString());
	}

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	@Override
	public OcEnc fetchBygetOcEnc_byChartNum_Last(
		String chartNum, OrderByComparator<OcEnc> orderByComparator) {

		int count = countBygetOcEnc_byChartNum(chartNum);

		if (count == 0) {
			return null;
		}

		List<OcEnc> list = findBygetOcEnc_byChartNum(
			chartNum, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc[] findBygetOcEnc_byChartNum_PrevAndNext(
			long ocEncId, String chartNum,
			OrderByComparator<OcEnc> orderByComparator)
		throws NoSuchOcEncException {

		chartNum = Objects.toString(chartNum, "");

		OcEnc ocEnc = findByPrimaryKey(ocEncId);

		Session session = null;

		try {
			session = openSession();

			OcEnc[] array = new OcEncImpl[3];

			array[0] = getBygetOcEnc_byChartNum_PrevAndNext(
				session, ocEnc, chartNum, orderByComparator, true);

			array[1] = ocEnc;

			array[2] = getBygetOcEnc_byChartNum_PrevAndNext(
				session, ocEnc, chartNum, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected OcEnc getBygetOcEnc_byChartNum_PrevAndNext(
		Session session, OcEnc ocEnc, String chartNum,
		OrderByComparator<OcEnc> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_OCENC_WHERE);

		boolean bindChartNum = false;

		if (chartNum.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_3);
		}
		else {
			bindChartNum = true;

			sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_2);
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
			sb.append(OcEncModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindChartNum) {
			queryPos.add(chartNum);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(ocEnc)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OcEnc> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the oc encs where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 */
	@Override
	public void removeBygetOcEnc_byChartNum(String chartNum) {
		for (OcEnc ocEnc :
				findBygetOcEnc_byChartNum(
					chartNum, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(ocEnc);
		}
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	@Override
	public int countBygetOcEnc_byChartNum(String chartNum) {
		chartNum = Objects.toString(chartNum, "");

		FinderPath finderPath = _finderPathCountBygetOcEnc_byChartNum;

		Object[] finderArgs = new Object[] {chartNum};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_OCENC_WHERE);

			boolean bindChartNum = false;

			if (chartNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_3);
			}
			else {
				bindChartNum = true;

				sb.append(_FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_2);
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

	private static final String _FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_2 =
		"ocEnc.chartNum = ?";

	private static final String _FINDER_COLUMN_GETOCENC_BYCHARTNUM_CHARTNUM_3 =
		"(ocEnc.chartNum IS NULL OR ocEnc.chartNum = '')";

	public OcEncPersistenceImpl() {
		setModelClass(OcEnc.class);

		setModelImplClass(OcEncImpl.class);
		setModelPKClass(long.class);

		setTable(OcEncTable.INSTANCE);
	}

	/**
	 * Caches the oc enc in the entity cache if it is enabled.
	 *
	 * @param ocEnc the oc enc
	 */
	@Override
	public void cacheResult(OcEnc ocEnc) {
		entityCache.putResult(OcEncImpl.class, ocEnc.getPrimaryKey(), ocEnc);

		finderCache.putResult(
			_finderPathFetchBygetOcEncData_byChartNum,
			new Object[] {ocEnc.getChartNum()}, ocEnc);

		finderCache.putResult(
			_finderPathFetchBygetOcEncData_byChartNumAndId,
			new Object[] {ocEnc.getChartNum(), ocEnc.getOcEncId()}, ocEnc);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the oc encs in the entity cache if it is enabled.
	 *
	 * @param ocEncs the oc encs
	 */
	@Override
	public void cacheResult(List<OcEnc> ocEncs) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (ocEncs.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (OcEnc ocEnc : ocEncs) {
			if (entityCache.getResult(OcEncImpl.class, ocEnc.getPrimaryKey()) ==
					null) {

				cacheResult(ocEnc);
			}
		}
	}

	/**
	 * Clears the cache for all oc encs.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(OcEncImpl.class);

		finderCache.clearCache(OcEncImpl.class);
	}

	/**
	 * Clears the cache for the oc enc.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(OcEnc ocEnc) {
		entityCache.removeResult(OcEncImpl.class, ocEnc);
	}

	@Override
	public void clearCache(List<OcEnc> ocEncs) {
		for (OcEnc ocEnc : ocEncs) {
			entityCache.removeResult(OcEncImpl.class, ocEnc);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(OcEncImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(OcEncImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(OcEncModelImpl ocEncModelImpl) {
		Object[] args = new Object[] {ocEncModelImpl.getChartNum()};

		finderCache.putResult(
			_finderPathCountBygetOcEncData_byChartNum, args, Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetOcEncData_byChartNum, args, ocEncModelImpl);

		args = new Object[] {
			ocEncModelImpl.getChartNum(), ocEncModelImpl.getOcEncId()
		};

		finderCache.putResult(
			_finderPathCountBygetOcEncData_byChartNumAndId, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetOcEncData_byChartNumAndId, args,
			ocEncModelImpl);
	}

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	@Override
	public OcEnc create(long ocEncId) {
		OcEnc ocEnc = new OcEncImpl();

		ocEnc.setNew(true);
		ocEnc.setPrimaryKey(ocEncId);

		ocEnc.setCompanyId(CompanyThreadLocal.getCompanyId());

		return ocEnc;
	}

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc remove(long ocEncId) throws NoSuchOcEncException {
		return remove((Serializable)ocEncId);
	}

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc remove(Serializable primaryKey) throws NoSuchOcEncException {
		Session session = null;

		try {
			session = openSession();

			OcEnc ocEnc = (OcEnc)session.get(OcEncImpl.class, primaryKey);

			if (ocEnc == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchOcEncException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(ocEnc);
		}
		catch (NoSuchOcEncException noSuchEntityException) {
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
	protected OcEnc removeImpl(OcEnc ocEnc) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(ocEnc)) {
				ocEnc = (OcEnc)session.get(
					OcEncImpl.class, ocEnc.getPrimaryKeyObj());
			}

			if (ocEnc != null) {
				session.delete(ocEnc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (ocEnc != null) {
			clearCache(ocEnc);
		}

		return ocEnc;
	}

	@Override
	public OcEnc updateImpl(OcEnc ocEnc) {
		boolean isNew = ocEnc.isNew();

		if (!(ocEnc instanceof OcEncModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(ocEnc.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(ocEnc);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in ocEnc proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom OcEnc implementation " +
					ocEnc.getClass());
		}

		OcEncModelImpl ocEncModelImpl = (OcEncModelImpl)ocEnc;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (ocEnc.getCreateDate() == null)) {
			if (serviceContext == null) {
				ocEnc.setCreateDate(date);
			}
			else {
				ocEnc.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!ocEncModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				ocEnc.setModifiedDate(date);
			}
			else {
				ocEnc.setModifiedDate(serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(ocEnc);
			}
			else {
				ocEnc = (OcEnc)session.merge(ocEnc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(OcEncImpl.class, ocEncModelImpl, false, true);

		cacheUniqueFindersCache(ocEncModelImpl);

		if (isNew) {
			ocEnc.setNew(false);
		}

		ocEnc.resetOriginalValues();

		return ocEnc;
	}

	/**
	 * Returns the oc enc with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc findByPrimaryKey(Serializable primaryKey)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchByPrimaryKey(primaryKey);

		if (ocEnc == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchOcEncException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return ocEnc;
	}

	/**
	 * Returns the oc enc with the primary key or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc findByPrimaryKey(long ocEncId) throws NoSuchOcEncException {
		return findByPrimaryKey((Serializable)ocEncId);
	}

	/**
	 * Returns the oc enc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc, or <code>null</code> if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc fetchByPrimaryKey(long ocEncId) {
		return fetchByPrimaryKey((Serializable)ocEncId);
	}

	/**
	 * Returns all the oc encs.
	 *
	 * @return the oc encs
	 */
	@Override
	public List<OcEnc> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator,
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

		List<OcEnc> list = null;

		if (useFinderCache) {
			list = (List<OcEnc>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_OCENC);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_OCENC;

				sql = sql.concat(OcEncModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<OcEnc>)QueryUtil.list(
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
	 * Removes all the oc encs from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (OcEnc ocEnc : findAll()) {
			remove(ocEnc);
		}
	}

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_OCENC);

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
		return "ocEncId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_OCENC;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return OcEncModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the oc enc persistence.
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

		_finderPathWithPaginationFindBygetOcEncData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBygetOcEncData_byStatus",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetOcEncData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetOcEncData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetOcEncData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetOcEncData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathFetchBygetOcEncData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetOcEncData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"chartNum"},
			true);

		_finderPathCountBygetOcEncData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetOcEncData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"chartNum"},
			false);

		_finderPathFetchBygetOcEncData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetOcEncData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"chartNum", "ocEncId"}, true);

		_finderPathCountBygetOcEncData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetOcEncData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"chartNum", "ocEncId"}, false);

		_finderPathWithPaginationFindBygetOcEnc_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBygetOcEnc_byChartNum",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"chartNum"}, true);

		_finderPathWithoutPaginationFindBygetOcEnc_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBygetOcEnc_byChartNum", new String[] {String.class.getName()},
			new String[] {"chartNum"}, true);

		_finderPathCountBygetOcEnc_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetOcEnc_byChartNum", new String[] {String.class.getName()},
			new String[] {"chartNum"}, false);

		OcEncUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		OcEncUtil.setPersistence(null);

		entityCache.removeCache(OcEncImpl.class.getName());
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

	private static final String _SQL_SELECT_OCENC =
		"SELECT ocEnc FROM OcEnc ocEnc";

	private static final String _SQL_SELECT_OCENC_WHERE =
		"SELECT ocEnc FROM OcEnc ocEnc WHERE ";

	private static final String _SQL_COUNT_OCENC =
		"SELECT COUNT(ocEnc) FROM OcEnc ocEnc";

	private static final String _SQL_COUNT_OCENC_WHERE =
		"SELECT COUNT(ocEnc) FROM OcEnc ocEnc WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "ocEnc.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No OcEnc exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No OcEnc exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		OcEncPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}