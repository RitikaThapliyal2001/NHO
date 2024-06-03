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

import com.nho.service.exception.NoSuchIndiaWinsNavtexException;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.model.IndiaWinsNavtexTable;
import com.nho.service.model.impl.IndiaWinsNavtexImpl;
import com.nho.service.model.impl.IndiaWinsNavtexModelImpl;
import com.nho.service.service.persistence.IndiaWinsNavtexPersistence;
import com.nho.service.service.persistence.IndiaWinsNavtexUtil;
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
 * The persistence implementation for the india wins navtex service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsNavtexPersistence.class)
public class IndiaWinsNavtexPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsNavtex>
	implements IndiaWinsNavtexPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsNavtexUtil</code> to access the india wins navtex persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsNavtexImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetIndiaWinNavtexData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byStatus;
	private FinderPath _finderPathCountBygetIndiaWinNavtexData_byStatus;

	/**
	 * Returns all the india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status) {

		return findBygetIndiaWinNavtexData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end) {

		return findBygetIndiaWinNavtexData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return findBygetIndiaWinNavtexData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIndiaWinNavtexData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IndiaWinsNavtex> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtex>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavtex indiaWinsNavtex : list) {
					if (!status.equals(indiaWinsNavtex.getStatus())) {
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

			sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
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

				list = (List<IndiaWinsNavtex>)QueryUtil.list(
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
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_First(
			String status, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex =
			fetchBygetIndiaWinNavtexData_byStatus_First(
				status, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_First(
		String status, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		List<IndiaWinsNavtex> list = findBygetIndiaWinNavtexData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_Last(
			String status, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex =
			fetchBygetIndiaWinNavtexData_byStatus_Last(
				status, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_Last(
		String status, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		int count = countBygetIndiaWinNavtexData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavtex> list = findBygetIndiaWinNavtexData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex[] findBygetIndiaWinNavtexData_byStatus_PrevAndNext(
			long indiaWinsNavtexId, String status,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		status = Objects.toString(status, "");

		IndiaWinsNavtex indiaWinsNavtex = findByPrimaryKey(indiaWinsNavtexId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtex[] array = new IndiaWinsNavtexImpl[3];

			array[0] = getBygetIndiaWinNavtexData_byStatus_PrevAndNext(
				session, indiaWinsNavtex, status, orderByComparator, true);

			array[1] = indiaWinsNavtex;

			array[2] = getBygetIndiaWinNavtexData_byStatus_PrevAndNext(
				session, indiaWinsNavtex, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavtex getBygetIndiaWinNavtexData_byStatus_PrevAndNext(
		Session session, IndiaWinsNavtex indiaWinsNavtex, String status,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_2);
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
			sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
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
						indiaWinsNavtex)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavtex> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navtexes where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetIndiaWinNavtexData_byStatus(String status) {
		for (IndiaWinsNavtex indiaWinsNavtex :
				findBygetIndiaWinNavtexData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsNavtex);
		}
	}

	/**
	 * Returns the number of india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navtexes
	 */
	@Override
	public int countBygetIndiaWinNavtexData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath =
			_finderPathCountBygetIndiaWinNavtexData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEX_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_2 =
			"indiaWinsNavtex.status = ?";

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYSTATUS_STATUS_3 =
			"(indiaWinsNavtex.status IS NULL OR indiaWinsNavtex.status = '')";

	private FinderPath _finderPathWithPaginationFindBystatusofNavtex;
	private FinderPath _finderPathWithoutPaginationFindBystatusofNavtex;
	private FinderPath _finderPathCountBystatusofNavtex;

	/**
	 * Returns all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBystatusofNavtex(String statusofNavtex) {
		return findBystatusofNavtex(
			statusofNavtex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end) {

		return findBystatusofNavtex(statusofNavtex, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return findBystatusofNavtex(
			statusofNavtex, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		statusofNavtex = Objects.toString(statusofNavtex, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBystatusofNavtex;
				finderArgs = new Object[] {statusofNavtex};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBystatusofNavtex;
			finderArgs = new Object[] {
				statusofNavtex, start, end, orderByComparator
			};
		}

		List<IndiaWinsNavtex> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtex>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavtex indiaWinsNavtex : list) {
					if (!statusofNavtex.equals(
							indiaWinsNavtex.getStatusofNavtex())) {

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

			sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

			boolean bindStatusofNavtex = false;

			if (statusofNavtex.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_3);
			}
			else {
				bindStatusofNavtex = true;

				sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusofNavtex) {
					queryPos.add(statusofNavtex);
				}

				list = (List<IndiaWinsNavtex>)QueryUtil.list(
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
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBystatusofNavtex_First(
			String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchBystatusofNavtex_First(
			statusofNavtex, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusofNavtex=");
		sb.append(statusofNavtex);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBystatusofNavtex_First(
		String statusofNavtex,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		List<IndiaWinsNavtex> list = findBystatusofNavtex(
			statusofNavtex, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBystatusofNavtex_Last(
			String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchBystatusofNavtex_Last(
			statusofNavtex, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusofNavtex=");
		sb.append(statusofNavtex);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBystatusofNavtex_Last(
		String statusofNavtex,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		int count = countBystatusofNavtex(statusofNavtex);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavtex> list = findBystatusofNavtex(
			statusofNavtex, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex[] findBystatusofNavtex_PrevAndNext(
			long indiaWinsNavtexId, String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		statusofNavtex = Objects.toString(statusofNavtex, "");

		IndiaWinsNavtex indiaWinsNavtex = findByPrimaryKey(indiaWinsNavtexId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtex[] array = new IndiaWinsNavtexImpl[3];

			array[0] = getBystatusofNavtex_PrevAndNext(
				session, indiaWinsNavtex, statusofNavtex, orderByComparator,
				true);

			array[1] = indiaWinsNavtex;

			array[2] = getBystatusofNavtex_PrevAndNext(
				session, indiaWinsNavtex, statusofNavtex, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavtex getBystatusofNavtex_PrevAndNext(
		Session session, IndiaWinsNavtex indiaWinsNavtex, String statusofNavtex,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

		boolean bindStatusofNavtex = false;

		if (statusofNavtex.isEmpty()) {
			sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_3);
		}
		else {
			bindStatusofNavtex = true;

			sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_2);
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
			sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindStatusofNavtex) {
			queryPos.add(statusofNavtex);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavtex)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavtex> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navtexes where statusofNavtex = &#63; from the database.
	 *
	 * @param statusofNavtex the statusof navtex
	 */
	@Override
	public void removeBystatusofNavtex(String statusofNavtex) {
		for (IndiaWinsNavtex indiaWinsNavtex :
				findBystatusofNavtex(
					statusofNavtex, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(indiaWinsNavtex);
		}
	}

	/**
	 * Returns the number of india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the number of matching india wins navtexes
	 */
	@Override
	public int countBystatusofNavtex(String statusofNavtex) {
		statusofNavtex = Objects.toString(statusofNavtex, "");

		FinderPath finderPath = _finderPathCountBystatusofNavtex;

		Object[] finderArgs = new Object[] {statusofNavtex};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEX_WHERE);

			boolean bindStatusofNavtex = false;

			if (statusofNavtex.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_3);
			}
			else {
				bindStatusofNavtex = true;

				sb.append(_FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusofNavtex) {
					queryPos.add(statusofNavtex);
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

	private static final String _FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_2 =
		"indiaWinsNavtex.statusofNavtex = ?";

	private static final String _FINDER_COLUMN_STATUSOFNAVTEX_STATUSOFNAVTEX_3 =
		"(indiaWinsNavtex.statusofNavtex IS NULL OR indiaWinsNavtex.statusofNavtex = '')";

	private FinderPath
		_finderPathWithPaginationFindBygetIndiaWinNavtexData_byChartNum;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byChartNum;
	private FinderPath _finderPathCountBygetIndiaWinNavtexData_byChartNum;

	/**
	 * Returns all the india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts) {

		return findBygetIndiaWinNavtexData_byChartNum(
			charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end) {

		return findBygetIndiaWinNavtexData_byChartNum(charts, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return findBygetIndiaWinNavtexData_byChartNum(
			charts, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byChartNum;
				finderArgs = new Object[] {charts};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIndiaWinNavtexData_byChartNum;
			finderArgs = new Object[] {charts, start, end, orderByComparator};
		}

		List<IndiaWinsNavtex> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtex>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavtex indiaWinsNavtex : list) {
					if (!charts.equals(indiaWinsNavtex.getCharts())) {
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

			sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				list = (List<IndiaWinsNavtex>)QueryUtil.list(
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
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_First(
			String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex =
			fetchBygetIndiaWinNavtexData_byChartNum_First(
				charts, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_First(
		String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		List<IndiaWinsNavtex> list = findBygetIndiaWinNavtexData_byChartNum(
			charts, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_Last(
			String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex =
			fetchBygetIndiaWinNavtexData_byChartNum_Last(
				charts, orderByComparator);

		if (indiaWinsNavtex != null) {
			return indiaWinsNavtex;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexException(sb.toString());
	}

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_Last(
		String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		int count = countBygetIndiaWinNavtexData_byChartNum(charts);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavtex> list = findBygetIndiaWinNavtexData_byChartNum(
			charts, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex[] findBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
			long indiaWinsNavtexId, String charts,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws NoSuchIndiaWinsNavtexException {

		charts = Objects.toString(charts, "");

		IndiaWinsNavtex indiaWinsNavtex = findByPrimaryKey(indiaWinsNavtexId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtex[] array = new IndiaWinsNavtexImpl[3];

			array[0] = getBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
				session, indiaWinsNavtex, charts, orderByComparator, true);

			array[1] = indiaWinsNavtex;

			array[2] = getBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
				session, indiaWinsNavtex, charts, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavtex getBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
		Session session, IndiaWinsNavtex indiaWinsNavtex, String charts,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

		boolean bindCharts = false;

		if (charts.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_3);
		}
		else {
			bindCharts = true;

			sb.append(_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_2);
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
			sb.append(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindCharts) {
			queryPos.add(charts);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavtex)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavtex> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navtexes where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	@Override
	public void removeBygetIndiaWinNavtexData_byChartNum(String charts) {
		for (IndiaWinsNavtex indiaWinsNavtex :
				findBygetIndiaWinNavtexData_byChartNum(
					charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsNavtex);
		}
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	@Override
	public int countBygetIndiaWinNavtexData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath =
			_finderPathCountBygetIndiaWinNavtexData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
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
		_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsNavtex.charts = ?";

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVTEXDATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsNavtex.charts IS NULL OR indiaWinsNavtex.charts = '')";

	private FinderPath _finderPathFetchBygetNavtexData_byChartNum;
	private FinderPath _finderPathCountBygetNavtexData_byChartNum;

	/**
	 * Returns the india wins navtex where charts = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetNavtexData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchBygetNavtexData_byChartNum(
			charts);

		if (indiaWinsNavtex == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsNavtexException(sb.toString());
		}

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNum(String charts) {
		return fetchBygetNavtexData_byChartNum(charts, true);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNum(
		String charts, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetNavtexData_byChartNum, finderArgs, this);
		}

		if (result instanceof IndiaWinsNavtex) {
			IndiaWinsNavtex indiaWinsNavtex = (IndiaWinsNavtex)result;

			if (!Objects.equals(charts, indiaWinsNavtex.getCharts())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				List<IndiaWinsNavtex> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetNavtexData_byChartNum,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {charts};
							}

							_log.warn(
								"IndiaWinsNavtexPersistenceImpl.fetchBygetNavtexData_byChartNum(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsNavtex indiaWinsNavtex = list.get(0);

					result = indiaWinsNavtex;

					cacheResult(indiaWinsNavtex);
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
			return (IndiaWinsNavtex)result;
		}
	}

	/**
	 * Removes the india wins navtex where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navtex that was removed
	 */
	@Override
	public IndiaWinsNavtex removeBygetNavtexData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = findBygetNavtexData_byChartNum(
			charts);

		return remove(indiaWinsNavtex);
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	@Override
	public int countBygetNavtexData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetNavtexData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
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
		_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsNavtex.charts = ?";

	private static final String
		_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsNavtex.charts IS NULL OR indiaWinsNavtex.charts = '')";

	private FinderPath _finderPathFetchBygetNavtexData_byChartNumAndId;
	private FinderPath _finderPathCountBygetNavtexData_byChartNumAndId;

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex findBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);

		if (indiaWinsNavtex == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append(", indiaWinsNavtexId=");
			sb.append(indiaWinsNavtexId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsNavtexException(sb.toString());
		}

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId) {

		return fetchBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId, true);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts, indiaWinsNavtexId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetNavtexData_byChartNumAndId, finderArgs,
				this);
		}

		if (result instanceof IndiaWinsNavtex) {
			IndiaWinsNavtex indiaWinsNavtex = (IndiaWinsNavtex)result;

			if (!Objects.equals(charts, indiaWinsNavtex.getCharts()) ||
				(indiaWinsNavtexId != indiaWinsNavtex.getIndiaWinsNavtexId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_INDIAWINSNAVTEXID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsNavtexId);

				List<IndiaWinsNavtex> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetNavtexData_byChartNumAndId,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {
									charts, indiaWinsNavtexId
								};
							}

							_log.warn(
								"IndiaWinsNavtexPersistenceImpl.fetchBygetNavtexData_byChartNumAndId(String, long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsNavtex indiaWinsNavtex = list.get(0);

					result = indiaWinsNavtex;

					cacheResult(indiaWinsNavtex);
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
			return (IndiaWinsNavtex)result;
		}
	}

	/**
	 * Removes the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex that was removed
	 */
	@Override
	public IndiaWinsNavtex removeBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = findBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);

		return remove(indiaWinsNavtex);
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63; and indiaWinsNavtexId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtexes
	 */
	@Override
	public int countBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetNavtexData_byChartNumAndId;

		Object[] finderArgs = new Object[] {charts, indiaWinsNavtexId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEX_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_INDIAWINSNAVTEXID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsNavtexId);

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
		_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_2 =
			"indiaWinsNavtex.charts = ? AND ";

	private static final String
		_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_CHARTS_3 =
			"(indiaWinsNavtex.charts IS NULL OR indiaWinsNavtex.charts = '') AND ";

	private static final String
		_FINDER_COLUMN_GETNAVTEXDATA_BYCHARTNUMANDID_INDIAWINSNAVTEXID_2 =
			"indiaWinsNavtex.indiaWinsNavtexId = ?";

	public IndiaWinsNavtexPersistenceImpl() {
		setModelClass(IndiaWinsNavtex.class);

		setModelImplClass(IndiaWinsNavtexImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsNavtexTable.INSTANCE);
	}

	/**
	 * Caches the india wins navtex in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 */
	@Override
	public void cacheResult(IndiaWinsNavtex indiaWinsNavtex) {
		entityCache.putResult(
			IndiaWinsNavtexImpl.class, indiaWinsNavtex.getPrimaryKey(),
			indiaWinsNavtex);

		finderCache.putResult(
			_finderPathFetchBygetNavtexData_byChartNum,
			new Object[] {indiaWinsNavtex.getCharts()}, indiaWinsNavtex);

		finderCache.putResult(
			_finderPathFetchBygetNavtexData_byChartNumAndId,
			new Object[] {
				indiaWinsNavtex.getCharts(),
				indiaWinsNavtex.getIndiaWinsNavtexId()
			},
			indiaWinsNavtex);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins navtexes in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexes the india wins navtexes
	 */
	@Override
	public void cacheResult(List<IndiaWinsNavtex> indiaWinsNavtexes) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsNavtexes.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsNavtex indiaWinsNavtex : indiaWinsNavtexes) {
			if (entityCache.getResult(
					IndiaWinsNavtexImpl.class,
					indiaWinsNavtex.getPrimaryKey()) == null) {

				cacheResult(indiaWinsNavtex);
			}
		}
	}

	/**
	 * Clears the cache for all india wins navtexes.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsNavtexImpl.class);

		finderCache.clearCache(IndiaWinsNavtexImpl.class);
	}

	/**
	 * Clears the cache for the india wins navtex.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsNavtex indiaWinsNavtex) {
		entityCache.removeResult(IndiaWinsNavtexImpl.class, indiaWinsNavtex);
	}

	@Override
	public void clearCache(List<IndiaWinsNavtex> indiaWinsNavtexes) {
		for (IndiaWinsNavtex indiaWinsNavtex : indiaWinsNavtexes) {
			entityCache.removeResult(
				IndiaWinsNavtexImpl.class, indiaWinsNavtex);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsNavtexImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IndiaWinsNavtexImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IndiaWinsNavtexModelImpl indiaWinsNavtexModelImpl) {

		Object[] args = new Object[] {indiaWinsNavtexModelImpl.getCharts()};

		finderCache.putResult(
			_finderPathCountBygetNavtexData_byChartNum, args, Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetNavtexData_byChartNum, args,
			indiaWinsNavtexModelImpl);

		args = new Object[] {
			indiaWinsNavtexModelImpl.getCharts(),
			indiaWinsNavtexModelImpl.getIndiaWinsNavtexId()
		};

		finderCache.putResult(
			_finderPathCountBygetNavtexData_byChartNumAndId, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetNavtexData_byChartNumAndId, args,
			indiaWinsNavtexModelImpl);
	}

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	@Override
	public IndiaWinsNavtex create(long indiaWinsNavtexId) {
		IndiaWinsNavtex indiaWinsNavtex = new IndiaWinsNavtexImpl();

		indiaWinsNavtex.setNew(true);
		indiaWinsNavtex.setPrimaryKey(indiaWinsNavtexId);

		indiaWinsNavtex.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsNavtex;
	}

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex remove(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		return remove((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex remove(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtex indiaWinsNavtex = (IndiaWinsNavtex)session.get(
				IndiaWinsNavtexImpl.class, primaryKey);

			if (indiaWinsNavtex == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsNavtexException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsNavtex);
		}
		catch (NoSuchIndiaWinsNavtexException noSuchEntityException) {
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
	protected IndiaWinsNavtex removeImpl(IndiaWinsNavtex indiaWinsNavtex) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsNavtex)) {
				indiaWinsNavtex = (IndiaWinsNavtex)session.get(
					IndiaWinsNavtexImpl.class,
					indiaWinsNavtex.getPrimaryKeyObj());
			}

			if (indiaWinsNavtex != null) {
				session.delete(indiaWinsNavtex);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsNavtex != null) {
			clearCache(indiaWinsNavtex);
		}

		return indiaWinsNavtex;
	}

	@Override
	public IndiaWinsNavtex updateImpl(IndiaWinsNavtex indiaWinsNavtex) {
		boolean isNew = indiaWinsNavtex.isNew();

		if (!(indiaWinsNavtex instanceof IndiaWinsNavtexModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsNavtex.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsNavtex);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsNavtex proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsNavtex implementation " +
					indiaWinsNavtex.getClass());
		}

		IndiaWinsNavtexModelImpl indiaWinsNavtexModelImpl =
			(IndiaWinsNavtexModelImpl)indiaWinsNavtex;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsNavtex.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsNavtex.setCreateDate(date);
			}
			else {
				indiaWinsNavtex.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsNavtexModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsNavtex.setModifiedDate(date);
			}
			else {
				indiaWinsNavtex.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsNavtex);
			}
			else {
				indiaWinsNavtex = (IndiaWinsNavtex)session.merge(
					indiaWinsNavtex);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsNavtexImpl.class, indiaWinsNavtexModelImpl, false, true);

		cacheUniqueFindersCache(indiaWinsNavtexModelImpl);

		if (isNew) {
			indiaWinsNavtex.setNew(false);
		}

		indiaWinsNavtex.resetOriginalValues();

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchByPrimaryKey(primaryKey);

		if (indiaWinsNavtex == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsNavtexException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex findByPrimaryKey(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		return findByPrimaryKey((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex, or <code>null</code> if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchByPrimaryKey(long indiaWinsNavtexId) {
		return fetchByPrimaryKey((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Returns all the india wins navtexes.
	 *
	 * @return the india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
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

		List<IndiaWinsNavtex> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtex>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSNAVTEX);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSNAVTEX;

				sql = sql.concat(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsNavtex>)QueryUtil.list(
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
	 * Removes all the india wins navtexes from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsNavtex indiaWinsNavtex : findAll()) {
			remove(indiaWinsNavtex);
		}
	}

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INDIAWINSNAVTEX);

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
		return "indiaWinsNavtexId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSNAVTEX;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsNavtexModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins navtex persistence.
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

		_finderPathWithPaginationFindBygetIndiaWinNavtexData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIndiaWinNavtexData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIndiaWinNavtexData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetIndiaWinNavtexData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIndiaWinNavtexData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathWithPaginationFindBystatusofNavtex = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBystatusofNavtex",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"statusofNavtex"}, true);

		_finderPathWithoutPaginationFindBystatusofNavtex = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBystatusofNavtex",
			new String[] {String.class.getName()},
			new String[] {"statusofNavtex"}, true);

		_finderPathCountBystatusofNavtex = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBystatusofNavtex",
			new String[] {String.class.getName()},
			new String[] {"statusofNavtex"}, false);

		_finderPathWithPaginationFindBygetIndiaWinNavtexData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIndiaWinNavtexData_byChartNum",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"charts"}, true);

		_finderPathWithoutPaginationFindBygetIndiaWinNavtexData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIndiaWinNavtexData_byChartNum",
				new String[] {String.class.getName()}, new String[] {"charts"},
				true);

		_finderPathCountBygetIndiaWinNavtexData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIndiaWinNavtexData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetNavtexData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetNavtexData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			true);

		_finderPathCountBygetNavtexData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetNavtexData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetNavtexData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetNavtexData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsNavtexId"}, true);

		_finderPathCountBygetNavtexData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetNavtexData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsNavtexId"}, false);

		IndiaWinsNavtexUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsNavtexUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsNavtexImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSNAVTEX =
		"SELECT indiaWinsNavtex FROM IndiaWinsNavtex indiaWinsNavtex";

	private static final String _SQL_SELECT_INDIAWINSNAVTEX_WHERE =
		"SELECT indiaWinsNavtex FROM IndiaWinsNavtex indiaWinsNavtex WHERE ";

	private static final String _SQL_COUNT_INDIAWINSNAVTEX =
		"SELECT COUNT(indiaWinsNavtex) FROM IndiaWinsNavtex indiaWinsNavtex";

	private static final String _SQL_COUNT_INDIAWINSNAVTEX_WHERE =
		"SELECT COUNT(indiaWinsNavtex) FROM IndiaWinsNavtex indiaWinsNavtex WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "indiaWinsNavtex.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsNavtex exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiaWinsNavtex exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsNavtexPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}