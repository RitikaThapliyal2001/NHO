/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IntmMonthlyReport;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the intm monthly report service. This utility wraps <code>com.nho.service.service.persistence.impl.IntmMonthlyReportPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReportPersistence
 * @generated
 */
public class IntmMonthlyReportUtil {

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
	public static void clearCache(IntmMonthlyReport intmMonthlyReport) {
		getPersistence().clearCache(intmMonthlyReport);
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
	public static Map<Serializable, IntmMonthlyReport> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IntmMonthlyReport> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IntmMonthlyReport> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IntmMonthlyReport> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IntmMonthlyReport update(
		IntmMonthlyReport intmMonthlyReport) {

		return getPersistence().update(intmMonthlyReport);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IntmMonthlyReport update(
		IntmMonthlyReport intmMonthlyReport, ServiceContext serviceContext) {

		return getPersistence().update(intmMonthlyReport, serviceContext);
	}

	/**
	 * Returns all the intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm monthly reports
	 */
	public static List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(String status) {

		return getPersistence().findBygetIntMonthlyReportData_byStatus(status);
	}

	/**
	 * Returns a range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @return the range of matching intm monthly reports
	 */
	public static List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end) {

		return getPersistence().findBygetIntMonthlyReportData_byStatus(
			status, start, end);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm monthly reports
	 */
	public static List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end,
			OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return getPersistence().findBygetIntMonthlyReportData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm monthly reports
	 */
	public static List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end,
			OrderByComparator<IntmMonthlyReport> orderByComparator,
			boolean useFinderCache) {

		return getPersistence().findBygetIntMonthlyReportData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport
			findBygetIntMonthlyReportData_byStatus_First(
				String status,
				OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().findBygetIntMonthlyReportData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport
		fetchBygetIntMonthlyReportData_byStatus_First(
			String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return getPersistence().fetchBygetIntMonthlyReportData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport findBygetIntMonthlyReportData_byStatus_Last(
			String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().findBygetIntMonthlyReportData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport
		fetchBygetIntMonthlyReportData_byStatus_Last(
			String status,
			OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return getPersistence().fetchBygetIntMonthlyReportData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the intm monthly reports before and after the current intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param intmMonthlyReportId the primary key of the current intm monthly report
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public static IntmMonthlyReport[]
			findBygetIntMonthlyReportData_byStatus_PrevAndNext(
				long intmMonthlyReportId, String status,
				OrderByComparator<IntmMonthlyReport> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().
			findBygetIntMonthlyReportData_byStatus_PrevAndNext(
				intmMonthlyReportId, status, orderByComparator);
	}

	/**
	 * Removes all the intm monthly reports where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetIntMonthlyReportData_byStatus(String status) {
		getPersistence().removeBygetIntMonthlyReportData_byStatus(status);
	}

	/**
	 * Returns the number of intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm monthly reports
	 */
	public static int countBygetIntMonthlyReportData_byStatus(String status) {
		return getPersistence().countBygetIntMonthlyReportData_byStatus(status);
	}

	/**
	 * Returns the intm monthly report where userId = &#63; or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport findBygetIntMonthlyReportData_byUserId(
			long userId)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().findBygetIntMonthlyReportData_byUserId(userId);
	}

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId) {

		return getPersistence().fetchBygetIntMonthlyReportData_byUserId(userId);
	}

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public static IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId, boolean useFinderCache) {

		return getPersistence().fetchBygetIntMonthlyReportData_byUserId(
			userId, useFinderCache);
	}

	/**
	 * Removes the intm monthly report where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the intm monthly report that was removed
	 */
	public static IntmMonthlyReport removeBygetIntMonthlyReportData_byUserId(
			long userId)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().removeBygetIntMonthlyReportData_byUserId(
			userId);
	}

	/**
	 * Returns the number of intm monthly reports where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching intm monthly reports
	 */
	public static int countBygetIntMonthlyReportData_byUserId(long userId) {
		return getPersistence().countBygetIntMonthlyReportData_byUserId(userId);
	}

	/**
	 * Caches the intm monthly report in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReport the intm monthly report
	 */
	public static void cacheResult(IntmMonthlyReport intmMonthlyReport) {
		getPersistence().cacheResult(intmMonthlyReport);
	}

	/**
	 * Caches the intm monthly reports in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReports the intm monthly reports
	 */
	public static void cacheResult(List<IntmMonthlyReport> intmMonthlyReports) {
		getPersistence().cacheResult(intmMonthlyReports);
	}

	/**
	 * Creates a new intm monthly report with the primary key. Does not add the intm monthly report to the database.
	 *
	 * @param intmMonthlyReportId the primary key for the new intm monthly report
	 * @return the new intm monthly report
	 */
	public static IntmMonthlyReport create(long intmMonthlyReportId) {
		return getPersistence().create(intmMonthlyReportId);
	}

	/**
	 * Removes the intm monthly report with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report that was removed
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public static IntmMonthlyReport remove(long intmMonthlyReportId)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().remove(intmMonthlyReportId);
	}

	public static IntmMonthlyReport updateImpl(
		IntmMonthlyReport intmMonthlyReport) {

		return getPersistence().updateImpl(intmMonthlyReport);
	}

	/**
	 * Returns the intm monthly report with the primary key or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public static IntmMonthlyReport findByPrimaryKey(long intmMonthlyReportId)
		throws com.nho.service.exception.NoSuchIntmMonthlyReportException {

		return getPersistence().findByPrimaryKey(intmMonthlyReportId);
	}

	/**
	 * Returns the intm monthly report with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report, or <code>null</code> if a intm monthly report with the primary key could not be found
	 */
	public static IntmMonthlyReport fetchByPrimaryKey(
		long intmMonthlyReportId) {

		return getPersistence().fetchByPrimaryKey(intmMonthlyReportId);
	}

	/**
	 * Returns all the intm monthly reports.
	 *
	 * @return the intm monthly reports
	 */
	public static List<IntmMonthlyReport> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @return the range of intm monthly reports
	 */
	public static List<IntmMonthlyReport> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm monthly reports
	 */
	public static List<IntmMonthlyReport> findAll(
		int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm monthly reports
	 */
	public static List<IntmMonthlyReport> findAll(
		int start, int end,
		OrderByComparator<IntmMonthlyReport> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the intm monthly reports from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of intm monthly reports.
	 *
	 * @return the number of intm monthly reports
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IntmMonthlyReportPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		IntmMonthlyReportPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile IntmMonthlyReportPersistence _persistence;

}