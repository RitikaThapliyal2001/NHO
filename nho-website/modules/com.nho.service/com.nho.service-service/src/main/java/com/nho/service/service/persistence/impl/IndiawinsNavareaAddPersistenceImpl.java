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

import com.nho.service.exception.NoSuchIndiawinsNavareaAddException;
import com.nho.service.model.IndiawinsNavareaAdd;
import com.nho.service.model.IndiawinsNavareaAddTable;
import com.nho.service.model.impl.IndiawinsNavareaAddImpl;
import com.nho.service.model.impl.IndiawinsNavareaAddModelImpl;
import com.nho.service.service.persistence.IndiawinsNavareaAddPersistence;
import com.nho.service.service.persistence.IndiawinsNavareaAddUtil;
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
 * The persistence implementation for the indiawins navarea add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiawinsNavareaAddPersistence.class)
public class IndiawinsNavareaAddPersistenceImpl
	extends BasePersistenceImpl<IndiawinsNavareaAdd>
	implements IndiawinsNavareaAddPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiawinsNavareaAddUtil</code> to access the indiawins navarea add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiawinsNavareaAddImpl.class.getName();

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
	 * Returns all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId) {

		return findBygetlatitude_longitude(
			indiaWinsNavareaId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of matching indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end) {

		return findBygetlatitude_longitude(
			indiaWinsNavareaId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return findBygetlatitude_longitude(
			indiaWinsNavareaId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetlatitude_longitude;
				finderArgs = new Object[] {indiaWinsNavareaId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetlatitude_longitude;
			finderArgs = new Object[] {
				indiaWinsNavareaId, start, end, orderByComparator
			};
		}

		List<IndiawinsNavareaAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiawinsNavareaAdd>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiawinsNavareaAdd indiawinsNavareaAdd : list) {
					if (indiaWinsNavareaId !=
							indiawinsNavareaAdd.getIndiaWinsNavareaId()) {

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

			sb.append(_SQL_SELECT_INDIAWINSNAVAREAADD_WHERE);

			sb.append(
				_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVAREAID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiawinsNavareaAddModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(indiaWinsNavareaId);

				list = (List<IndiawinsNavareaAdd>)QueryUtil.list(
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
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	@Override
	public IndiawinsNavareaAdd findBygetlatitude_longitude_First(
			long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException {

		IndiawinsNavareaAdd indiawinsNavareaAdd =
			fetchBygetlatitude_longitude_First(
				indiaWinsNavareaId, orderByComparator);

		if (indiawinsNavareaAdd != null) {
			return indiawinsNavareaAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsNavareaId=");
		sb.append(indiaWinsNavareaId);

		sb.append("}");

		throw new NoSuchIndiawinsNavareaAddException(sb.toString());
	}

	/**
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	@Override
	public IndiawinsNavareaAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavareaId,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		List<IndiawinsNavareaAdd> list = findBygetlatitude_longitude(
			indiaWinsNavareaId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	@Override
	public IndiawinsNavareaAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException {

		IndiawinsNavareaAdd indiawinsNavareaAdd =
			fetchBygetlatitude_longitude_Last(
				indiaWinsNavareaId, orderByComparator);

		if (indiawinsNavareaAdd != null) {
			return indiawinsNavareaAdd;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("indiaWinsNavareaId=");
		sb.append(indiaWinsNavareaId);

		sb.append("}");

		throw new NoSuchIndiawinsNavareaAddException(sb.toString());
	}

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	@Override
	public IndiawinsNavareaAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavareaId,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		int count = countBygetlatitude_longitude(indiaWinsNavareaId);

		if (count == 0) {
			return null;
		}

		List<IndiawinsNavareaAdd> list = findBygetlatitude_longitude(
			indiaWinsNavareaId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the indiawins navarea adds before and after the current indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiawinsNavareaAddId the primary key of the current indiawins navarea add
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiawinsNavareaAddId, long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException {

		IndiawinsNavareaAdd indiawinsNavareaAdd = findByPrimaryKey(
			indiawinsNavareaAddId);

		Session session = null;

		try {
			session = openSession();

			IndiawinsNavareaAdd[] array = new IndiawinsNavareaAddImpl[3];

			array[0] = getBygetlatitude_longitude_PrevAndNext(
				session, indiawinsNavareaAdd, indiaWinsNavareaId,
				orderByComparator, true);

			array[1] = indiawinsNavareaAdd;

			array[2] = getBygetlatitude_longitude_PrevAndNext(
				session, indiawinsNavareaAdd, indiaWinsNavareaId,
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

	protected IndiawinsNavareaAdd getBygetlatitude_longitude_PrevAndNext(
		Session session, IndiawinsNavareaAdd indiawinsNavareaAdd,
		long indiaWinsNavareaId,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator,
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

		sb.append(_SQL_SELECT_INDIAWINSNAVAREAADD_WHERE);

		sb.append(_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVAREAID_2);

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
			sb.append(IndiawinsNavareaAddModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(indiaWinsNavareaId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiawinsNavareaAdd)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiawinsNavareaAdd> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the indiawins navarea adds where indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 */
	@Override
	public void removeBygetlatitude_longitude(long indiaWinsNavareaId) {
		for (IndiawinsNavareaAdd indiawinsNavareaAdd :
				findBygetlatitude_longitude(
					indiaWinsNavareaId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(indiawinsNavareaAdd);
		}
	}

	/**
	 * Returns the number of indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching indiawins navarea adds
	 */
	@Override
	public int countBygetlatitude_longitude(long indiaWinsNavareaId) {
		FinderPath finderPath = _finderPathCountBygetlatitude_longitude;

		Object[] finderArgs = new Object[] {indiaWinsNavareaId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREAADD_WHERE);

			sb.append(
				_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVAREAID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(indiaWinsNavareaId);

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
		_FINDER_COLUMN_GETLATITUDE_LONGITUDE_INDIAWINSNAVAREAID_2 =
			"indiawinsNavareaAdd.indiaWinsNavareaId = ?";

	public IndiawinsNavareaAddPersistenceImpl() {
		setModelClass(IndiawinsNavareaAdd.class);

		setModelImplClass(IndiawinsNavareaAddImpl.class);
		setModelPKClass(long.class);

		setTable(IndiawinsNavareaAddTable.INSTANCE);
	}

	/**
	 * Caches the indiawins navarea add in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 */
	@Override
	public void cacheResult(IndiawinsNavareaAdd indiawinsNavareaAdd) {
		entityCache.putResult(
			IndiawinsNavareaAddImpl.class, indiawinsNavareaAdd.getPrimaryKey(),
			indiawinsNavareaAdd);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the indiawins navarea adds in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdds the indiawins navarea adds
	 */
	@Override
	public void cacheResult(List<IndiawinsNavareaAdd> indiawinsNavareaAdds) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiawinsNavareaAdds.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiawinsNavareaAdd indiawinsNavareaAdd : indiawinsNavareaAdds) {
			if (entityCache.getResult(
					IndiawinsNavareaAddImpl.class,
					indiawinsNavareaAdd.getPrimaryKey()) == null) {

				cacheResult(indiawinsNavareaAdd);
			}
		}
	}

	/**
	 * Clears the cache for all indiawins navarea adds.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiawinsNavareaAddImpl.class);

		finderCache.clearCache(IndiawinsNavareaAddImpl.class);
	}

	/**
	 * Clears the cache for the indiawins navarea add.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiawinsNavareaAdd indiawinsNavareaAdd) {
		entityCache.removeResult(
			IndiawinsNavareaAddImpl.class, indiawinsNavareaAdd);
	}

	@Override
	public void clearCache(List<IndiawinsNavareaAdd> indiawinsNavareaAdds) {
		for (IndiawinsNavareaAdd indiawinsNavareaAdd : indiawinsNavareaAdds) {
			entityCache.removeResult(
				IndiawinsNavareaAddImpl.class, indiawinsNavareaAdd);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiawinsNavareaAddImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IndiawinsNavareaAddImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new indiawins navarea add with the primary key. Does not add the indiawins navarea add to the database.
	 *
	 * @param indiawinsNavareaAddId the primary key for the new indiawins navarea add
	 * @return the new indiawins navarea add
	 */
	@Override
	public IndiawinsNavareaAdd create(long indiawinsNavareaAddId) {
		IndiawinsNavareaAdd indiawinsNavareaAdd = new IndiawinsNavareaAddImpl();

		indiawinsNavareaAdd.setNew(true);
		indiawinsNavareaAdd.setPrimaryKey(indiawinsNavareaAddId);

		indiawinsNavareaAdd.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiawinsNavareaAdd;
	}

	/**
	 * Removes the indiawins navarea add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd remove(long indiawinsNavareaAddId)
		throws NoSuchIndiawinsNavareaAddException {

		return remove((Serializable)indiawinsNavareaAddId);
	}

	/**
	 * Removes the indiawins navarea add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd remove(Serializable primaryKey)
		throws NoSuchIndiawinsNavareaAddException {

		Session session = null;

		try {
			session = openSession();

			IndiawinsNavareaAdd indiawinsNavareaAdd =
				(IndiawinsNavareaAdd)session.get(
					IndiawinsNavareaAddImpl.class, primaryKey);

			if (indiawinsNavareaAdd == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiawinsNavareaAddException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiawinsNavareaAdd);
		}
		catch (NoSuchIndiawinsNavareaAddException noSuchEntityException) {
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
	protected IndiawinsNavareaAdd removeImpl(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiawinsNavareaAdd)) {
				indiawinsNavareaAdd = (IndiawinsNavareaAdd)session.get(
					IndiawinsNavareaAddImpl.class,
					indiawinsNavareaAdd.getPrimaryKeyObj());
			}

			if (indiawinsNavareaAdd != null) {
				session.delete(indiawinsNavareaAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiawinsNavareaAdd != null) {
			clearCache(indiawinsNavareaAdd);
		}

		return indiawinsNavareaAdd;
	}

	@Override
	public IndiawinsNavareaAdd updateImpl(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		boolean isNew = indiawinsNavareaAdd.isNew();

		if (!(indiawinsNavareaAdd instanceof IndiawinsNavareaAddModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiawinsNavareaAdd.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiawinsNavareaAdd);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiawinsNavareaAdd proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiawinsNavareaAdd implementation " +
					indiawinsNavareaAdd.getClass());
		}

		IndiawinsNavareaAddModelImpl indiawinsNavareaAddModelImpl =
			(IndiawinsNavareaAddModelImpl)indiawinsNavareaAdd;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiawinsNavareaAdd.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiawinsNavareaAdd.setCreateDate(date);
			}
			else {
				indiawinsNavareaAdd.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiawinsNavareaAddModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiawinsNavareaAdd.setModifiedDate(date);
			}
			else {
				indiawinsNavareaAdd.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiawinsNavareaAdd);
			}
			else {
				indiawinsNavareaAdd = (IndiawinsNavareaAdd)session.merge(
					indiawinsNavareaAdd);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiawinsNavareaAddImpl.class, indiawinsNavareaAddModelImpl, false,
			true);

		if (isNew) {
			indiawinsNavareaAdd.setNew(false);
		}

		indiawinsNavareaAdd.resetOriginalValues();

		return indiawinsNavareaAdd;
	}

	/**
	 * Returns the indiawins navarea add with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiawinsNavareaAddException {

		IndiawinsNavareaAdd indiawinsNavareaAdd = fetchByPrimaryKey(primaryKey);

		if (indiawinsNavareaAdd == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiawinsNavareaAddException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiawinsNavareaAdd;
	}

	/**
	 * Returns the indiawins navarea add with the primary key or throws a <code>NoSuchIndiawinsNavareaAddException</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd findByPrimaryKey(long indiawinsNavareaAddId)
		throws NoSuchIndiawinsNavareaAddException {

		return findByPrimaryKey((Serializable)indiawinsNavareaAddId);
	}

	/**
	 * Returns the indiawins navarea add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add, or <code>null</code> if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public IndiawinsNavareaAdd fetchByPrimaryKey(long indiawinsNavareaAddId) {
		return fetchByPrimaryKey((Serializable)indiawinsNavareaAddId);
	}

	/**
	 * Returns all the indiawins navarea adds.
	 *
	 * @return the indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of indiawins navarea adds
	 */
	@Override
	public List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator,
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

		List<IndiawinsNavareaAdd> list = null;

		if (useFinderCache) {
			list = (List<IndiawinsNavareaAdd>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSNAVAREAADD);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSNAVAREAADD;

				sql = sql.concat(IndiawinsNavareaAddModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiawinsNavareaAdd>)QueryUtil.list(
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
	 * Removes all the indiawins navarea adds from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiawinsNavareaAdd indiawinsNavareaAdd : findAll()) {
			remove(indiawinsNavareaAdd);
		}
	}

	/**
	 * Returns the number of indiawins navarea adds.
	 *
	 * @return the number of indiawins navarea adds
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
					_SQL_COUNT_INDIAWINSNAVAREAADD);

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
		return "indiawinsNavareaAddId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSNAVAREAADD;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiawinsNavareaAddModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the indiawins navarea add persistence.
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
			new String[] {"indiaWinsNavareaId"}, true);

		_finderPathWithoutPaginationFindBygetlatitude_longitude =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetlatitude_longitude",
				new String[] {Long.class.getName()},
				new String[] {"indiaWinsNavareaId"}, true);

		_finderPathCountBygetlatitude_longitude = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetlatitude_longitude", new String[] {Long.class.getName()},
			new String[] {"indiaWinsNavareaId"}, false);

		IndiawinsNavareaAddUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiawinsNavareaAddUtil.setPersistence(null);

		entityCache.removeCache(IndiawinsNavareaAddImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSNAVAREAADD =
		"SELECT indiawinsNavareaAdd FROM IndiawinsNavareaAdd indiawinsNavareaAdd";

	private static final String _SQL_SELECT_INDIAWINSNAVAREAADD_WHERE =
		"SELECT indiawinsNavareaAdd FROM IndiawinsNavareaAdd indiawinsNavareaAdd WHERE ";

	private static final String _SQL_COUNT_INDIAWINSNAVAREAADD =
		"SELECT COUNT(indiawinsNavareaAdd) FROM IndiawinsNavareaAdd indiawinsNavareaAdd";

	private static final String _SQL_COUNT_INDIAWINSNAVAREAADD_WHERE =
		"SELECT COUNT(indiawinsNavareaAdd) FROM IndiawinsNavareaAdd indiawinsNavareaAdd WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "indiawinsNavareaAdd.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiawinsNavareaAdd exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiawinsNavareaAdd exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiawinsNavareaAddPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}