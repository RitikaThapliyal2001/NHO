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

import com.nho.service.exception.NoSuchIndiaWinsNavtexAddException;
import com.nho.service.model.IndiaWinsNavtexAdd;
import com.nho.service.model.IndiaWinsNavtexAddTable;
import com.nho.service.model.impl.IndiaWinsNavtexAddImpl;
import com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl;
import com.nho.service.service.persistence.IndiaWinsNavtexAddPersistence;
import com.nho.service.service.persistence.IndiaWinsNavtexAddUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the india wins navtex add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsNavtexAddPersistence.class)
public class IndiaWinsNavtexAddPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsNavtexAdd>
	implements IndiaWinsNavtexAddPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsNavtexAddUtil</code> to access the india wins navtex add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsNavtexAddImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBygetlatitude_longitude;
	private FinderPath _finderPathWithoutPaginationFindBygetlatitude_longitude;
	private FinderPath _finderPathCountBygetlatitude_longitude;

	/**
	 * Returns all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId) {

		return findBygetlatitude_longitude(
			indiaWinsNavtexId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of matching india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end) {

		return findBygetlatitude_longitude(indiaWinsNavtexId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return findBygetlatitude_longitude(
			indiaWinsNavtexId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetlatitude_longitude;
				finderArgs = new Object[] {indiaWinsNavtexId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetlatitude_longitude;
			finderArgs = new Object[] {
				indiaWinsNavtexId, start, end, orderByComparator
			};
		}

		List<IndiaWinsNavtexAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtexAdd>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavtexAdd indiaWinsNavtexAdd : list) {
					if (indiaWinsNavtexId !=
							indiaWinsNavtexAdd.getIndiaWinsNavtexId()) {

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

			sb.append(_SQL_SELECT_INDIAWINSNAVTEXADD_WHERE);

			sb.append(_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVTEXID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavtexAddModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(indiaWinsNavtexId);

				list = (List<IndiaWinsNavtexAdd>)QueryUtil.list(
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
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd findBygetlatitude_longitude_First(
			long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd =
			fetchBygetlatitude_longitude_First(
				indiaWinsNavtexId, orderByComparator);

		if (indiaWinsNavtexAdd != null) {
			return indiaWinsNavtexAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsNavtexId=");
		sb.append(indiaWinsNavtexId);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexAddException(sb.toString());
	}

	/**
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavtexId,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		List<IndiaWinsNavtexAdd> list = findBygetlatitude_longitude(
			indiaWinsNavtexId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd =
			fetchBygetlatitude_longitude_Last(
				indiaWinsNavtexId, orderByComparator);

		if (indiaWinsNavtexAdd != null) {
			return indiaWinsNavtexAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsNavtexId=");
		sb.append(indiaWinsNavtexId);

		sb.append("}");

		throw new NoSuchIndiaWinsNavtexAddException(sb.toString());
	}

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavtexId,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		int count = countBygetlatitude_longitude(indiaWinsNavtexId);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavtexAdd> list = findBygetlatitude_longitude(
			indiaWinsNavtexId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navtex adds before and after the current india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the current india wins navtex add
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiaWinsNavtexAddId, long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd = findByPrimaryKey(
			indiaWinsNavtexAddId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtexAdd[] array = new IndiaWinsNavtexAddImpl[3];

			array[0] = getBygetlatitude_longitude_PrevAndNext(
				session, indiaWinsNavtexAdd, indiaWinsNavtexId,
				orderByComparator, true);

			array[1] = indiaWinsNavtexAdd;

			array[2] = getBygetlatitude_longitude_PrevAndNext(
				session, indiaWinsNavtexAdd, indiaWinsNavtexId,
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

	protected IndiaWinsNavtexAdd getBygetlatitude_longitude_PrevAndNext(
		Session session, IndiaWinsNavtexAdd indiaWinsNavtexAdd,
		long indiaWinsNavtexId,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSNAVTEXADD_WHERE);

		sb.append(_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVTEXID_2);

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
			sb.append(IndiaWinsNavtexAddModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(indiaWinsNavtexId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavtexAdd)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavtexAdd> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navtex adds where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 */
	@Override
	public void removeBygetlatitude_longitude(long indiaWinsNavtexId) {
		for (IndiaWinsNavtexAdd indiaWinsNavtexAdd :
				findBygetlatitude_longitude(
					indiaWinsNavtexId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(indiaWinsNavtexAdd);
		}
	}

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	@Override
	public int countBygetlatitude_longitude(long indiaWinsNavtexId) {
		FinderPath finderPath = _finderPathCountBygetlatitude_longitude;

		Object[] finderArgs = new Object[] {indiaWinsNavtexId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEXADD_WHERE);

			sb.append(_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVTEXID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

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
		_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVTEXID_2 =
			"indiaWinsNavtexAdd.indiaWinsNavtexId = ?";

	private FinderPath _finderPathFetchByremoveLat_long_By_primary_key;
	private FinderPath _finderPathCountByremoveLat_long_By_primary_key;

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd findByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd =
			fetchByremoveLat_long_By_primary_key(indiaWinsNavtexId);

		if (indiaWinsNavtexAdd == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("indiaWinsNavtexId=");
			sb.append(indiaWinsNavtexId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsNavtexAddException(sb.toString());
		}

		return indiaWinsNavtexAdd;
	}

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId) {

		return fetchByremoveLat_long_By_primary_key(indiaWinsNavtexId, true);
	}

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId, boolean useFinderCache) {

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {indiaWinsNavtexId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByremoveLat_long_By_primary_key, finderArgs,
				this);
		}

		if (result instanceof IndiaWinsNavtexAdd) {
			IndiaWinsNavtexAdd indiaWinsNavtexAdd = (IndiaWinsNavtexAdd)result;

			if (indiaWinsNavtexId !=
					indiaWinsNavtexAdd.getIndiaWinsNavtexId()) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INDIAWINSNAVTEXADD_WHERE);

			sb.append(
				_FINDER_COLUMN_REMOVELAT_LONG_BY_PRIMARY_KEY_INDIAWINSNAVTEXID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(indiaWinsNavtexId);

				List<IndiaWinsNavtexAdd> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByremoveLat_long_By_primary_key,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {indiaWinsNavtexId};
							}

							_log.warn(
								"IndiaWinsNavtexAddPersistenceImpl.fetchByremoveLat_long_By_primary_key(long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsNavtexAdd indiaWinsNavtexAdd = list.get(0);

					result = indiaWinsNavtexAdd;

					cacheResult(indiaWinsNavtexAdd);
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
			return (IndiaWinsNavtexAdd)result;
		}
	}

	/**
	 * Removes the india wins navtex add where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex add that was removed
	 */
	@Override
	public IndiaWinsNavtexAdd removeByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd =
			findByremoveLat_long_By_primary_key(indiaWinsNavtexId);

		return remove(indiaWinsNavtexAdd);
	}

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	@Override
	public int countByremoveLat_long_By_primary_key(long indiaWinsNavtexId) {
		FinderPath finderPath = _finderPathCountByremoveLat_long_By_primary_key;

		Object[] finderArgs = new Object[] {indiaWinsNavtexId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVTEXADD_WHERE);

			sb.append(
				_FINDER_COLUMN_REMOVELAT_LONG_BY_PRIMARY_KEY_INDIAWINSNAVTEXID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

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
		_FINDER_COLUMN_REMOVELAT_LONG_BY_PRIMARY_KEY_INDIAWINSNAVTEXID_2 =
			"indiaWinsNavtexAdd.indiaWinsNavtexId = ?";

	public IndiaWinsNavtexAddPersistenceImpl() {
		setModelClass(IndiaWinsNavtexAdd.class);

		setModelImplClass(IndiaWinsNavtexAddImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsNavtexAddTable.INSTANCE);
	}

	/**
	 * Caches the india wins navtex add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 */
	@Override
	public void cacheResult(IndiaWinsNavtexAdd indiaWinsNavtexAdd) {
		entityCache.putResult(
			IndiaWinsNavtexAddImpl.class, indiaWinsNavtexAdd.getPrimaryKey(),
			indiaWinsNavtexAdd);

		finderCache.putResult(
			_finderPathFetchByremoveLat_long_By_primary_key,
			new Object[] {indiaWinsNavtexAdd.getIndiaWinsNavtexId()},
			indiaWinsNavtexAdd);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins navtex adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdds the india wins navtex adds
	 */
	@Override
	public void cacheResult(List<IndiaWinsNavtexAdd> indiaWinsNavtexAdds) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsNavtexAdds.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsNavtexAdd indiaWinsNavtexAdd : indiaWinsNavtexAdds) {
			if (entityCache.getResult(
					IndiaWinsNavtexAddImpl.class,
					indiaWinsNavtexAdd.getPrimaryKey()) == null) {

				cacheResult(indiaWinsNavtexAdd);
			}
		}
	}

	/**
	 * Clears the cache for all india wins navtex adds.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsNavtexAddImpl.class);

		finderCache.clearCache(IndiaWinsNavtexAddImpl.class);
	}

	/**
	 * Clears the cache for the india wins navtex add.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsNavtexAdd indiaWinsNavtexAdd) {
		entityCache.removeResult(
			IndiaWinsNavtexAddImpl.class, indiaWinsNavtexAdd);
	}

	@Override
	public void clearCache(List<IndiaWinsNavtexAdd> indiaWinsNavtexAdds) {
		for (IndiaWinsNavtexAdd indiaWinsNavtexAdd : indiaWinsNavtexAdds) {
			entityCache.removeResult(
				IndiaWinsNavtexAddImpl.class, indiaWinsNavtexAdd);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsNavtexAddImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IndiaWinsNavtexAddImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IndiaWinsNavtexAddModelImpl indiaWinsNavtexAddModelImpl) {

		Object[] args = new Object[] {
			indiaWinsNavtexAddModelImpl.getIndiaWinsNavtexId()
		};

		finderCache.putResult(
			_finderPathCountByremoveLat_long_By_primary_key, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchByremoveLat_long_By_primary_key, args,
			indiaWinsNavtexAddModelImpl);
	}

	/**
	 * Creates a new india wins navtex add with the primary key. Does not add the india wins navtex add to the database.
	 *
	 * @param indiaWinsNavtexAddId the primary key for the new india wins navtex add
	 * @return the new india wins navtex add
	 */
	@Override
	public IndiaWinsNavtexAdd create(long indiaWinsNavtexAddId) {
		IndiaWinsNavtexAdd indiaWinsNavtexAdd = new IndiaWinsNavtexAddImpl();

		indiaWinsNavtexAdd.setNew(true);
		indiaWinsNavtexAdd.setPrimaryKey(indiaWinsNavtexAddId);

		indiaWinsNavtexAdd.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsNavtexAdd;
	}

	/**
	 * Removes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd remove(long indiaWinsNavtexAddId)
		throws NoSuchIndiaWinsNavtexAddException {

		return remove((Serializable)indiaWinsNavtexAddId);
	}

	/**
	 * Removes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd remove(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexAddException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtexAdd indiaWinsNavtexAdd =
				(IndiaWinsNavtexAdd)session.get(
					IndiaWinsNavtexAddImpl.class, primaryKey);

			if (indiaWinsNavtexAdd == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsNavtexAddException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsNavtexAdd);
		}
		catch (NoSuchIndiaWinsNavtexAddException noSuchEntityException) {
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
	protected IndiaWinsNavtexAdd removeImpl(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsNavtexAdd)) {
				indiaWinsNavtexAdd = (IndiaWinsNavtexAdd)session.get(
					IndiaWinsNavtexAddImpl.class,
					indiaWinsNavtexAdd.getPrimaryKeyObj());
			}

			if (indiaWinsNavtexAdd != null) {
				session.delete(indiaWinsNavtexAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsNavtexAdd != null) {
			clearCache(indiaWinsNavtexAdd);
		}

		return indiaWinsNavtexAdd;
	}

	@Override
	public IndiaWinsNavtexAdd updateImpl(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		boolean isNew = indiaWinsNavtexAdd.isNew();

		if (!(indiaWinsNavtexAdd instanceof IndiaWinsNavtexAddModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsNavtexAdd.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsNavtexAdd);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsNavtexAdd proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsNavtexAdd implementation " +
					indiaWinsNavtexAdd.getClass());
		}

		IndiaWinsNavtexAddModelImpl indiaWinsNavtexAddModelImpl =
			(IndiaWinsNavtexAddModelImpl)indiaWinsNavtexAdd;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsNavtexAdd.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsNavtexAdd.setCreateDate(date);
			}
			else {
				indiaWinsNavtexAdd.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsNavtexAddModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsNavtexAdd.setModifiedDate(date);
			}
			else {
				indiaWinsNavtexAdd.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsNavtexAdd);
			}
			else {
				indiaWinsNavtexAdd = (IndiaWinsNavtexAdd)session.merge(
					indiaWinsNavtexAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsNavtexAddImpl.class, indiaWinsNavtexAddModelImpl, false,
			true);

		cacheUniqueFindersCache(indiaWinsNavtexAddModelImpl);

		if (isNew) {
			indiaWinsNavtexAdd.setNew(false);
		}

		indiaWinsNavtexAdd.resetOriginalValues();

		return indiaWinsNavtexAdd;
	}

	/**
	 * Returns the india wins navtex add with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexAddException {

		IndiaWinsNavtexAdd indiaWinsNavtexAdd = fetchByPrimaryKey(primaryKey);

		if (indiaWinsNavtexAdd == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsNavtexAddException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsNavtexAdd;
	}

	/**
	 * Returns the india wins navtex add with the primary key or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd findByPrimaryKey(long indiaWinsNavtexAddId)
		throws NoSuchIndiaWinsNavtexAddException {

		return findByPrimaryKey((Serializable)indiaWinsNavtexAddId);
	}

	/**
	 * Returns the india wins navtex add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add, or <code>null</code> if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtexAdd fetchByPrimaryKey(long indiaWinsNavtexAddId) {
		return fetchByPrimaryKey((Serializable)indiaWinsNavtexAddId);
	}

	/**
	 * Returns all the india wins navtex adds.
	 *
	 * @return the india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtex adds
	 */
	@Override
	public List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator,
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

		List<IndiaWinsNavtexAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtexAdd>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSNAVTEXADD);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSNAVTEXADD;

				sql = sql.concat(IndiaWinsNavtexAddModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsNavtexAdd>)QueryUtil.list(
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
	 * Removes all the india wins navtex adds from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsNavtexAdd indiaWinsNavtexAdd : findAll()) {
			remove(indiaWinsNavtexAdd);
		}
	}

	/**
	 * Returns the number of india wins navtex adds.
	 *
	 * @return the number of india wins navtex adds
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
					_SQL_COUNT_INDIAWINSNAVTEXADD);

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
		return "indiaWinsNavtexAddId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSNAVTEXADD;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsNavtexAddModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins navtex add persistence.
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

		_finderPathWithPaginationFindBygetlatitude_longitude = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBygetlatitude_longitude",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"indiaWinsNavtexId"}, true);

		_finderPathWithoutPaginationFindBygetlatitude_longitude =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetlatitude_longitude",
				new String[] {Long.class.getName()},
				new String[] {"indiaWinsNavtexId"}, true);

		_finderPathCountBygetlatitude_longitude = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetlatitude_longitude", new String[] {Long.class.getName()},
			new String[] {"indiaWinsNavtexId"}, false);

		_finderPathFetchByremoveLat_long_By_primary_key = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByremoveLat_long_By_primary_key",
			new String[] {Long.class.getName()},
			new String[] {"indiaWinsNavtexId"}, true);

		_finderPathCountByremoveLat_long_By_primary_key = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByremoveLat_long_By_primary_key",
			new String[] {Long.class.getName()},
			new String[] {"indiaWinsNavtexId"}, false);

		IndiaWinsNavtexAddUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsNavtexAddUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsNavtexAddImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSNAVTEXADD =
		"SELECT indiaWinsNavtexAdd FROM IndiaWinsNavtexAdd indiaWinsNavtexAdd";

	private static final String _SQL_SELECT_INDIAWINSNAVTEXADD_WHERE =
		"SELECT indiaWinsNavtexAdd FROM IndiaWinsNavtexAdd indiaWinsNavtexAdd WHERE ";

	private static final String _SQL_COUNT_INDIAWINSNAVTEXADD =
		"SELECT COUNT(indiaWinsNavtexAdd) FROM IndiaWinsNavtexAdd indiaWinsNavtexAdd";

	private static final String _SQL_COUNT_INDIAWINSNAVTEXADD_WHERE =
		"SELECT COUNT(indiaWinsNavtexAdd) FROM IndiaWinsNavtexAdd indiaWinsNavtexAdd WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "indiaWinsNavtexAdd.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsNavtexAdd exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiaWinsNavtexAdd exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsNavtexAddPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}