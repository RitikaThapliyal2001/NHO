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

import com.nho.service.exception.NoSuchOcChartException;
import com.nho.service.model.OcChart;
import com.nho.service.model.OcChartTable;
import com.nho.service.model.impl.OcChartImpl;
import com.nho.service.model.impl.OcChartModelImpl;
import com.nho.service.service.persistence.OcChartPersistence;
import com.nho.service.service.persistence.OcChartUtil;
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
 * The persistence implementation for the oc chart service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = OcChartPersistence.class)
public class OcChartPersistenceImpl
	extends BasePersistenceImpl<OcChart> implements OcChartPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>OcChartUtil</code> to access the oc chart persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		OcChartImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBygetOcChartData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetOcChartData_byStatus;
	private FinderPath _finderPathCountBygetOcChartData_byStatus;

	/**
	 * Returns all the oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc charts
	 */
	@Override
	public List<OcChart> findBygetOcChartData_byStatus(String status) {
		return findBygetOcChartData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @return the range of matching oc charts
	 */
	@Override
	public List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end) {

		return findBygetOcChartData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc charts
	 */
	@Override
	public List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcChart> orderByComparator) {

		return findBygetOcChartData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc charts
	 */
	@Override
	public List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcChart> orderByComparator, boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetOcChartData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetOcChartData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<OcChart> list = null;

		if (useFinderCache) {
			list = (List<OcChart>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OcChart ocChart : list) {
					if (!status.equals(ocChart.getStatus())) {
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

			sb.append(_SQL_SELECT_OCCHART_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OcChartModelImpl.ORDER_BY_JPQL);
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

				list = (List<OcChart>)QueryUtil.list(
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
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	@Override
	public OcChart findBygetOcChartData_byStatus_First(
			String status, OrderByComparator<OcChart> orderByComparator)
		throws NoSuchOcChartException {

		OcChart ocChart = fetchBygetOcChartData_byStatus_First(
			status, orderByComparator);

		if (ocChart != null) {
			return ocChart;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchOcChartException(sb.toString());
	}

	/**
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	@Override
	public OcChart fetchBygetOcChartData_byStatus_First(
		String status, OrderByComparator<OcChart> orderByComparator) {

		List<OcChart> list = findBygetOcChartData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	@Override
	public OcChart findBygetOcChartData_byStatus_Last(
			String status, OrderByComparator<OcChart> orderByComparator)
		throws NoSuchOcChartException {

		OcChart ocChart = fetchBygetOcChartData_byStatus_Last(
			status, orderByComparator);

		if (ocChart != null) {
			return ocChart;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchOcChartException(sb.toString());
	}

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	@Override
	public OcChart fetchBygetOcChartData_byStatus_Last(
		String status, OrderByComparator<OcChart> orderByComparator) {

		int count = countBygetOcChartData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<OcChart> list = findBygetOcChartData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the oc charts before and after the current oc chart in the ordered set where status = &#63;.
	 *
	 * @param ocChartId the primary key of the current oc chart
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart[] findBygetOcChartData_byStatus_PrevAndNext(
			long ocChartId, String status,
			OrderByComparator<OcChart> orderByComparator)
		throws NoSuchOcChartException {

		status = Objects.toString(status, "");

		OcChart ocChart = findByPrimaryKey(ocChartId);

		Session session = null;

		try {
			session = openSession();

			OcChart[] array = new OcChartImpl[3];

			array[0] = getBygetOcChartData_byStatus_PrevAndNext(
				session, ocChart, status, orderByComparator, true);

			array[1] = ocChart;

			array[2] = getBygetOcChartData_byStatus_PrevAndNext(
				session, ocChart, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected OcChart getBygetOcChartData_byStatus_PrevAndNext(
		Session session, OcChart ocChart, String status,
		OrderByComparator<OcChart> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_OCCHART_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_2);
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
			sb.append(OcChartModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(ocChart)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OcChart> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the oc charts where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetOcChartData_byStatus(String status) {
		for (OcChart ocChart :
				findBygetOcChartData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(ocChart);
		}
	}

	/**
	 * Returns the number of oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc charts
	 */
	@Override
	public int countBygetOcChartData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath = _finderPathCountBygetOcChartData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_OCCHART_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_2 = "ocChart.status = ?";

	private static final String
		_FINDER_COLUMN_GETOCCHARTDATA_BYSTATUS_STATUS_3 =
			"(ocChart.status IS NULL OR ocChart.status = '')";

	public OcChartPersistenceImpl() {
		setModelClass(OcChart.class);

		setModelImplClass(OcChartImpl.class);
		setModelPKClass(long.class);

		setTable(OcChartTable.INSTANCE);
	}

	/**
	 * Caches the oc chart in the entity cache if it is enabled.
	 *
	 * @param ocChart the oc chart
	 */
	@Override
	public void cacheResult(OcChart ocChart) {
		entityCache.putResult(
			OcChartImpl.class, ocChart.getPrimaryKey(), ocChart);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the oc charts in the entity cache if it is enabled.
	 *
	 * @param ocCharts the oc charts
	 */
	@Override
	public void cacheResult(List<OcChart> ocCharts) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (ocCharts.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (OcChart ocChart : ocCharts) {
			if (entityCache.getResult(
					OcChartImpl.class, ocChart.getPrimaryKey()) == null) {

				cacheResult(ocChart);
			}
		}
	}

	/**
	 * Clears the cache for all oc charts.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(OcChartImpl.class);

		finderCache.clearCache(OcChartImpl.class);
	}

	/**
	 * Clears the cache for the oc chart.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(OcChart ocChart) {
		entityCache.removeResult(OcChartImpl.class, ocChart);
	}

	@Override
	public void clearCache(List<OcChart> ocCharts) {
		for (OcChart ocChart : ocCharts) {
			entityCache.removeResult(OcChartImpl.class, ocChart);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(OcChartImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(OcChartImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new oc chart with the primary key. Does not add the oc chart to the database.
	 *
	 * @param ocChartId the primary key for the new oc chart
	 * @return the new oc chart
	 */
	@Override
	public OcChart create(long ocChartId) {
		OcChart ocChart = new OcChartImpl();

		ocChart.setNew(true);
		ocChart.setPrimaryKey(ocChartId);

		ocChart.setCompanyId(CompanyThreadLocal.getCompanyId());

		return ocChart;
	}

	/**
	 * Removes the oc chart with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart that was removed
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart remove(long ocChartId) throws NoSuchOcChartException {
		return remove((Serializable)ocChartId);
	}

	/**
	 * Removes the oc chart with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the oc chart
	 * @return the oc chart that was removed
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart remove(Serializable primaryKey)
		throws NoSuchOcChartException {

		Session session = null;

		try {
			session = openSession();

			OcChart ocChart = (OcChart)session.get(
				OcChartImpl.class, primaryKey);

			if (ocChart == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchOcChartException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(ocChart);
		}
		catch (NoSuchOcChartException noSuchEntityException) {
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
	protected OcChart removeImpl(OcChart ocChart) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(ocChart)) {
				ocChart = (OcChart)session.get(
					OcChartImpl.class, ocChart.getPrimaryKeyObj());
			}

			if (ocChart != null) {
				session.delete(ocChart);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (ocChart != null) {
			clearCache(ocChart);
		}

		return ocChart;
	}

	@Override
	public OcChart updateImpl(OcChart ocChart) {
		boolean isNew = ocChart.isNew();

		if (!(ocChart instanceof OcChartModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(ocChart.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(ocChart);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in ocChart proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom OcChart implementation " +
					ocChart.getClass());
		}

		OcChartModelImpl ocChartModelImpl = (OcChartModelImpl)ocChart;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (ocChart.getCreateDate() == null)) {
			if (serviceContext == null) {
				ocChart.setCreateDate(date);
			}
			else {
				ocChart.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!ocChartModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				ocChart.setModifiedDate(date);
			}
			else {
				ocChart.setModifiedDate(serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(ocChart);
			}
			else {
				ocChart = (OcChart)session.merge(ocChart);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(OcChartImpl.class, ocChartModelImpl, false, true);

		if (isNew) {
			ocChart.setNew(false);
		}

		ocChart.resetOriginalValues();

		return ocChart;
	}

	/**
	 * Returns the oc chart with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the oc chart
	 * @return the oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart findByPrimaryKey(Serializable primaryKey)
		throws NoSuchOcChartException {

		OcChart ocChart = fetchByPrimaryKey(primaryKey);

		if (ocChart == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchOcChartException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return ocChart;
	}

	/**
	 * Returns the oc chart with the primary key or throws a <code>NoSuchOcChartException</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart findByPrimaryKey(long ocChartId)
		throws NoSuchOcChartException {

		return findByPrimaryKey((Serializable)ocChartId);
	}

	/**
	 * Returns the oc chart with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart, or <code>null</code> if a oc chart with the primary key could not be found
	 */
	@Override
	public OcChart fetchByPrimaryKey(long ocChartId) {
		return fetchByPrimaryKey((Serializable)ocChartId);
	}

	/**
	 * Returns all the oc charts.
	 *
	 * @return the oc charts
	 */
	@Override
	public List<OcChart> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @return the range of oc charts
	 */
	@Override
	public List<OcChart> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc charts
	 */
	@Override
	public List<OcChart> findAll(
		int start, int end, OrderByComparator<OcChart> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc charts
	 */
	@Override
	public List<OcChart> findAll(
		int start, int end, OrderByComparator<OcChart> orderByComparator,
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

		List<OcChart> list = null;

		if (useFinderCache) {
			list = (List<OcChart>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_OCCHART);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_OCCHART;

				sql = sql.concat(OcChartModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<OcChart>)QueryUtil.list(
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
	 * Removes all the oc charts from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (OcChart ocChart : findAll()) {
			remove(ocChart);
		}
	}

	/**
	 * Returns the number of oc charts.
	 *
	 * @return the number of oc charts
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_OCCHART);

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
		return "ocChartId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_OCCHART;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return OcChartModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the oc chart persistence.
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

		_finderPathWithPaginationFindBygetOcChartData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBygetOcChartData_byStatus",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetOcChartData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetOcChartData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetOcChartData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetOcChartData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		OcChartUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		OcChartUtil.setPersistence(null);

		entityCache.removeCache(OcChartImpl.class.getName());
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

	private static final String _SQL_SELECT_OCCHART =
		"SELECT ocChart FROM OcChart ocChart";

	private static final String _SQL_SELECT_OCCHART_WHERE =
		"SELECT ocChart FROM OcChart ocChart WHERE ";

	private static final String _SQL_COUNT_OCCHART =
		"SELECT COUNT(ocChart) FROM OcChart ocChart";

	private static final String _SQL_COUNT_OCCHART_WHERE =
		"SELECT COUNT(ocChart) FROM OcChart ocChart WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "ocChart.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No OcChart exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No OcChart exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		OcChartPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}