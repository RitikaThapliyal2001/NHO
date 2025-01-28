/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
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

import com.nho.service.exception.NoSuchIndiaWinsTAndPNoticeAddException;
import com.nho.service.model.IndiaWinsTAndPNoticeAdd;
import com.nho.service.model.IndiaWinsTAndPNoticeAddTable;
import com.nho.service.model.impl.IndiaWinsTAndPNoticeAddImpl;
import com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl;
import com.nho.service.service.persistence.IndiaWinsTAndPNoticeAddPersistence;
import com.nho.service.service.persistence.IndiaWinsTAndPNoticeAddUtil;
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
 * The persistence implementation for the india wins t and p notice add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsTAndPNoticeAddPersistence.class)
public class IndiaWinsTAndPNoticeAddPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsTAndPNoticeAdd>
	implements IndiaWinsTAndPNoticeAddPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsTAndPNoticeAddUtil</code> to access the india wins t and p notice add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsTAndPNoticeAddImpl.class.getName();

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
	 * Returns all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId) {

		return findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
	}

	/**
	 * Returns a range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of matching india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end) {

		return findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetlatitude_longitude;
				finderArgs = new Object[] {indiaWinsTAndPNoticesId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetlatitude_longitude;
			finderArgs = new Object[] {
				indiaWinsTAndPNoticesId, start, end, orderByComparator
			};
		}

		List<IndiaWinsTAndPNoticeAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNoticeAdd>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd : list) {
					if (indiaWinsTAndPNoticesId !=
							indiaWinsTAndPNoticeAdd.
								getIndiaWinsTAndPNoticesId()) {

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

			sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICEADD_WHERE);

			sb.append(
				_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSTANDPNOTICESID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsTAndPNoticeAddModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(indiaWinsTAndPNoticesId);

				list = (List<IndiaWinsTAndPNoticeAdd>)QueryUtil.list(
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
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_First(
			long indiaWinsTAndPNoticesId,
			OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd =
			fetchBygetlatitude_longitude_First(
				indiaWinsTAndPNoticesId, orderByComparator);

		if (indiaWinsTAndPNoticeAdd != null) {
			return indiaWinsTAndPNoticeAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsTAndPNoticesId=");
		sb.append(indiaWinsTAndPNoticesId);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticeAddException(sb.toString());
	}

	/**
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_First(
		long indiaWinsTAndPNoticesId,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		List<IndiaWinsTAndPNoticeAdd> list = findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_Last(
			long indiaWinsTAndPNoticesId,
			OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd =
			fetchBygetlatitude_longitude_Last(
				indiaWinsTAndPNoticesId, orderByComparator);

		if (indiaWinsTAndPNoticeAdd != null) {
			return indiaWinsTAndPNoticeAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsTAndPNoticesId=");
		sb.append(indiaWinsTAndPNoticesId);

		sb.append("}");

		throw new NoSuchIndiaWinsTAndPNoticeAddException(sb.toString());
	}

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsTAndPNoticesId,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		int count = countBygetlatitude_longitude(indiaWinsTAndPNoticesId);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsTAndPNoticeAdd> list = findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins t and p notice adds before and after the current india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the current india wins t and p notice add
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiaWinsTAndPNoticeAddId, long indiaWinsTAndPNoticesId,
			OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd = findByPrimaryKey(
			indiaWinsTAndPNoticeAddId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNoticeAdd[] array =
				new IndiaWinsTAndPNoticeAddImpl[3];

			array[0] = getBygetlatitude_longitude_PrevAndNext(
				session, indiaWinsTAndPNoticeAdd, indiaWinsTAndPNoticesId,
				orderByComparator, true);

			array[1] = indiaWinsTAndPNoticeAdd;

			array[2] = getBygetlatitude_longitude_PrevAndNext(
				session, indiaWinsTAndPNoticeAdd, indiaWinsTAndPNoticesId,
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

	protected IndiaWinsTAndPNoticeAdd getBygetlatitude_longitude_PrevAndNext(
		Session session, IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd,
		long indiaWinsTAndPNoticesId,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICEADD_WHERE);

		sb.append(
			_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSTANDPNOTICESID_2);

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
			sb.append(IndiaWinsTAndPNoticeAddModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(indiaWinsTAndPNoticesId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsTAndPNoticeAdd)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsTAndPNoticeAdd> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 */
	@Override
	public void removeBygetlatitude_longitude(long indiaWinsTAndPNoticesId) {
		for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd :
				findBygetlatitude_longitude(
					indiaWinsTAndPNoticesId, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(indiaWinsTAndPNoticeAdd);
		}
	}

	/**
	 * Returns the number of india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p notice adds
	 */
	@Override
	public int countBygetlatitude_longitude(long indiaWinsTAndPNoticesId) {
		FinderPath finderPath = _finderPathCountBygetlatitude_longitude;

		Object[] finderArgs = new Object[] {indiaWinsTAndPNoticesId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSTANDPNOTICEADD_WHERE);

			sb.append(
				_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSTANDPNOTICESID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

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
		_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSTANDPNOTICESID_2 =
			"indiaWinsTAndPNoticeAdd.indiaWinsTAndPNoticesId = ?";

	public IndiaWinsTAndPNoticeAddPersistenceImpl() {
		setModelClass(IndiaWinsTAndPNoticeAdd.class);

		setModelImplClass(IndiaWinsTAndPNoticeAddImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsTAndPNoticeAddTable.INSTANCE);
	}

	/**
	 * Caches the india wins t and p notice add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 */
	@Override
	public void cacheResult(IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {
		entityCache.putResult(
			IndiaWinsTAndPNoticeAddImpl.class,
			indiaWinsTAndPNoticeAdd.getPrimaryKey(), indiaWinsTAndPNoticeAdd);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins t and p notice adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdds the india wins t and p notice adds
	 */
	@Override
	public void cacheResult(
		List<IndiaWinsTAndPNoticeAdd> indiaWinsTAndPNoticeAdds) {

		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsTAndPNoticeAdds.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd :
				indiaWinsTAndPNoticeAdds) {

			if (entityCache.getResult(
					IndiaWinsTAndPNoticeAddImpl.class,
					indiaWinsTAndPNoticeAdd.getPrimaryKey()) == null) {

				cacheResult(indiaWinsTAndPNoticeAdd);
			}
		}
	}

	/**
	 * Clears the cache for all india wins t and p notice adds.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsTAndPNoticeAddImpl.class);

		finderCache.clearCache(IndiaWinsTAndPNoticeAddImpl.class);
	}

	/**
	 * Clears the cache for the india wins t and p notice add.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {
		entityCache.removeResult(
			IndiaWinsTAndPNoticeAddImpl.class, indiaWinsTAndPNoticeAdd);
	}

	@Override
	public void clearCache(
		List<IndiaWinsTAndPNoticeAdd> indiaWinsTAndPNoticeAdds) {

		for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd :
				indiaWinsTAndPNoticeAdds) {

			entityCache.removeResult(
				IndiaWinsTAndPNoticeAddImpl.class, indiaWinsTAndPNoticeAdd);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsTAndPNoticeAddImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(
				IndiaWinsTAndPNoticeAddImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd create(long indiaWinsTAndPNoticeAddId) {
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd =
			new IndiaWinsTAndPNoticeAddImpl();

		indiaWinsTAndPNoticeAdd.setNew(true);
		indiaWinsTAndPNoticeAdd.setPrimaryKey(indiaWinsTAndPNoticeAddId);

		indiaWinsTAndPNoticeAdd.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsTAndPNoticeAdd;
	}

	/**
	 * Removes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd remove(long indiaWinsTAndPNoticeAddId)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		return remove((Serializable)indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Removes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd remove(Serializable primaryKey)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd =
				(IndiaWinsTAndPNoticeAdd)session.get(
					IndiaWinsTAndPNoticeAddImpl.class, primaryKey);

			if (indiaWinsTAndPNoticeAdd == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsTAndPNoticeAddException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsTAndPNoticeAdd);
		}
		catch (NoSuchIndiaWinsTAndPNoticeAddException noSuchEntityException) {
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
	protected IndiaWinsTAndPNoticeAdd removeImpl(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsTAndPNoticeAdd)) {
				indiaWinsTAndPNoticeAdd = (IndiaWinsTAndPNoticeAdd)session.get(
					IndiaWinsTAndPNoticeAddImpl.class,
					indiaWinsTAndPNoticeAdd.getPrimaryKeyObj());
			}

			if (indiaWinsTAndPNoticeAdd != null) {
				session.delete(indiaWinsTAndPNoticeAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsTAndPNoticeAdd != null) {
			clearCache(indiaWinsTAndPNoticeAdd);
		}

		return indiaWinsTAndPNoticeAdd;
	}

	@Override
	public IndiaWinsTAndPNoticeAdd updateImpl(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		boolean isNew = indiaWinsTAndPNoticeAdd.isNew();

		if (!(indiaWinsTAndPNoticeAdd instanceof
				IndiaWinsTAndPNoticeAddModelImpl)) {

			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsTAndPNoticeAdd.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsTAndPNoticeAdd);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsTAndPNoticeAdd proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsTAndPNoticeAdd implementation " +
					indiaWinsTAndPNoticeAdd.getClass());
		}

		IndiaWinsTAndPNoticeAddModelImpl indiaWinsTAndPNoticeAddModelImpl =
			(IndiaWinsTAndPNoticeAddModelImpl)indiaWinsTAndPNoticeAdd;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsTAndPNoticeAdd.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsTAndPNoticeAdd.setCreateDate(date);
			}
			else {
				indiaWinsTAndPNoticeAdd.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsTAndPNoticeAddModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsTAndPNoticeAdd.setModifiedDate(date);
			}
			else {
				indiaWinsTAndPNoticeAdd.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsTAndPNoticeAdd);
			}
			else {
				indiaWinsTAndPNoticeAdd =
					(IndiaWinsTAndPNoticeAdd)session.merge(
						indiaWinsTAndPNoticeAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsTAndPNoticeAddImpl.class, indiaWinsTAndPNoticeAddModelImpl,
			false, true);

		if (isNew) {
			indiaWinsTAndPNoticeAdd.setNew(false);
		}

		indiaWinsTAndPNoticeAdd.resetOriginalValues();

		return indiaWinsTAndPNoticeAdd;
	}

	/**
	 * Returns the india wins t and p notice add with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd = fetchByPrimaryKey(
			primaryKey);

		if (indiaWinsTAndPNoticeAdd == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsTAndPNoticeAddException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsTAndPNoticeAdd;
	}

	/**
	 * Returns the india wins t and p notice add with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticeAddException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd findByPrimaryKey(
			long indiaWinsTAndPNoticeAddId)
		throws NoSuchIndiaWinsTAndPNoticeAddException {

		return findByPrimaryKey((Serializable)indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns the india wins t and p notice add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add, or <code>null</code> if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public IndiaWinsTAndPNoticeAdd fetchByPrimaryKey(
		long indiaWinsTAndPNoticeAddId) {

		return fetchByPrimaryKey((Serializable)indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns all the india wins t and p notice adds.
	 *
	 * @return the india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins t and p notice adds
	 */
	@Override
	public List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator,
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

		List<IndiaWinsTAndPNoticeAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsTAndPNoticeAdd>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSTANDPNOTICEADD);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSTANDPNOTICEADD;

				sql = sql.concat(
					IndiaWinsTAndPNoticeAddModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsTAndPNoticeAdd>)QueryUtil.list(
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
	 * Removes all the india wins t and p notice adds from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd : findAll()) {
			remove(indiaWinsTAndPNoticeAdd);
		}
	}

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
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
					_SQL_COUNT_INDIAWINSTANDPNOTICEADD);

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
		return "indiaWinsTAndPNoticeAddId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSTANDPNOTICEADD;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsTAndPNoticeAddModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins t and p notice add persistence.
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
			new String[] {"indiaWinsTAndPNoticesId"}, true);

		_finderPathWithoutPaginationFindBygetlatitude_longitude =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetlatitude_longitude",
				new String[] {Long.class.getName()},
				new String[] {"indiaWinsTAndPNoticesId"}, true);

		_finderPathCountBygetlatitude_longitude = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetlatitude_longitude", new String[] {Long.class.getName()},
			new String[] {"indiaWinsTAndPNoticesId"}, false);

		IndiaWinsTAndPNoticeAddUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsTAndPNoticeAddUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsTAndPNoticeAddImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSTANDPNOTICEADD =
		"SELECT indiaWinsTAndPNoticeAdd FROM IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd";

	private static final String _SQL_SELECT_INDIAWINSTANDPNOTICEADD_WHERE =
		"SELECT indiaWinsTAndPNoticeAdd FROM IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd WHERE ";

	private static final String _SQL_COUNT_INDIAWINSTANDPNOTICEADD =
		"SELECT COUNT(indiaWinsTAndPNoticeAdd) FROM IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd";

	private static final String _SQL_COUNT_INDIAWINSTANDPNOTICEADD_WHERE =
		"SELECT COUNT(indiaWinsTAndPNoticeAdd) FROM IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"indiaWinsTAndPNoticeAdd.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsTAndPNoticeAdd exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiaWinsTAndPNoticeAdd exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsTAndPNoticeAddPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}