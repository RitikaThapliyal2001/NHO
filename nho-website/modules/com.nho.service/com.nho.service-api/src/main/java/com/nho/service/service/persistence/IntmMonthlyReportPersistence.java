/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIntmMonthlyReportException;
import com.nho.service.model.IntmMonthlyReport;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the intm monthly report service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReportUtil
 * @generated
 */
@ProviderType
public interface IntmMonthlyReportPersistence
	extends BasePersistence<IntmMonthlyReport> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IntmMonthlyReportUtil} to access the intm monthly report persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm monthly reports
	 */
	public java.util.List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(String status);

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
	public java.util.List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end);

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
	public java.util.List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
				orderByComparator);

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
	public java.util.List<IntmMonthlyReport>
		findBygetIntMonthlyReportData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
				orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport findBygetIntMonthlyReportData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
				orderByComparator)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Returns the first intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
			orderByComparator);

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport findBygetIntMonthlyReportData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
				orderByComparator)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Returns the last intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
			orderByComparator);

	/**
	 * Returns the intm monthly reports before and after the current intm monthly report in the ordered set where status = &#63;.
	 *
	 * @param intmMonthlyReportId the primary key of the current intm monthly report
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public IntmMonthlyReport[]
			findBygetIntMonthlyReportData_byStatus_PrevAndNext(
				long intmMonthlyReportId, String status,
				com.liferay.portal.kernel.util.OrderByComparator
					<IntmMonthlyReport> orderByComparator)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Removes all the intm monthly reports where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetIntMonthlyReportData_byStatus(String status);

	/**
	 * Returns the number of intm monthly reports where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm monthly reports
	 */
	public int countBygetIntMonthlyReportData_byStatus(String status);

	/**
	 * Returns the intm monthly report where userId = &#63; or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport findBygetIntMonthlyReportData_byUserId(long userId)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId);

	/**
	 * Returns the intm monthly report where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm monthly report, or <code>null</code> if a matching intm monthly report could not be found
	 */
	public IntmMonthlyReport fetchBygetIntMonthlyReportData_byUserId(
		long userId, boolean useFinderCache);

	/**
	 * Removes the intm monthly report where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the intm monthly report that was removed
	 */
	public IntmMonthlyReport removeBygetIntMonthlyReportData_byUserId(
			long userId)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Returns the number of intm monthly reports where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching intm monthly reports
	 */
	public int countBygetIntMonthlyReportData_byUserId(long userId);

	/**
	 * Caches the intm monthly report in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReport the intm monthly report
	 */
	public void cacheResult(IntmMonthlyReport intmMonthlyReport);

	/**
	 * Caches the intm monthly reports in the entity cache if it is enabled.
	 *
	 * @param intmMonthlyReports the intm monthly reports
	 */
	public void cacheResult(
		java.util.List<IntmMonthlyReport> intmMonthlyReports);

	/**
	 * Creates a new intm monthly report with the primary key. Does not add the intm monthly report to the database.
	 *
	 * @param intmMonthlyReportId the primary key for the new intm monthly report
	 * @return the new intm monthly report
	 */
	public IntmMonthlyReport create(long intmMonthlyReportId);

	/**
	 * Removes the intm monthly report with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report that was removed
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public IntmMonthlyReport remove(long intmMonthlyReportId)
		throws NoSuchIntmMonthlyReportException;

	public IntmMonthlyReport updateImpl(IntmMonthlyReport intmMonthlyReport);

	/**
	 * Returns the intm monthly report with the primary key or throws a <code>NoSuchIntmMonthlyReportException</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws NoSuchIntmMonthlyReportException if a intm monthly report with the primary key could not be found
	 */
	public IntmMonthlyReport findByPrimaryKey(long intmMonthlyReportId)
		throws NoSuchIntmMonthlyReportException;

	/**
	 * Returns the intm monthly report with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report, or <code>null</code> if a intm monthly report with the primary key could not be found
	 */
	public IntmMonthlyReport fetchByPrimaryKey(long intmMonthlyReportId);

	/**
	 * Returns all the intm monthly reports.
	 *
	 * @return the intm monthly reports
	 */
	public java.util.List<IntmMonthlyReport> findAll();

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
	public java.util.List<IntmMonthlyReport> findAll(int start, int end);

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
	public java.util.List<IntmMonthlyReport> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
			orderByComparator);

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
	public java.util.List<IntmMonthlyReport> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmMonthlyReport>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the intm monthly reports from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of intm monthly reports.
	 *
	 * @return the number of intm monthly reports
	 */
	public int countAll();

}