/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.INTMCharts;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the intm charts service. This utility wraps <code>com.nho.service.service.persistence.impl.INTMChartsPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see INTMChartsPersistence
 * @generated
 */
public class INTMChartsUtil {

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
	public static void clearCache(INTMCharts intmCharts) {
		getPersistence().clearCache(intmCharts);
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
	public static Map<Serializable, INTMCharts> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<INTMCharts> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<INTMCharts> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<INTMCharts> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static INTMCharts update(INTMCharts intmCharts) {
		return getPersistence().update(intmCharts);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static INTMCharts update(
		INTMCharts intmCharts, ServiceContext serviceContext) {

		return getPersistence().update(intmCharts, serviceContext);
	}

	/**
	 * Returns all the intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the matching intm chartses
	 */
	public static List<INTMCharts> findBynoticeId(long noticeId) {
		return getPersistence().findBynoticeId(noticeId);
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
	public static List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end) {

		return getPersistence().findBynoticeId(noticeId, start, end);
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
	public static List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().findBynoticeId(
			noticeId, start, end, orderByComparator);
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
	public static List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBynoticeId(
			noticeId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public static INTMCharts findBynoticeId_First(
			long noticeId, OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findBynoticeId_First(
			noticeId, orderByComparator);
	}

	/**
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public static INTMCharts fetchBynoticeId_First(
		long noticeId, OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().fetchBynoticeId_First(
			noticeId, orderByComparator);
	}

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public static INTMCharts findBynoticeId_Last(
			long noticeId, OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findBynoticeId_Last(
			noticeId, orderByComparator);
	}

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public static INTMCharts fetchBynoticeId_Last(
		long noticeId, OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().fetchBynoticeId_Last(
			noticeId, orderByComparator);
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
	public static INTMCharts[] findBynoticeId_PrevAndNext(
			long intmChartsId, long noticeId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findBynoticeId_PrevAndNext(
			intmChartsId, noticeId, orderByComparator);
	}

	/**
	 * Removes all the intm chartses where noticeId = &#63; from the database.
	 *
	 * @param noticeId the notice ID
	 */
	public static void removeBynoticeId(long noticeId) {
		getPersistence().removeBynoticeId(noticeId);
	}

	/**
	 * Returns the number of intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the number of matching intm chartses
	 */
	public static int countBynoticeId(long noticeId) {
		return getPersistence().countBynoticeId(noticeId);
	}

	/**
	 * Returns all the intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the matching intm chartses
	 */
	public static List<INTMCharts> findByintmChartIntId(long intmChartIntId) {
		return getPersistence().findByintmChartIntId(intmChartIntId);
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
	public static List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end) {

		return getPersistence().findByintmChartIntId(
			intmChartIntId, start, end);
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
	public static List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().findByintmChartIntId(
			intmChartIntId, start, end, orderByComparator);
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
	public static List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		OrderByComparator<INTMCharts> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByintmChartIntId(
			intmChartIntId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public static INTMCharts findByintmChartIntId_First(
			long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findByintmChartIntId_First(
			intmChartIntId, orderByComparator);
	}

	/**
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public static INTMCharts fetchByintmChartIntId_First(
		long intmChartIntId, OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().fetchByintmChartIntId_First(
			intmChartIntId, orderByComparator);
	}

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public static INTMCharts findByintmChartIntId_Last(
			long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findByintmChartIntId_Last(
			intmChartIntId, orderByComparator);
	}

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public static INTMCharts fetchByintmChartIntId_Last(
		long intmChartIntId, OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().fetchByintmChartIntId_Last(
			intmChartIntId, orderByComparator);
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
	public static INTMCharts[] findByintmChartIntId_PrevAndNext(
			long intmChartsId, long intmChartIntId,
			OrderByComparator<INTMCharts> orderByComparator)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findByintmChartIntId_PrevAndNext(
			intmChartsId, intmChartIntId, orderByComparator);
	}

	/**
	 * Removes all the intm chartses where intmChartIntId = &#63; from the database.
	 *
	 * @param intmChartIntId the intm chart int ID
	 */
	public static void removeByintmChartIntId(long intmChartIntId) {
		getPersistence().removeByintmChartIntId(intmChartIntId);
	}

	/**
	 * Returns the number of intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the number of matching intm chartses
	 */
	public static int countByintmChartIntId(long intmChartIntId) {
		return getPersistence().countByintmChartIntId(intmChartIntId);
	}

	/**
	 * Caches the intm charts in the entity cache if it is enabled.
	 *
	 * @param intmCharts the intm charts
	 */
	public static void cacheResult(INTMCharts intmCharts) {
		getPersistence().cacheResult(intmCharts);
	}

	/**
	 * Caches the intm chartses in the entity cache if it is enabled.
	 *
	 * @param intmChartses the intm chartses
	 */
	public static void cacheResult(List<INTMCharts> intmChartses) {
		getPersistence().cacheResult(intmChartses);
	}

	/**
	 * Creates a new intm charts with the primary key. Does not add the intm charts to the database.
	 *
	 * @param intmChartsId the primary key for the new intm charts
	 * @return the new intm charts
	 */
	public static INTMCharts create(long intmChartsId) {
		return getPersistence().create(intmChartsId);
	}

	/**
	 * Removes the intm charts with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts that was removed
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public static INTMCharts remove(long intmChartsId)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().remove(intmChartsId);
	}

	public static INTMCharts updateImpl(INTMCharts intmCharts) {
		return getPersistence().updateImpl(intmCharts);
	}

	/**
	 * Returns the intm charts with the primary key or throws a <code>NoSuchINTMChartsException</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public static INTMCharts findByPrimaryKey(long intmChartsId)
		throws com.nho.service.exception.NoSuchINTMChartsException {

		return getPersistence().findByPrimaryKey(intmChartsId);
	}

	/**
	 * Returns the intm charts with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts, or <code>null</code> if a intm charts with the primary key could not be found
	 */
	public static INTMCharts fetchByPrimaryKey(long intmChartsId) {
		return getPersistence().fetchByPrimaryKey(intmChartsId);
	}

	/**
	 * Returns all the intm chartses.
	 *
	 * @return the intm chartses
	 */
	public static List<INTMCharts> findAll() {
		return getPersistence().findAll();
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
	public static List<INTMCharts> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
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
	public static List<INTMCharts> findAll(
		int start, int end, OrderByComparator<INTMCharts> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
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
	public static List<INTMCharts> findAll(
		int start, int end, OrderByComparator<INTMCharts> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the intm chartses from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of intm chartses.
	 *
	 * @return the number of intm chartses
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static INTMChartsPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(INTMChartsPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile INTMChartsPersistence _persistence;

}