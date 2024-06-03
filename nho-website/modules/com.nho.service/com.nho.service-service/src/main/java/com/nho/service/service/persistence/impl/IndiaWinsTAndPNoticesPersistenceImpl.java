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

import com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException;
import com.nho.service.model.IndiaWinsTAndPNotices;
import com.nho.service.model.IndiaWinsTAndPNoticesTable;
import com.nho.service.model.impl.IndiaWinsTAndPNoticesImpl;
import com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl;
import com.nho.service.service.persistence.IndiaWinsTAndPNoticesPersistence;
import com.nho.service.service.persistence.IndiaWinsTAndPNoticesUtil;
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
 * The persistence implementation for the india wins t and p notices service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsTAndPNoticesPersistence.class)
public class IndiaWinsTAndPNoticesPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsTAndPNotices>
	implements IndiaWinsTAndPNoticesPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsTAndPNoticesUtil</code> to access the india wins t and p notices persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsTAndPNoticesImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetTandPNoticeData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetTandPNoticeData_byStatus;
	private FinderPath _finderPathCountBygetTandPNoticeData_byStatus;

	/**
	 * Returns all the india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status) {

		return findBygetTandPNoticeData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end) {

		return findBygetTandPNoticeData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return findBygetTandPNoticeData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetTandPNoticeData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetTandPNoticeData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IndiaWinsTAndPNotices> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNotices>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsTAndPNotices indiaWinsTAndPNotices : list) {
					if (!status.equals(indiaWinsTAndPNotices.getStatus())) {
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

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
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

				list = (List<IndiaWinsTAndPNotices>)QueryUtil.list(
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
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_First(
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPNoticeData_byStatus_First(status, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byStatus_First(
		String status,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		List<IndiaWinsTAndPNotices> list = findBygetTandPNoticeData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_Last(
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPNoticeData_byStatus_Last(status, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byStatus_Last(
		String status,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		int count = countBygetTandPNoticeData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsTAndPNotices> list = findBygetTandPNoticeData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byStatus_PrevAndNext(
				long indiaWinsTAndPNoticesId, String status,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		status = Objects.toString(status, "");

		IndiaWinsTAndPNotices indiaWinsTAndPNotices = findByPrimaryKey(
			indiaWinsTAndPNoticesId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNotices[] array = new IndiaWinsTAndPNoticesImpl[3];

			array[0] = getBygetTandPNoticeData_byStatus_PrevAndNext(
				session, indiaWinsTAndPNotices, status, orderByComparator,
				true);

			array[1] = indiaWinsTAndPNotices;

			array[2] = getBygetTandPNoticeData_byStatus_PrevAndNext(
				session, indiaWinsTAndPNotices, status, orderByComparator,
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

	protected IndiaWinsTAndPNotices
		getBygetTandPNoticeData_byStatus_PrevAndNext(
			Session session, IndiaWinsTAndPNotices indiaWinsTAndPNotices,
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_2);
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
			sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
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
						indiaWinsTAndPNotices)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsTAndPNotices> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins t and p noticeses where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetTandPNoticeData_byStatus(String status) {
		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices :
				findBygetTandPNoticeData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsTAndPNotices);
		}
	}

	/**
	 * Returns the number of india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins t and p noticeses
	 */
	@Override
	public int countBygetTandPNoticeData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath = _finderPathCountBygetTandPNoticeData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_2 =
			"indiaWinsTAndPNotices.status = ?";

	private static final String
		_FINDER_COLUMN_GETTANDPNOTICEDATA_BYSTATUS_STATUS_3 =
			"(indiaWinsTAndPNotices.status IS NULL OR indiaWinsTAndPNotices.status = '')";

	private FinderPath _finderPathWithPaginationFindBystatusOfTAndPNotice;
	private FinderPath _finderPathWithoutPaginationFindBystatusOfTAndPNotice;
	private FinderPath _finderPathCountBystatusOfTAndPNotice;

	/**
	 * Returns all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice) {

		return findBystatusOfTAndPNotice(
			statusOfTAndPNotice, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end) {

		return findBystatusOfTAndPNotice(statusOfTAndPNotice, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return findBystatusOfTAndPNotice(
			statusOfTAndPNotice, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		statusOfTAndPNotice = Objects.toString(statusOfTAndPNotice, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBystatusOfTAndPNotice;
				finderArgs = new Object[] {statusOfTAndPNotice};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBystatusOfTAndPNotice;
			finderArgs = new Object[] {
				statusOfTAndPNotice, start, end, orderByComparator
			};
		}

		List<IndiaWinsTAndPNotices> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNotices>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsTAndPNotices indiaWinsTAndPNotices : list) {
					if (!statusOfTAndPNotice.equals(
							indiaWinsTAndPNotices.getStatusOfTAndPNotice())) {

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

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindStatusOfTAndPNotice = false;

			if (statusOfTAndPNotice.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_3);
			}
			else {
				bindStatusOfTAndPNotice = true;

				sb.append(
					_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusOfTAndPNotice) {
					queryPos.add(statusOfTAndPNotice);
				}

				list = (List<IndiaWinsTAndPNotices>)QueryUtil.list(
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
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBystatusOfTAndPNotice_First(
			String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBystatusOfTAndPNotice_First(
				statusOfTAndPNotice, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusOfTAndPNotice=");
		sb.append(statusOfTAndPNotice);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_First(
		String statusOfTAndPNotice,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		List<IndiaWinsTAndPNotices> list = findBystatusOfTAndPNotice(
			statusOfTAndPNotice, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBystatusOfTAndPNotice_Last(
			String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBystatusOfTAndPNotice_Last(
				statusOfTAndPNotice, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusOfTAndPNotice=");
		sb.append(statusOfTAndPNotice);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_Last(
		String statusOfTAndPNotice,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		int count = countBystatusOfTAndPNotice(statusOfTAndPNotice);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsTAndPNotices> list = findBystatusOfTAndPNotice(
			statusOfTAndPNotice, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices[] findBystatusOfTAndPNotice_PrevAndNext(
			long indiaWinsTAndPNoticesId, String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		statusOfTAndPNotice = Objects.toString(statusOfTAndPNotice, "");

		IndiaWinsTAndPNotices indiaWinsTAndPNotices = findByPrimaryKey(
			indiaWinsTAndPNoticesId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNotices[] array = new IndiaWinsTAndPNoticesImpl[3];

			array[0] = getBystatusOfTAndPNotice_PrevAndNext(
				session, indiaWinsTAndPNotices, statusOfTAndPNotice,
				orderByComparator, true);

			array[1] = indiaWinsTAndPNotices;

			array[2] = getBystatusOfTAndPNotice_PrevAndNext(
				session, indiaWinsTAndPNotices, statusOfTAndPNotice,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsTAndPNotices getBystatusOfTAndPNotice_PrevAndNext(
		Session session, IndiaWinsTAndPNotices indiaWinsTAndPNotices,
		String statusOfTAndPNotice,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

		boolean bindStatusOfTAndPNotice = false;

		if (statusOfTAndPNotice.isEmpty()) {
			sb.append(_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_3);
		}
		else {
			bindStatusOfTAndPNotice = true;

			sb.append(_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_2);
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
			sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindStatusOfTAndPNotice) {
			queryPos.add(statusOfTAndPNotice);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsTAndPNotices)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsTAndPNotices> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins t and p noticeses where statusOfTAndPNotice = &#63; from the database.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 */
	@Override
	public void removeBystatusOfTAndPNotice(String statusOfTAndPNotice) {
		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices :
				findBystatusOfTAndPNotice(
					statusOfTAndPNotice, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(indiaWinsTAndPNotices);
		}
	}

	/**
	 * Returns the number of india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the number of matching india wins t and p noticeses
	 */
	@Override
	public int countBystatusOfTAndPNotice(String statusOfTAndPNotice) {
		statusOfTAndPNotice = Objects.toString(statusOfTAndPNotice, "");

		FinderPath finderPath = _finderPathCountBystatusOfTAndPNotice;

		Object[] finderArgs = new Object[] {statusOfTAndPNotice};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindStatusOfTAndPNotice = false;

			if (statusOfTAndPNotice.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_3);
			}
			else {
				bindStatusOfTAndPNotice = true;

				sb.append(
					_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusOfTAndPNotice) {
					queryPos.add(statusOfTAndPNotice);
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
		_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_2 =
			"indiaWinsTAndPNotices.statusOfTAndPNotice = ?";

	private static final String
		_FINDER_COLUMN_STATUSOFTANDPNOTICE_STATUSOFTANDPNOTICE_3 =
			"(indiaWinsTAndPNotices.statusOfTAndPNotice IS NULL OR indiaWinsTAndPNotices.statusOfTAndPNotice = '')";

	private FinderPath
		_finderPathWithPaginationFindBygetTandPNoticeData_byChartNum;
	private FinderPath
		_finderPathWithoutPaginationFindBygetTandPNoticeData_byChartNum;
	private FinderPath _finderPathCountBygetTandPNoticeData_byChartNum;

	/**
	 * Returns all the india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byChartNum(
		String charts) {

		return findBygetTandPNoticeData_byChartNum(
			charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byChartNum(
		String charts, int start, int end) {

		return findBygetTandPNoticeData_byChartNum(charts, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return findBygetTandPNoticeData_byChartNum(
			charts, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetTandPNoticeData_byChartNum;
				finderArgs = new Object[] {charts};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetTandPNoticeData_byChartNum;
			finderArgs = new Object[] {charts, start, end, orderByComparator};
		}

		List<IndiaWinsTAndPNotices> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNotices>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsTAndPNotices indiaWinsTAndPNotices : list) {
					if (!charts.equals(indiaWinsTAndPNotices.getCharts())) {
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

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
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

				list = (List<IndiaWinsTAndPNotices>)QueryUtil.list(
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
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byChartNum_First(
			String charts,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPNoticeData_byChartNum_First(
				charts, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byChartNum_First(
		String charts,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		List<IndiaWinsTAndPNotices> list = findBygetTandPNoticeData_byChartNum(
			charts, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byChartNum_Last(
			String charts,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPNoticeData_byChartNum_Last(
				charts, orderByComparator);

		if (indiaWinsTAndPNotices != null) {
			return indiaWinsTAndPNotices;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byChartNum_Last(
		String charts,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		int count = countBygetTandPNoticeData_byChartNum(charts);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsTAndPNotices> list = findBygetTandPNoticeData_byChartNum(
			charts, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byChartNum_PrevAndNext(
				long indiaWinsTAndPNoticesId, String charts,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException {

		charts = Objects.toString(charts, "");

		IndiaWinsTAndPNotices indiaWinsTAndPNotices = findByPrimaryKey(
			indiaWinsTAndPNoticesId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNotices[] array = new IndiaWinsTAndPNoticesImpl[3];

			array[0] = getBygetTandPNoticeData_byChartNum_PrevAndNext(
				session, indiaWinsTAndPNotices, charts, orderByComparator,
				true);

			array[1] = indiaWinsTAndPNotices;

			array[2] = getBygetTandPNoticeData_byChartNum_PrevAndNext(
				session, indiaWinsTAndPNotices, charts, orderByComparator,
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

	protected IndiaWinsTAndPNotices
		getBygetTandPNoticeData_byChartNum_PrevAndNext(
			Session session, IndiaWinsTAndPNotices indiaWinsTAndPNotices,
			String charts,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

		boolean bindCharts = false;

		if (charts.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_3);
		}
		else {
			bindCharts = true;

			sb.append(_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_2);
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
			sb.append(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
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
						indiaWinsTAndPNotices)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsTAndPNotices> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins t and p noticeses where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	@Override
	public void removeBygetTandPNoticeData_byChartNum(String charts) {
		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices :
				findBygetTandPNoticeData_byChartNum(
					charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsTAndPNotices);
		}
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	@Override
	public int countBygetTandPNoticeData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetTandPNoticeData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_2);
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
		_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsTAndPNotices.charts = ?";

	private static final String
		_FINDER_COLUMN_GETTANDPNOTICEDATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsTAndPNotices.charts IS NULL OR indiaWinsTAndPNotices.charts = '')";

	private FinderPath _finderPathFetchBygetTandPData_byChartNum;
	private FinderPath _finderPathCountBygetTandPData_byChartNum;

	/**
	 * Returns the india wins t and p notices where charts = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPData_byChartNum(String charts)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPData_byChartNum(charts);

		if (indiaWinsTAndPNotices == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
		}

		return indiaWinsTAndPNotices;
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(String charts) {
		return fetchBygetTandPData_byChartNum(charts, true);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(
		String charts, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetTandPData_byChartNum, finderArgs, this);
		}

		if (result instanceof IndiaWinsTAndPNotices) {
			IndiaWinsTAndPNotices indiaWinsTAndPNotices =
				(IndiaWinsTAndPNotices)result;

			if (!Objects.equals(charts, indiaWinsTAndPNotices.getCharts())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_2);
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

				List<IndiaWinsTAndPNotices> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetTandPData_byChartNum,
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
								"IndiaWinsTAndPNoticesPersistenceImpl.fetchBygetTandPData_byChartNum(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsTAndPNotices indiaWinsTAndPNotices = list.get(0);

					result = indiaWinsTAndPNotices;

					cacheResult(indiaWinsTAndPNotices);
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
			return (IndiaWinsTAndPNotices)result;
		}
	}

	/**
	 * Removes the india wins t and p notices where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins t and p notices that was removed
	 */
	@Override
	public IndiaWinsTAndPNotices removeBygetTandPData_byChartNum(String charts)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			findBygetTandPData_byChartNum(charts);

		return remove(indiaWinsTAndPNotices);
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	@Override
	public int countBygetTandPData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetTandPData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_2);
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
		_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsTAndPNotices.charts = ?";

	private static final String
		_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsTAndPNotices.charts IS NULL OR indiaWinsTAndPNotices.charts = '')";

	private FinderPath _finderPathFetchBygetTandPData_byChartNumAndId;
	private FinderPath _finderPathCountBygetTandPData_byChartNumAndId;

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			fetchBygetTandPData_byChartNumAndId(
				charts, indiaWinsTAndPNoticesId);

		if (indiaWinsTAndPNotices == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append(", indiaWinsTAndPNoticesId=");
			sb.append(indiaWinsTAndPNoticesId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsTAndPNoticesException(sb.toString());
		}

		return indiaWinsTAndPNotices;
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId) {

		return fetchBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId, true);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts, indiaWinsTAndPNoticesId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetTandPData_byChartNumAndId, finderArgs,
				this);
		}

		if (result instanceof IndiaWinsTAndPNotices) {
			IndiaWinsTAndPNotices indiaWinsTAndPNotices =
				(IndiaWinsTAndPNotices)result;

			if (!Objects.equals(charts, indiaWinsTAndPNotices.getCharts()) ||
				(indiaWinsTAndPNoticesId !=
					indiaWinsTAndPNotices.getIndiaWinsTAndPNoticesId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_INDIAWINSTANDPNOTICESID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsTAndPNoticesId);

				List<IndiaWinsTAndPNotices> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetTandPData_byChartNumAndId,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {
									charts, indiaWinsTAndPNoticesId
								};
							}

							_log.warn(
								"IndiaWinsTAndPNoticesPersistenceImpl.fetchBygetTandPData_byChartNumAndId(String, long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsTAndPNotices indiaWinsTAndPNotices = list.get(0);

					result = indiaWinsTAndPNotices;

					cacheResult(indiaWinsTAndPNotices);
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
			return (IndiaWinsTAndPNotices)result;
		}
	}

	/**
	 * Removes the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the india wins t and p notices that was removed
	 */
	@Override
	public IndiaWinsTAndPNotices removeBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			findBygetTandPData_byChartNumAndId(charts, indiaWinsTAndPNoticesId);

		return remove(indiaWinsTAndPNotices);
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63; and indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p noticeses
	 */
	@Override
	public int countBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetTandPData_byChartNumAndId;

		Object[] finderArgs = new Object[] {charts, indiaWinsTAndPNoticesId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_INDIAWINSTANDPNOTICESID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsTAndPNoticesId);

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
		_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_2 =
			"indiaWinsTAndPNotices.charts = ? AND ";

	private static final String
		_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_CHARTS_3 =
			"(indiaWinsTAndPNotices.charts IS NULL OR indiaWinsTAndPNotices.charts = '') AND ";

	private static final String
		_FINDER_COLUMN_GETTANDPDATA_BYCHARTNUMANDID_INDIAWINSTANDPNOTICESID_2 =
			"indiaWinsTAndPNotices.indiaWinsTAndPNoticesId = ?";

	public IndiaWinsTAndPNoticesPersistenceImpl() {
		setModelClass(IndiaWinsTAndPNotices.class);

		setModelImplClass(IndiaWinsTAndPNoticesImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsTAndPNoticesTable.INSTANCE);
	}

	/**
	 * Caches the india wins t and p notices in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 */
	@Override
	public void cacheResult(IndiaWinsTAndPNotices indiaWinsTAndPNotices) {
		entityCache.putResult(
			IndiaWinsTAndPNoticesImpl.class,
			indiaWinsTAndPNotices.getPrimaryKey(), indiaWinsTAndPNotices);

		finderCache.putResult(
			_finderPathFetchBygetTandPData_byChartNum,
			new Object[] {indiaWinsTAndPNotices.getCharts()},
			indiaWinsTAndPNotices);

		finderCache.putResult(
			_finderPathFetchBygetTandPData_byChartNumAndId,
			new Object[] {
				indiaWinsTAndPNotices.getCharts(),
				indiaWinsTAndPNotices.getIndiaWinsTAndPNoticesId()
			},
			indiaWinsTAndPNotices);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins t and p noticeses in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeses the india wins t and p noticeses
	 */
	@Override
	public void cacheResult(
		List<IndiaWinsTAndPNotices> indiaWinsTAndPNoticeses) {

		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsTAndPNoticeses.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices :
				indiaWinsTAndPNoticeses) {

			if (entityCache.getResult(
					IndiaWinsTAndPNoticesImpl.class,
					indiaWinsTAndPNotices.getPrimaryKey()) == null) {

				cacheResult(indiaWinsTAndPNotices);
			}
		}
	}

	/**
	 * Clears the cache for all india wins t and p noticeses.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsTAndPNoticesImpl.class);

		finderCache.clearCache(IndiaWinsTAndPNoticesImpl.class);
	}

	/**
	 * Clears the cache for the india wins t and p notices.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsTAndPNotices indiaWinsTAndPNotices) {
		entityCache.removeResult(
			IndiaWinsTAndPNoticesImpl.class, indiaWinsTAndPNotices);
	}

	@Override
	public void clearCache(
		List<IndiaWinsTAndPNotices> indiaWinsTAndPNoticeses) {

		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices :
				indiaWinsTAndPNoticeses) {

			entityCache.removeResult(
				IndiaWinsTAndPNoticesImpl.class, indiaWinsTAndPNotices);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsTAndPNoticesImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(
				IndiaWinsTAndPNoticesImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IndiaWinsTAndPNoticesModelImpl indiaWinsTAndPNoticesModelImpl) {

		Object[] args = new Object[] {
			indiaWinsTAndPNoticesModelImpl.getCharts()
		};

		finderCache.putResult(
			_finderPathCountBygetTandPData_byChartNum, args, Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetTandPData_byChartNum, args,
			indiaWinsTAndPNoticesModelImpl);

		args = new Object[] {
			indiaWinsTAndPNoticesModelImpl.getCharts(),
			indiaWinsTAndPNoticesModelImpl.getIndiaWinsTAndPNoticesId()
		};

		finderCache.putResult(
			_finderPathCountBygetTandPData_byChartNumAndId, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetTandPData_byChartNumAndId, args,
			indiaWinsTAndPNoticesModelImpl);
	}

	/**
	 * Creates a new india wins t and p notices with the primary key. Does not add the india wins t and p notices to the database.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key for the new india wins t and p notices
	 * @return the new india wins t and p notices
	 */
	@Override
	public IndiaWinsTAndPNotices create(long indiaWinsTAndPNoticesId) {
		IndiaWinsTAndPNotices indiaWinsTAndPNotices =
			new IndiaWinsTAndPNoticesImpl();

		indiaWinsTAndPNotices.setNew(true);
		indiaWinsTAndPNotices.setPrimaryKey(indiaWinsTAndPNoticesId);

		indiaWinsTAndPNotices.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsTAndPNotices;
	}

	/**
	 * Removes the india wins t and p notices with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices remove(long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException {

		return remove((Serializable)indiaWinsTAndPNoticesId);
	}

	/**
	 * Removes the india wins t and p notices with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices remove(Serializable primaryKey)
		throws NoSuchIndiaWinsTAndPNoticesException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNotices indiaWinsTAndPNotices =
				(IndiaWinsTAndPNotices)session.get(
					IndiaWinsTAndPNoticesImpl.class, primaryKey);

			if (indiaWinsTAndPNotices == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsTAndPNoticesException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsTAndPNotices);
		}
		catch (NoSuchIndiaWinsTAndPNoticesException noSuchEntityException) {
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
	protected IndiaWinsTAndPNotices removeImpl(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsTAndPNotices)) {
				indiaWinsTAndPNotices = (IndiaWinsTAndPNotices)session.get(
					IndiaWinsTAndPNoticesImpl.class,
					indiaWinsTAndPNotices.getPrimaryKeyObj());
			}

			if (indiaWinsTAndPNotices != null) {
				session.delete(indiaWinsTAndPNotices);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsTAndPNotices != null) {
			clearCache(indiaWinsTAndPNotices);
		}

		return indiaWinsTAndPNotices;
	}

	@Override
	public IndiaWinsTAndPNotices updateImpl(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		boolean isNew = indiaWinsTAndPNotices.isNew();

		if (!(indiaWinsTAndPNotices instanceof
				IndiaWinsTAndPNoticesModelImpl)) {

			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsTAndPNotices.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsTAndPNotices);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsTAndPNotices proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsTAndPNotices implementation " +
					indiaWinsTAndPNotices.getClass());
		}

		IndiaWinsTAndPNoticesModelImpl indiaWinsTAndPNoticesModelImpl =
			(IndiaWinsTAndPNoticesModelImpl)indiaWinsTAndPNotices;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsTAndPNotices.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsTAndPNotices.setCreateDate(date);
			}
			else {
				indiaWinsTAndPNotices.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsTAndPNoticesModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsTAndPNotices.setModifiedDate(date);
			}
			else {
				indiaWinsTAndPNotices.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsTAndPNotices);
			}
			else {
				indiaWinsTAndPNotices = (IndiaWinsTAndPNotices)session.merge(
					indiaWinsTAndPNotices);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsTAndPNoticesImpl.class, indiaWinsTAndPNoticesModelImpl,
			false, true);

		cacheUniqueFindersCache(indiaWinsTAndPNoticesModelImpl);

		if (isNew) {
			indiaWinsTAndPNotices.setNew(false);
		}

		indiaWinsTAndPNotices.resetOriginalValues();

		return indiaWinsTAndPNotices;
	}

	/**
	 * Returns the india wins t and p notices with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsTAndPNoticesException {

		IndiaWinsTAndPNotices indiaWinsTAndPNotices = fetchByPrimaryKey(
			primaryKey);

		if (indiaWinsTAndPNotices == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsTAndPNoticesException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsTAndPNotices;
	}

	/**
	 * Returns the india wins t and p notices with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices findByPrimaryKey(long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException {

		return findByPrimaryKey((Serializable)indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the india wins t and p notices with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices, or <code>null</code> if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNotices fetchByPrimaryKey(
		long indiaWinsTAndPNoticesId) {

		return fetchByPrimaryKey((Serializable)indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns all the india wins t and p noticeses.
	 *
	 * @return the india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins t and p noticeses
	 */
	@Override
	public List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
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

		List<IndiaWinsTAndPNotices> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNotices>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICES);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSTANDPNOTICES;

				sql = sql.concat(IndiaWinsTAndPNoticesModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsTAndPNotices>)QueryUtil.list(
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
	 * Removes all the india wins t and p noticeses from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsTAndPNotices indiaWinsTAndPNotices : findAll()) {
			remove(indiaWinsTAndPNotices);
		}
	}

	/**
	 * Returns the number of india wins t and p noticeses.
	 *
	 * @return the number of india wins t and p noticeses
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(
					_SQL_COUNT_INDIAWINSTANDPNOTICES);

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
		return "indiaWinsTAndPNoticesId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSTANDPNOTICES;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsTAndPNoticesModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins t and p notices persistence.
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

		_finderPathWithPaginationFindBygetTandPNoticeData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetTandPNoticeData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetTandPNoticeData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetTandPNoticeData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetTandPNoticeData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetTandPNoticeData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathWithPaginationFindBystatusOfTAndPNotice = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBystatusOfTAndPNotice",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"statusOfTAndPNotice"}, true);

		_finderPathWithoutPaginationFindBystatusOfTAndPNotice = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBystatusOfTAndPNotice", new String[] {String.class.getName()},
			new String[] {"statusOfTAndPNotice"}, true);

		_finderPathCountBystatusOfTAndPNotice = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBystatusOfTAndPNotice", new String[] {String.class.getName()},
			new String[] {"statusOfTAndPNotice"}, false);

		_finderPathWithPaginationFindBygetTandPNoticeData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetTandPNoticeData_byChartNum",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"charts"}, true);

		_finderPathWithoutPaginationFindBygetTandPNoticeData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetTandPNoticeData_byChartNum",
				new String[] {String.class.getName()}, new String[] {"charts"},
				true);

		_finderPathCountBygetTandPNoticeData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetTandPNoticeData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetTandPData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetTandPData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			true);

		_finderPathCountBygetTandPData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetTandPData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetTandPData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetTandPData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsTAndPNoticesId"}, true);

		_finderPathCountBygetTandPData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetTandPData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsTAndPNoticesId"}, false);

		IndiaWinsTAndPNoticesUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsTAndPNoticesUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsTAndPNoticesImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSTANDPNOTICES =
		"SELECT indiaWinsTAndPNotices FROM IndiaWinsTAndPNotices indiaWinsTAndPNotices";

	private static final String _SQL_SELECT_INDIAWINSTANDPNOTICES_WHERE =
		"SELECT indiaWinsTAndPNotices FROM IndiaWinsTAndPNotices indiaWinsTAndPNotices WHERE ";

	private static final String _SQL_COUNT_INDIAWINSTANDPNOTICES =
		"SELECT COUNT(indiaWinsTAndPNotices) FROM IndiaWinsTAndPNotices indiaWinsTAndPNotices";

	private static final String _SQL_COUNT_INDIAWINSTANDPNOTICES_WHERE =
		"SELECT COUNT(indiaWinsTAndPNotices) FROM IndiaWinsTAndPNotices indiaWinsTAndPNotices WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"indiaWinsTAndPNotices.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsTAndPNotices exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiaWinsTAndPNotices exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsTAndPNoticesPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}