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

import com.nho.service.exception.NoSuchNauticalPublicationException;
import com.nho.service.model.NauticalPublication;
import com.nho.service.model.NauticalPublicationTable;
import com.nho.service.model.impl.NauticalPublicationImpl;
import com.nho.service.model.impl.NauticalPublicationModelImpl;
import com.nho.service.service.persistence.NauticalPublicationPersistence;
import com.nho.service.service.persistence.NauticalPublicationUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the nautical publication service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = NauticalPublicationPersistence.class)
public class NauticalPublicationPersistenceImpl
	extends BasePersistenceImpl<NauticalPublication>
	implements NauticalPublicationPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>NauticalPublicationUtil</code> to access the nautical publication persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		NauticalPublicationImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetNaticalPublicationData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetNaticalPublicationData_byStatus;
	private FinderPath _finderPathCountBygetNaticalPublicationData_byStatus;

	/**
	 * Returns all the nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching nautical publications
	 */
	@Override
	public List<NauticalPublication> findBygetNaticalPublicationData_byStatus(
		String status) {

		return findBygetNaticalPublicationData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of matching nautical publications
	 */
	@Override
	public List<NauticalPublication> findBygetNaticalPublicationData_byStatus(
		String status, int start, int end) {

		return findBygetNaticalPublicationData_byStatus(
			status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching nautical publications
	 */
	@Override
	public List<NauticalPublication> findBygetNaticalPublicationData_byStatus(
		String status, int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator) {

		return findBygetNaticalPublicationData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching nautical publications
	 */
	@Override
	public List<NauticalPublication> findBygetNaticalPublicationData_byStatus(
		String status, int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetNaticalPublicationData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetNaticalPublicationData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<NauticalPublication> list = null;

		if (useFinderCache) {
			list = (List<NauticalPublication>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (NauticalPublication nauticalPublication : list) {
					if (!status.equals(nauticalPublication.getStatus())) {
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

			sb.append(_SQL_SELECT_NAUTICALPUBLICATION_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(NauticalPublicationModelImpl.ORDER_BY_JPQL);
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

				list = (List<NauticalPublication>)QueryUtil.list(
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
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	@Override
	public NauticalPublication findBygetNaticalPublicationData_byStatus_First(
			String status,
			OrderByComparator<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException {

		NauticalPublication nauticalPublication =
			fetchBygetNaticalPublicationData_byStatus_First(
				status, orderByComparator);

		if (nauticalPublication != null) {
			return nauticalPublication;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchNauticalPublicationException(sb.toString());
	}

	/**
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	@Override
	public NauticalPublication fetchBygetNaticalPublicationData_byStatus_First(
		String status,
		OrderByComparator<NauticalPublication> orderByComparator) {

		List<NauticalPublication> list =
			findBygetNaticalPublicationData_byStatus(
				status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	@Override
	public NauticalPublication findBygetNaticalPublicationData_byStatus_Last(
			String status,
			OrderByComparator<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException {

		NauticalPublication nauticalPublication =
			fetchBygetNaticalPublicationData_byStatus_Last(
				status, orderByComparator);

		if (nauticalPublication != null) {
			return nauticalPublication;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchNauticalPublicationException(sb.toString());
	}

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	@Override
	public NauticalPublication fetchBygetNaticalPublicationData_byStatus_Last(
		String status,
		OrderByComparator<NauticalPublication> orderByComparator) {

		int count = countBygetNaticalPublicationData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<NauticalPublication> list =
			findBygetNaticalPublicationData_byStatus(
				status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the nautical publications before and after the current nautical publication in the ordered set where status = &#63;.
	 *
	 * @param nauticalPublicationId the primary key of the current nautical publication
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication[]
			findBygetNaticalPublicationData_byStatus_PrevAndNext(
				long nauticalPublicationId, String status,
				OrderByComparator<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException {

		status = Objects.toString(status, "");

		NauticalPublication nauticalPublication = findByPrimaryKey(
			nauticalPublicationId);

		Session session = null;

		try {
			session = openSession();

			NauticalPublication[] array = new NauticalPublicationImpl[3];

			array[0] = getBygetNaticalPublicationData_byStatus_PrevAndNext(
				session, nauticalPublication, status, orderByComparator, true);

			array[1] = nauticalPublication;

			array[2] = getBygetNaticalPublicationData_byStatus_PrevAndNext(
				session, nauticalPublication, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected NauticalPublication
		getBygetNaticalPublicationData_byStatus_PrevAndNext(
			Session session, NauticalPublication nauticalPublication,
			String status,
			OrderByComparator<NauticalPublication> orderByComparator,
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

		sb.append(_SQL_SELECT_NAUTICALPUBLICATION_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(
				_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(
				_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_2);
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
			sb.append(NauticalPublicationModelImpl.ORDER_BY_JPQL);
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
						nauticalPublication)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<NauticalPublication> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the nautical publications where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetNaticalPublicationData_byStatus(String status) {
		for (NauticalPublication nauticalPublication :
				findBygetNaticalPublicationData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(nauticalPublication);
		}
	}

	/**
	 * Returns the number of nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching nautical publications
	 */
	@Override
	public int countBygetNaticalPublicationData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath =
			_finderPathCountBygetNaticalPublicationData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_NAUTICALPUBLICATION_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_2 =
			"nauticalPublication.status = ?";

	private static final String
		_FINDER_COLUMN_GETNATICALPUBLICATIONDATA_BYSTATUS_STATUS_3 =
			"(nauticalPublication.status IS NULL OR nauticalPublication.status = '')";

	public NauticalPublicationPersistenceImpl() {
		setModelClass(NauticalPublication.class);

		setModelImplClass(NauticalPublicationImpl.class);
		setModelPKClass(long.class);

		setTable(NauticalPublicationTable.INSTANCE);
	}

	/**
	 * Caches the nautical publication in the entity cache if it is enabled.
	 *
	 * @param nauticalPublication the nautical publication
	 */
	@Override
	public void cacheResult(NauticalPublication nauticalPublication) {
		entityCache.putResult(
			NauticalPublicationImpl.class, nauticalPublication.getPrimaryKey(),
			nauticalPublication);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the nautical publications in the entity cache if it is enabled.
	 *
	 * @param nauticalPublications the nautical publications
	 */
	@Override
	public void cacheResult(List<NauticalPublication> nauticalPublications) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (nauticalPublications.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (NauticalPublication nauticalPublication : nauticalPublications) {
			if (entityCache.getResult(
					NauticalPublicationImpl.class,
					nauticalPublication.getPrimaryKey()) == null) {

				cacheResult(nauticalPublication);
			}
		}
	}

	/**
	 * Clears the cache for all nautical publications.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(NauticalPublicationImpl.class);

		finderCache.clearCache(NauticalPublicationImpl.class);
	}

	/**
	 * Clears the cache for the nautical publication.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(NauticalPublication nauticalPublication) {
		entityCache.removeResult(
			NauticalPublicationImpl.class, nauticalPublication);
	}

	@Override
	public void clearCache(List<NauticalPublication> nauticalPublications) {
		for (NauticalPublication nauticalPublication : nauticalPublications) {
			entityCache.removeResult(
				NauticalPublicationImpl.class, nauticalPublication);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(NauticalPublicationImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(NauticalPublicationImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new nautical publication with the primary key. Does not add the nautical publication to the database.
	 *
	 * @param nauticalPublicationId the primary key for the new nautical publication
	 * @return the new nautical publication
	 */
	@Override
	public NauticalPublication create(long nauticalPublicationId) {
		NauticalPublication nauticalPublication = new NauticalPublicationImpl();

		nauticalPublication.setNew(true);
		nauticalPublication.setPrimaryKey(nauticalPublicationId);

		nauticalPublication.setCompanyId(CompanyThreadLocal.getCompanyId());

		return nauticalPublication;
	}

	/**
	 * Removes the nautical publication with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication that was removed
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication remove(long nauticalPublicationId)
		throws NoSuchNauticalPublicationException {

		return remove((Serializable)nauticalPublicationId);
	}

	/**
	 * Removes the nautical publication with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the nautical publication
	 * @return the nautical publication that was removed
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication remove(Serializable primaryKey)
		throws NoSuchNauticalPublicationException {

		Session session = null;

		try {
			session = openSession();

			NauticalPublication nauticalPublication =
				(NauticalPublication)session.get(
					NauticalPublicationImpl.class, primaryKey);

			if (nauticalPublication == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchNauticalPublicationException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(nauticalPublication);
		}
		catch (NoSuchNauticalPublicationException noSuchEntityException) {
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
	protected NauticalPublication removeImpl(
		NauticalPublication nauticalPublication) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(nauticalPublication)) {
				nauticalPublication = (NauticalPublication)session.get(
					NauticalPublicationImpl.class,
					nauticalPublication.getPrimaryKeyObj());
			}

			if (nauticalPublication != null) {
				session.delete(nauticalPublication);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (nauticalPublication != null) {
			clearCache(nauticalPublication);
		}

		return nauticalPublication;
	}

	@Override
	public NauticalPublication updateImpl(
		NauticalPublication nauticalPublication) {

		boolean isNew = nauticalPublication.isNew();

		if (!(nauticalPublication instanceof NauticalPublicationModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(nauticalPublication.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					nauticalPublication);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in nauticalPublication proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom NauticalPublication implementation " +
					nauticalPublication.getClass());
		}

		NauticalPublicationModelImpl nauticalPublicationModelImpl =
			(NauticalPublicationModelImpl)nauticalPublication;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (nauticalPublication.getCreateDate() == null)) {
			if (serviceContext == null) {
				nauticalPublication.setCreateDate(date);
			}
			else {
				nauticalPublication.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!nauticalPublicationModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				nauticalPublication.setModifiedDate(date);
			}
			else {
				nauticalPublication.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(nauticalPublication);
			}
			else {
				nauticalPublication = (NauticalPublication)session.merge(
					nauticalPublication);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			NauticalPublicationImpl.class, nauticalPublicationModelImpl, false,
			true);

		if (isNew) {
			nauticalPublication.setNew(false);
		}

		nauticalPublication.resetOriginalValues();

		return nauticalPublication;
	}

	/**
	 * Returns the nautical publication with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the nautical publication
	 * @return the nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication findByPrimaryKey(Serializable primaryKey)
		throws NoSuchNauticalPublicationException {

		NauticalPublication nauticalPublication = fetchByPrimaryKey(primaryKey);

		if (nauticalPublication == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchNauticalPublicationException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return nauticalPublication;
	}

	/**
	 * Returns the nautical publication with the primary key or throws a <code>NoSuchNauticalPublicationException</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication findByPrimaryKey(long nauticalPublicationId)
		throws NoSuchNauticalPublicationException {

		return findByPrimaryKey((Serializable)nauticalPublicationId);
	}

	/**
	 * Returns the nautical publication with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication, or <code>null</code> if a nautical publication with the primary key could not be found
	 */
	@Override
	public NauticalPublication fetchByPrimaryKey(long nauticalPublicationId) {
		return fetchByPrimaryKey((Serializable)nauticalPublicationId);
	}

	/**
	 * Returns all the nautical publications.
	 *
	 * @return the nautical publications
	 */
	@Override
	public List<NauticalPublication> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of nautical publications
	 */
	@Override
	public List<NauticalPublication> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of nautical publications
	 */
	@Override
	public List<NauticalPublication> findAll(
		int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of nautical publications
	 */
	@Override
	public List<NauticalPublication> findAll(
		int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator,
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

		List<NauticalPublication> list = null;

		if (useFinderCache) {
			list = (List<NauticalPublication>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_NAUTICALPUBLICATION);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_NAUTICALPUBLICATION;

				sql = sql.concat(NauticalPublicationModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<NauticalPublication>)QueryUtil.list(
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
	 * Removes all the nautical publications from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (NauticalPublication nauticalPublication : findAll()) {
			remove(nauticalPublication);
		}
	}

	/**
	 * Returns the number of nautical publications.
	 *
	 * @return the number of nautical publications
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
					_SQL_COUNT_NAUTICALPUBLICATION);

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
		return "nauticalPublicationId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_NAUTICALPUBLICATION;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return NauticalPublicationModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the nautical publication persistence.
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

		_finderPathWithPaginationFindBygetNaticalPublicationData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetNaticalPublicationData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetNaticalPublicationData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetNaticalPublicationData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetNaticalPublicationData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetNaticalPublicationData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		NauticalPublicationUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		NauticalPublicationUtil.setPersistence(null);

		entityCache.removeCache(NauticalPublicationImpl.class.getName());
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

	private static final String _SQL_SELECT_NAUTICALPUBLICATION =
		"SELECT nauticalPublication FROM NauticalPublication nauticalPublication";

	private static final String _SQL_SELECT_NAUTICALPUBLICATION_WHERE =
		"SELECT nauticalPublication FROM NauticalPublication nauticalPublication WHERE ";

	private static final String _SQL_COUNT_NAUTICALPUBLICATION =
		"SELECT COUNT(nauticalPublication) FROM NauticalPublication nauticalPublication";

	private static final String _SQL_COUNT_NAUTICALPUBLICATION_WHERE =
		"SELECT COUNT(nauticalPublication) FROM NauticalPublication nauticalPublication WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "nauticalPublication.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No NauticalPublication exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No NauticalPublication exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		NauticalPublicationPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}