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

import com.nho.service.exception.NoSuchINTMChartsException;
import com.nho.service.model.INTMCharts;
import com.nho.service.model.INTMChartsTable;
import com.nho.service.model.impl.INTMChartsImpl;
import com.nho.service.model.impl.INTMChartsModelImpl;
import com.nho.service.service.persistence.INTMChartsPersistence;
import com.nho.service.service.persistence.INTMChartsUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the intm charts service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = INTMChartsPersistence.class)
public class INTMChartsPersistenceImpl
	extends BasePersistenceImpl<INTMCharts> implements INTMChartsPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>INTMChartsUtil</code> to access the intm charts persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		INTMChartsImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBynoticeId;
	private FinderPath _finderPathWithoutPaginationFindBynoticeId;
	private FinderPath _finderPathCountBynoticeId;

	/**
	 * Returns all the intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the matching intm chartses
	 */
	@Override
	public List<INTMCharts> findBynoticeId(long noticeId) {
		return findBynoticeId(
			noticeId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findBynoticeId(long noticeId, int start, int end) {
		return findBynoticeId(noticeId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator) {

		return findBynoticeId(noticeId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBynoticeId;
				finderArgs = new Object[] {noticeId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBynoticeId;
			finderArgs = new Object[] {noticeId, start, end, orderByComparator};
		}

		List<INTMCharts> list = null;

		if (useFinderCache) {
			list = (List<INTMCharts>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (INTMCharts intmCharts : list) {
					if (noticeId != intmCharts.getNoticeId()) {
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

			sb.append(_SQL_SELECT_INTMCHARTS_WHERE);

			sb.append(_FINDER_COLUMN_NOTICEID_NOTICEID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(INTMChartsModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(noticeId);

				list = (List<INTMCharts>)QueryUtil.list(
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
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts findBynoticeId_First(
			long noticeId, OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = fetchBynoticeId_First(
			noticeId, orderByComparator);

		if (intmCharts != null) {
			return intmCharts;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("noticeId=");
		sb.append(noticeId);

		sb.append("}");

		throw new NoSuchINTMChartsException(sb.toString());
	}

	/**
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts fetchBynoticeId_First(
		long noticeId, OrderByComparator<INTMCharts> orderByComparator) {

		List<INTMCharts> list = findBynoticeId(
			noticeId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts findBynoticeId_Last(
			long noticeId, OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = fetchBynoticeId_Last(
			noticeId, orderByComparator);

		if (intmCharts != null) {
			return intmCharts;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("noticeId=");
		sb.append(noticeId);

		sb.append("}");

		throw new NoSuchINTMChartsException(sb.toString());
	}

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts fetchBynoticeId_Last(
		long noticeId, OrderByComparator<INTMCharts> orderByComparator) {

		int count = countBynoticeId(noticeId);

		if (count == 0) {
			return null;
		}

		List<INTMCharts> list = findBynoticeId(
			noticeId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm chartses before and after the current intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param intmChartsId the primary key of the current intm charts
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts[] findBynoticeId_PrevAndNext(
			long intmChartsId, long noticeId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = findByPrimaryKey(intmChartsId);

		Session session = null;

		try {
			session = openSession();

			INTMCharts[] array = new INTMChartsImpl[3];

			array[0] = getBynoticeId_PrevAndNext(
				session, intmCharts, noticeId, orderByComparator, true);

			array[1] = intmCharts;

			array[2] = getBynoticeId_PrevAndNext(
				session, intmCharts, noticeId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected INTMCharts getBynoticeId_PrevAndNext(
		Session session, INTMCharts intmCharts, long noticeId,
		OrderByComparator<INTMCharts> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INTMCHARTS_WHERE);

		sb.append(_FINDER_COLUMN_NOTICEID_NOTICEID_2);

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
			sb.append(INTMChartsModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(noticeId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(intmCharts)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<INTMCharts> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm chartses where noticeId = &#63; from the database.
	 *
	 * @param noticeId the notice ID
	 */
	@Override
	public void removeBynoticeId(long noticeId) {
		for (INTMCharts intmCharts :
				findBynoticeId(
					noticeId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(intmCharts);
		}
	}

	/**
	 * Returns the number of intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the number of matching intm chartses
	 */
	@Override
	public int countBynoticeId(long noticeId) {
		FinderPath finderPath = _finderPathCountBynoticeId;

		Object[] finderArgs = new Object[] {noticeId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMCHARTS_WHERE);

			sb.append(_FINDER_COLUMN_NOTICEID_NOTICEID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(noticeId);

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

	private static final String _FINDER_COLUMN_NOTICEID_NOTICEID_2 =
		"intmCharts.noticeId = ?";

	private FinderPath _finderPathWithPaginationFindByintmChartIntId;
	private FinderPath _finderPathWithoutPaginationFindByintmChartIntId;
	private FinderPath _finderPathCountByintmChartIntId;

	/**
	 * Returns all the intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the matching intm chartses
	 */
	@Override
	public List<INTMCharts> findByintmChartIntId(long intmChartIntId) {
		return findByintmChartIntId(
			intmChartIntId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end) {

		return findByintmChartIntId(intmChartIntId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator) {

		return findByintmChartIntId(
			intmChartIntId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chartses
	 */
	@Override
	public List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByintmChartIntId;
				finderArgs = new Object[] {intmChartIntId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByintmChartIntId;
			finderArgs = new Object[] {
				intmChartIntId, start, end, orderByComparator
			};
		}

		List<INTMCharts> list = null;

		if (useFinderCache) {
			list = (List<INTMCharts>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (INTMCharts intmCharts : list) {
					if (intmChartIntId != intmCharts.getIntmChartIntId()) {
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

			sb.append(_SQL_SELECT_INTMCHARTS_WHERE);

			sb.append(_FINDER_COLUMN_INTMCHARTINTID_INTMCHARTINTID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(INTMChartsModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(intmChartIntId);

				list = (List<INTMCharts>)QueryUtil.list(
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
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts findByintmChartIntId_First(
			long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = fetchByintmChartIntId_First(
			intmChartIntId, orderByComparator);

		if (intmCharts != null) {
			return intmCharts;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("intmChartIntId=");
		sb.append(intmChartIntId);

		sb.append("}");

		throw new NoSuchINTMChartsException(sb.toString());
	}

	/**
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts fetchByintmChartIntId_First(
		long intmChartIntId, OrderByComparator<INTMCharts> orderByComparator) {

		List<INTMCharts> list = findByintmChartIntId(
			intmChartIntId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts findByintmChartIntId_Last(
			long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = fetchByintmChartIntId_Last(
			intmChartIntId, orderByComparator);

		if (intmCharts != null) {
			return intmCharts;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("intmChartIntId=");
		sb.append(intmChartIntId);

		sb.append("}");

		throw new NoSuchINTMChartsException(sb.toString());
	}

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	@Override
	public INTMCharts fetchByintmChartIntId_Last(
		long intmChartIntId, OrderByComparator<INTMCharts> orderByComparator) {

		int count = countByintmChartIntId(intmChartIntId);

		if (count == 0) {
			return null;
		}

		List<INTMCharts> list = findByintmChartIntId(
			intmChartIntId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm chartses before and after the current intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartsId the primary key of the current intm charts
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts[] findByintmChartIntId_PrevAndNext(
			long intmChartsId, long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = findByPrimaryKey(intmChartsId);

		Session session = null;

		try {
			session = openSession();

			INTMCharts[] array = new INTMChartsImpl[3];

			array[0] = getByintmChartIntId_PrevAndNext(
				session, intmCharts, intmChartIntId, orderByComparator, true);

			array[1] = intmCharts;

			array[2] = getByintmChartIntId_PrevAndNext(
				session, intmCharts, intmChartIntId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected INTMCharts getByintmChartIntId_PrevAndNext(
		Session session, INTMCharts intmCharts, long intmChartIntId,
		OrderByComparator<INTMCharts> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INTMCHARTS_WHERE);

		sb.append(_FINDER_COLUMN_INTMCHARTINTID_INTMCHARTINTID_2);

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
			sb.append(INTMChartsModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(intmChartIntId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(intmCharts)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<INTMCharts> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm chartses where intmChartIntId = &#63; from the database.
	 *
	 * @param intmChartIntId the intm chart int ID
	 */
	@Override
	public void removeByintmChartIntId(long intmChartIntId) {
		for (INTMCharts intmCharts :
				findByintmChartIntId(
					intmChartIntId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(intmCharts);
		}
	}

	/**
	 * Returns the number of intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the number of matching intm chartses
	 */
	@Override
	public int countByintmChartIntId(long intmChartIntId) {
		FinderPath finderPath = _finderPathCountByintmChartIntId;

		Object[] finderArgs = new Object[] {intmChartIntId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMCHARTS_WHERE);

			sb.append(_FINDER_COLUMN_INTMCHARTINTID_INTMCHARTINTID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(intmChartIntId);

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

	private static final String _FINDER_COLUMN_INTMCHARTINTID_INTMCHARTINTID_2 =
		"intmCharts.intmChartIntId = ?";

	public INTMChartsPersistenceImpl() {
		setModelClass(INTMCharts.class);

		setModelImplClass(INTMChartsImpl.class);
		setModelPKClass(long.class);

		setTable(INTMChartsTable.INSTANCE);
	}

	/**
	 * Caches the intm charts in the entity cache if it is enabled.
	 *
	 * @param intmCharts the intm charts
	 */
	@Override
	public void cacheResult(INTMCharts intmCharts) {
		entityCache.putResult(
			INTMChartsImpl.class, intmCharts.getPrimaryKey(), intmCharts);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the intm chartses in the entity cache if it is enabled.
	 *
	 * @param intmChartses the intm chartses
	 */
	@Override
	public void cacheResult(List<INTMCharts> intmChartses) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (intmChartses.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (INTMCharts intmCharts : intmChartses) {
			if (entityCache.getResult(
					INTMChartsImpl.class, intmCharts.getPrimaryKey()) == null) {

				cacheResult(intmCharts);
			}
		}
	}

	/**
	 * Clears the cache for all intm chartses.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(INTMChartsImpl.class);

		finderCache.clearCache(INTMChartsImpl.class);
	}

	/**
	 * Clears the cache for the intm charts.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(INTMCharts intmCharts) {
		entityCache.removeResult(INTMChartsImpl.class, intmCharts);
	}

	@Override
	public void clearCache(List<INTMCharts> intmChartses) {
		for (INTMCharts intmCharts : intmChartses) {
			entityCache.removeResult(INTMChartsImpl.class, intmCharts);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(INTMChartsImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(INTMChartsImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new intm charts with the primary key. Does not add the intm charts to the database.
	 *
	 * @param intmChartsId the primary key for the new intm charts
	 * @return the new intm charts
	 */
	@Override
	public INTMCharts create(long intmChartsId) {
		INTMCharts intmCharts = new INTMChartsImpl();

		intmCharts.setNew(true);
		intmCharts.setPrimaryKey(intmChartsId);

		intmCharts.setCompanyId(CompanyThreadLocal.getCompanyId());

		return intmCharts;
	}

	/**
	 * Removes the intm charts with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts that was removed
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts remove(long intmChartsId)
		throws NoSuchINTMChartsException {

		return remove((Serializable)intmChartsId);
	}

	/**
	 * Removes the intm charts with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the intm charts
	 * @return the intm charts that was removed
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts remove(Serializable primaryKey)
		throws NoSuchINTMChartsException {

		Session session = null;

		try {
			session = openSession();

			INTMCharts intmCharts = (INTMCharts)session.get(
				INTMChartsImpl.class, primaryKey);

			if (intmCharts == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchINTMChartsException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(intmCharts);
		}
		catch (NoSuchINTMChartsException noSuchEntityException) {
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
	protected INTMCharts removeImpl(INTMCharts intmCharts) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(intmCharts)) {
				intmCharts = (INTMCharts)session.get(
					INTMChartsImpl.class, intmCharts.getPrimaryKeyObj());
			}

			if (intmCharts != null) {
				session.delete(intmCharts);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (intmCharts != null) {
			clearCache(intmCharts);
		}

		return intmCharts;
	}

	@Override
	public INTMCharts updateImpl(INTMCharts intmCharts) {
		boolean isNew = intmCharts.isNew();

		if (!(intmCharts instanceof INTMChartsModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(intmCharts.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(intmCharts);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in intmCharts proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom INTMCharts implementation " +
					intmCharts.getClass());
		}

		INTMChartsModelImpl intmChartsModelImpl =
			(INTMChartsModelImpl)intmCharts;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (intmCharts.getCreateDate() == null)) {
			if (serviceContext == null) {
				intmCharts.setCreateDate(date);
			}
			else {
				intmCharts.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!intmChartsModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				intmCharts.setModifiedDate(date);
			}
			else {
				intmCharts.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(intmCharts);
			}
			else {
				intmCharts = (INTMCharts)session.merge(intmCharts);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			INTMChartsImpl.class, intmChartsModelImpl, false, true);

		if (isNew) {
			intmCharts.setNew(false);
		}

		intmCharts.resetOriginalValues();

		return intmCharts;
	}

	/**
	 * Returns the intm charts with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the intm charts
	 * @return the intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts findByPrimaryKey(Serializable primaryKey)
		throws NoSuchINTMChartsException {

		INTMCharts intmCharts = fetchByPrimaryKey(primaryKey);

		if (intmCharts == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchINTMChartsException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return intmCharts;
	}

	/**
	 * Returns the intm charts with the primary key or throws a <code>NoSuchINTMChartsException</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts findByPrimaryKey(long intmChartsId)
		throws NoSuchINTMChartsException {

		return findByPrimaryKey((Serializable)intmChartsId);
	}

	/**
	 * Returns the intm charts with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts, or <code>null</code> if a intm charts with the primary key could not be found
	 */
	@Override
	public INTMCharts fetchByPrimaryKey(long intmChartsId) {
		return fetchByPrimaryKey((Serializable)intmChartsId);
	}

	/**
	 * Returns all the intm chartses.
	 *
	 * @return the intm chartses
	 */
	@Override
	public List<INTMCharts> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of intm chartses
	 */
	@Override
	public List<INTMCharts> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm chartses
	 */
	@Override
	public List<INTMCharts> findAll(
		int start, int end, OrderByComparator<INTMCharts> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm chartses
	 */
	@Override
	public List<INTMCharts> findAll(
		int start, int end, OrderByComparator<INTMCharts> orderByComparator,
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

		List<INTMCharts> list = null;

		if (useFinderCache) {
			list = (List<INTMCharts>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INTMCHARTS);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INTMCHARTS;

				sql = sql.concat(INTMChartsModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<INTMCharts>)QueryUtil.list(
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
	 * Removes all the intm chartses from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (INTMCharts intmCharts : findAll()) {
			remove(intmCharts);
		}
	}

	/**
	 * Returns the number of intm chartses.
	 *
	 * @return the number of intm chartses
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INTMCHARTS);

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
		return "intmChartsId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INTMCHARTS;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return INTMChartsModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the intm charts persistence.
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

		_finderPathWithPaginationFindBynoticeId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBynoticeId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"noticeId"}, true);

		_finderPathWithoutPaginationFindBynoticeId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBynoticeId",
			new String[] {Long.class.getName()}, new String[] {"noticeId"},
			true);

		_finderPathCountBynoticeId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBynoticeId",
			new String[] {Long.class.getName()}, new String[] {"noticeId"},
			false);

		_finderPathWithPaginationFindByintmChartIntId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByintmChartIntId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"intmChartIntId"}, true);

		_finderPathWithoutPaginationFindByintmChartIntId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByintmChartIntId",
			new String[] {Long.class.getName()},
			new String[] {"intmChartIntId"}, true);

		_finderPathCountByintmChartIntId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByintmChartIntId",
			new String[] {Long.class.getName()},
			new String[] {"intmChartIntId"}, false);

		INTMChartsUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		INTMChartsUtil.setPersistence(null);

		entityCache.removeCache(INTMChartsImpl.class.getName());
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

	private static final String _SQL_SELECT_INTMCHARTS =
		"SELECT intmCharts FROM INTMCharts intmCharts";

	private static final String _SQL_SELECT_INTMCHARTS_WHERE =
		"SELECT intmCharts FROM INTMCharts intmCharts WHERE ";

	private static final String _SQL_COUNT_INTMCHARTS =
		"SELECT COUNT(intmCharts) FROM INTMCharts intmCharts";

	private static final String _SQL_COUNT_INTMCHARTS_WHERE =
		"SELECT COUNT(intmCharts) FROM INTMCharts intmCharts WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "intmCharts.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No INTMCharts exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No INTMCharts exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		INTMChartsPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}