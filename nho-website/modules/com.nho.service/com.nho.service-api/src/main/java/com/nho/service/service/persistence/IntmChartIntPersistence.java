/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIntmChartIntException;
import com.nho.service.model.IntmChartInt;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the intm chart int service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartIntUtil
 * @generated
 */
@ProviderType
public interface IntmChartIntPersistence extends BasePersistence<IntmChartInt> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IntmChartIntUtil} to access the intm chart int persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm chart ints
	 */
	public java.util.List<IntmChartInt> findBygetIntChartData_byStatus(
		String status);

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
	public java.util.List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end);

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
	public java.util.List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator);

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
	public java.util.List<IntmChartInt> findBygetIntChartData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public IntmChartInt findBygetIntChartData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
				orderByComparator)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the first intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator);

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public IntmChartInt findBygetIntChartData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
				orderByComparator)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the last intm chart int in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator);

	/**
	 * Returns the intm chart ints before and after the current intm chart int in the ordered set where status = &#63;.
	 *
	 * @param intmChartIntId the primary key of the current intm chart int
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public IntmChartInt[] findBygetIntChartData_byStatus_PrevAndNext(
			long intmChartIntId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
				orderByComparator)
		throws NoSuchIntmChartIntException;

	/**
	 * Removes all the intm chart ints where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetIntChartData_byStatus(String status);

	/**
	 * Returns the number of intm chart ints where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm chart ints
	 */
	public int countBygetIntChartData_byStatus(String status);

	/**
	 * Returns the intm chart int where chartNum = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public IntmChartInt findBygetIntChartData_chartNum(String chartNum)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_chartNum(String chartNum);

	/**
	 * Returns the intm chart int where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_chartNum(
		String chartNum, boolean useFinderCache);

	/**
	 * Removes the intm chart int where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the intm chart int that was removed
	 */
	public IntmChartInt removeBygetIntChartData_chartNum(String chartNum)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the number of intm chart ints where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching intm chart ints
	 */
	public int countBygetIntChartData_chartNum(String chartNum);

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int
	 * @throws NoSuchIntmChartIntException if a matching intm chart int could not be found
	 */
	public IntmChartInt findBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt);

	/**
	 * Returns the intm chart int where chartNum = &#63; and statusInChartInt = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching intm chart int, or <code>null</code> if a matching intm chart int could not be found
	 */
	public IntmChartInt fetchBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt, boolean useFinderCache);

	/**
	 * Removes the intm chart int where chartNum = &#63; and statusInChartInt = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the intm chart int that was removed
	 */
	public IntmChartInt removeBygetIntChartData_chartNumStatus(
			String chartNum, String statusInChartInt)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the number of intm chart ints where chartNum = &#63; and statusInChartInt = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param statusInChartInt the status in chart int
	 * @return the number of matching intm chart ints
	 */
	public int countBygetIntChartData_chartNumStatus(
		String chartNum, String statusInChartInt);

	/**
	 * Caches the intm chart int in the entity cache if it is enabled.
	 *
	 * @param intmChartInt the intm chart int
	 */
	public void cacheResult(IntmChartInt intmChartInt);

	/**
	 * Caches the intm chart ints in the entity cache if it is enabled.
	 *
	 * @param intmChartInts the intm chart ints
	 */
	public void cacheResult(java.util.List<IntmChartInt> intmChartInts);

	/**
	 * Creates a new intm chart int with the primary key. Does not add the intm chart int to the database.
	 *
	 * @param intmChartIntId the primary key for the new intm chart int
	 * @return the new intm chart int
	 */
	public IntmChartInt create(long intmChartIntId);

	/**
	 * Removes the intm chart int with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int that was removed
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public IntmChartInt remove(long intmChartIntId)
		throws NoSuchIntmChartIntException;

	public IntmChartInt updateImpl(IntmChartInt intmChartInt);

	/**
	 * Returns the intm chart int with the primary key or throws a <code>NoSuchIntmChartIntException</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int
	 * @throws NoSuchIntmChartIntException if a intm chart int with the primary key could not be found
	 */
	public IntmChartInt findByPrimaryKey(long intmChartIntId)
		throws NoSuchIntmChartIntException;

	/**
	 * Returns the intm chart int with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int, or <code>null</code> if a intm chart int with the primary key could not be found
	 */
	public IntmChartInt fetchByPrimaryKey(long intmChartIntId);

	/**
	 * Returns all the intm chart ints.
	 *
	 * @return the intm chart ints
	 */
	public java.util.List<IntmChartInt> findAll();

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
	public java.util.List<IntmChartInt> findAll(int start, int end);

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
	public java.util.List<IntmChartInt> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator);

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
	public java.util.List<IntmChartInt> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmChartInt>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the intm chart ints from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of intm chart ints.
	 *
	 * @return the number of intm chart ints
	 */
	public int countAll();

}