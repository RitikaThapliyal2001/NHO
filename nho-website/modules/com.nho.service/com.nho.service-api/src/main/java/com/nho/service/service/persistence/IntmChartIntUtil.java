/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IntmChartInt;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the intm chart int service. This utility wraps <code>com.nho.service.service.persistence.impl.IntmChartIntPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartIntPersistence
 * @generated
 */
public class IntmChartIntUtil {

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
	public static void clearCache(IntmChartInt intmChartInt) {
		getPersistence().clearCache(intmChartInt);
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
	public static Map<Serializable, IntmChartInt> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IntmChartInt> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IntmChartInt> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IntmChartInt> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IntmChartInt> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IntmChartInt update(IntmChartInt intmChartInt) {
		return getPersistence().update(intmChartInt);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IntmChartInt update(
		IntmChartInt intmChartInt, ServiceContext serviceContext) {

		return getPersistence().update(intmChartInt, serviceContext);
	}

	/**
	 * Returns all the intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm chart ints
	 */
	public static List<IntmChartInt> findBygetIntChartData_byStatus(
		String status) {

		return getPersistence().findBygetIntChartData_byStatus(status);
	}

	/**
	 * Returns a range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @return the range of matching intm chart ints
	 */
	public static List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetIntChartData_byStatus(
			status, start, end);
	}

	/**
	 * Returns an ordered range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chart ints
	 */
	public static List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmChartInt> orderByComparator) {

		return getPersistence().findBygetIntChartData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm chart ints where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chart ints
	 */
	public static List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmChartInt> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIntChartData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public static IntmChartInt findBygetIntChartData_byStatus_First(
			String status, OrderByComparator<IntmChartInt> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findBygetIntChartData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_byStatus_First(
		String status, OrderByComparator<IntmChartInt> orderByComparator) {

		return getPersistence().fetchBygetIntChartData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public static IntmChartInt findBygetIntChartData_byStatus_Last(
			String status, OrderByComparator<IntmChartInt> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findBygetIntChartData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_byStatus_Last(
		String status, OrderByComparator<IntmChartInt> orderByComparator) {

		return getPersistence().fetchBygetIntChartData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the intm chart ints before and after the current intm chart int in the ordered set where status = &#63;.
	 *
	 * @param intmChartIntId the primary key of the current intm chart int
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public static IntmChartInt[] findBygetIntChartData_byStatus_PrevAndNext(
			long intmChartIntId, String status,
			OrderByComparator<IntmChartInt> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findBygetIntChartData_byStatus_PrevAndNext(
			intmChartIntId, status, orderByComparator);
	}

	/**
	 * Removes all the intm chart ints where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetIntChartData_byStatus(String status) {
		getPersistence().removeBygetIntChartData_byStatus(status);
	}

	/**
	 * Returns the number of intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm chart ints
	 */
	public static int countBygetIntChartData_byStatus(String status) {
		return getPersistence().countBygetIntChartData_byStatus(status);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public static IntmChartInt findBygetIntChartData_chartNum(String chartNum)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findBygetIntChartData_chartNum(chartNum);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_chartNum(
		String chartNum) {

		return getPersistence().fetchBygetIntChartData_chartNum(chartNum);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_chartNum(
		String chartNum, boolean useFinderCache) {

		return getPersistence().fetchBygetIntChartData_chartNum(
			chartNum, useFinderCache);
	}

	/**
	 * Removes the intm chart int where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the intm chart int that was removed
	 */
	public static IntmChartInt removeBygetIntChartData_chartNum(String chartNum)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().removeBygetIntChartData_chartNum(chartNum);
	}

	/**
	 * Returns the number of intm chart ints where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching intm chart ints
	 */
	public static int countBygetIntChartData_chartNum(String chartNum) {
		return getPersistence().countBygetIntChartData_chartNum(chartNum);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public static IntmChartInt findBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt) {

		return getPersistence().fetchBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);
	}

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public static IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt, boolean useFinderCache) {

		return getPersistence().fetchBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt, useFinderCache);
	}

	/**
	 * Removes the intm chart int where chartNum = &#63; and statusInChartInt = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the intm chart int that was removed
	 */
	public static IntmChartInt removeBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().removeBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);
	}

	/**
	 * Returns the number of intm chart ints where chartNum = &#63; and statusInChartInt = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the number of matching intm chart ints
	 */
	public static int countBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt) {

		return getPersistence().countBygetIntChartData_chartNumStatus(
			chartNum, statusInChartInt);
	}

	/**
	 * Caches the intm chart int in the entity cache if it is enabled.
	 *
	 * @param intmChartInt the intm chart int
	 */
	public static void cacheResult(IntmChartInt intmChartInt) {
		getPersistence().cacheResult(intmChartInt);
	}

	/**
	 * Caches the intm chart ints in the entity cache if it is enabled.
	 *
	 * @param intmChartInts the intm chart ints
	 */
	public static void cacheResult(List<IntmChartInt> intmChartInts) {
		getPersistence().cacheResult(intmChartInts);
	}

	/**
	 * Creates a new intm chart int with the primary key. Does not add the intm chart int to the database.
	 *
	 * @param intmChartIntId the primary key for the new intm chart int
	 * @return the new intm chart int
	 */
	public static IntmChartInt create(long intmChartIntId) {
		return getPersistence().create(intmChartIntId);
	}

	/**
	 * Removes the intm chart int with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int that was removed
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public static IntmChartInt remove(long intmChartIntId)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().remove(intmChartIntId);
	}

	public static IntmChartInt updateImpl(IntmChartInt intmChartInt) {
		return getPersistence().updateImpl(intmChartInt);
	}

	/**
	 * Returns the intm chart int with the primary key or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public static IntmChartInt findByPrimaryKey(long intmChartIntId)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return getPersistence().findByPrimaryKey(intmChartIntId);
	}

	/**
	 * Returns the intm chart int with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int, or <code>null</code> if a intm chart int with the primary key could not be found
	 */
	public static IntmChartInt fetchByPrimaryKey(long intmChartIntId) {
		return getPersistence().fetchByPrimaryKey(intmChartIntId);
	}

	/**
	 * Returns all the intm chart ints.
	 *
	 * @return the intm chart ints
	 */
	public static List<IntmChartInt> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @return the range of intm chart ints
	 */
	public static List<IntmChartInt> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm chart ints
	 */
	public static List<IntmChartInt> findAll(
		int start, int end, OrderByComparator<IntmChartInt> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm chart ints
	 */
	public static List<IntmChartInt> findAll(
		int start, int end, OrderByComparator<IntmChartInt> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the intm chart ints from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of intm chart ints.
	 *
	 * @return the number of intm chart ints
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IntmChartIntPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(IntmChartIntPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile IntmChartIntPersistence _persistence;

}