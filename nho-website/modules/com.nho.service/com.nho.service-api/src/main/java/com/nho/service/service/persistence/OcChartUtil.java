/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.OcChart;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the oc chart service. This utility wraps <code>com.nho.service.service.persistence.impl.OcChartPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcChartPersistence
 * @generated
 */
public class OcChartUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(OcChart ocChart) {
		getPersistence().clearCache(ocChart);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, OcChart> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<OcChart> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<OcChart> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<OcChart> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<OcChart> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static OcChart update(OcChart ocChart) {
		return getPersistence().update(ocChart);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static OcChart update(
		OcChart ocChart, ServiceContext serviceContext) {

		return getPersistence().update(ocChart, serviceContext);
	}

	/**
	 * Returns all the oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc charts
	 */
	public static List<OcChart> findBygetOcChartData_byStatus(String status) {
		return getPersistence().findBygetOcChartData_byStatus(status);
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
	public static List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetOcChartData_byStatus(
			status, start, end);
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
	public static List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcChart> orderByComparator) {

		return getPersistence().findBygetOcChartData_byStatus(
			status, start, end, orderByComparator);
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
	public static List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcChart> orderByComparator, boolean useFinderCache) {

		return getPersistence().findBygetOcChartData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	public static OcChart findBygetOcChartData_byStatus_First(
			String status, OrderByComparator<OcChart> orderByComparator)
		throws com.nho.service.exception.NoSuchOcChartException {

		return getPersistence().findBygetOcChartData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	public static OcChart fetchBygetOcChartData_byStatus_First(
		String status, OrderByComparator<OcChart> orderByComparator) {

		return getPersistence().fetchBygetOcChartData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	public static OcChart findBygetOcChartData_byStatus_Last(
			String status, OrderByComparator<OcChart> orderByComparator)
		throws com.nho.service.exception.NoSuchOcChartException {

		return getPersistence().findBygetOcChartData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	public static OcChart fetchBygetOcChartData_byStatus_Last(
		String status, OrderByComparator<OcChart> orderByComparator) {

		return getPersistence().fetchBygetOcChartData_byStatus_Last(
			status, orderByComparator);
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
	public static OcChart[] findBygetOcChartData_byStatus_PrevAndNext(
			long ocChartId, String status,
			OrderByComparator<OcChart> orderByComparator)
		throws com.nho.service.exception.NoSuchOcChartException {

		return getPersistence().findBygetOcChartData_byStatus_PrevAndNext(
			ocChartId, status, orderByComparator);
	}

	/**
	 * Removes all the oc charts where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetOcChartData_byStatus(String status) {
		getPersistence().removeBygetOcChartData_byStatus(status);
	}

	/**
	 * Returns the number of oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc charts
	 */
	public static int countBygetOcChartData_byStatus(String status) {
		return getPersistence().countBygetOcChartData_byStatus(status);
	}

	/**
	 * Caches the oc chart in the entity cache if it is enabled.
	 *
	 * @param ocChart the oc chart
	 */
	public static void cacheResult(OcChart ocChart) {
		getPersistence().cacheResult(ocChart);
	}

	/**
	 * Caches the oc charts in the entity cache if it is enabled.
	 *
	 * @param ocCharts the oc charts
	 */
	public static void cacheResult(List<OcChart> ocCharts) {
		getPersistence().cacheResult(ocCharts);
	}

	/**
	 * Creates a new oc chart with the primary key. Does not add the oc chart to the database.
	 *
	 * @param ocChartId the primary key for the new oc chart
	 * @return the new oc chart
	 */
	public static OcChart create(long ocChartId) {
		return getPersistence().create(ocChartId);
	}

	/**
	 * Removes the oc chart with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart that was removed
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	public static OcChart remove(long ocChartId)
		throws com.nho.service.exception.NoSuchOcChartException {

		return getPersistence().remove(ocChartId);
	}

	public static OcChart updateImpl(OcChart ocChart) {
		return getPersistence().updateImpl(ocChart);
	}

	/**
	 * Returns the oc chart with the primary key or throws a <code>NoSuchOcChartException</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	public static OcChart findByPrimaryKey(long ocChartId)
		throws com.nho.service.exception.NoSuchOcChartException {

		return getPersistence().findByPrimaryKey(ocChartId);
	}

	/**
	 * Returns the oc chart with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart, or <code>null</code> if a oc chart with the primary key could not be found
	 */
	public static OcChart fetchByPrimaryKey(long ocChartId) {
		return getPersistence().fetchByPrimaryKey(ocChartId);
	}

	/**
	 * Returns all the oc charts.
	 *
	 * @return the oc charts
	 */
	public static List<OcChart> findAll() {
		return getPersistence().findAll();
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
	public static List<OcChart> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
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
	public static List<OcChart> findAll(
		int start, int end, OrderByComparator<OcChart> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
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
	public static List<OcChart> findAll(
		int start, int end, OrderByComparator<OcChart> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the oc charts from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of oc charts.
	 *
	 * @return the number of oc charts
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static OcChartPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(OcChartPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile OcChartPersistence _persistence;

}