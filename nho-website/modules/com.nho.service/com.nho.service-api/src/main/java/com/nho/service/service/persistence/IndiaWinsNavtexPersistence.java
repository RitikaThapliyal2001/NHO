/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiaWinsNavtexException;
import com.nho.service.model.IndiaWinsNavtex;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the india wins navtex service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexUtil
 * @generated
 */
@ProviderType
public interface IndiaWinsNavtexPersistence
	extends BasePersistence<IndiaWinsNavtex> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiaWinsNavtexUtil} to access the india wins navtex persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status);

	/**
	 * Returns a range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtexes where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex[] findBygetIndiaWinNavtexData_byStatus_PrevAndNext(
			long indiaWinsNavtexId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Removes all the india wins navtexes where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetIndiaWinNavtexData_byStatus(String status);

	/**
	 * Returns the number of india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navtexes
	 */
	public int countBygetIndiaWinNavtexData_byStatus(String status);

	/**
	 * Returns all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex);

	/**
	 * Returns a range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBystatusofNavtex_First(
			String statusofNavtex,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBystatusofNavtex_First(
		String statusofNavtex,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBystatusofNavtex_Last(
			String statusofNavtex,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBystatusofNavtex_Last(
		String statusofNavtex,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex[] findBystatusofNavtex_PrevAndNext(
			long indiaWinsNavtexId, String statusofNavtex,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Removes all the india wins navtexes where statusofNavtex = &#63; from the database.
	 *
	 * @param statusofNavtex the statusof navtex
	 */
	public void removeBystatusofNavtex(String statusofNavtex);

	/**
	 * Returns the number of india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the number of matching india wins navtexes
	 */
	public int countBystatusofNavtex(String statusofNavtex);

	/**
	 * Returns all the india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex>
		findBygetIndiaWinNavtexData_byChartNum(String charts);

	/**
	 * Returns a range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex>
		findBygetIndiaWinNavtexData_byChartNum(
			String charts, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex>
		findBygetIndiaWinNavtexData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtexes where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex>
		findBygetIndiaWinNavtexData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_First(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_First(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_Last(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_Last(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex[] findBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
			long indiaWinsNavtexId, String charts,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Removes all the india wins navtexes where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public void removeBygetIndiaWinNavtexData_byChartNum(String charts);

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	public int countBygetIndiaWinNavtexData_byChartNum(String charts);

	/**
	 * Returns the india wins navtex where charts = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetNavtexData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNum(String charts);

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNum(
		String charts, boolean useFinderCache);

	/**
	 * Removes the india wins navtex where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navtex that was removed
	 */
	public IndiaWinsNavtex removeBygetNavtexData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	public int countBygetNavtexData_byChartNum(String charts);

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex findBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId);

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId, boolean useFinderCache);

	/**
	 * Removes the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex that was removed
	 */
	public IndiaWinsNavtex removeBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the number of india wins navtexes where charts = &#63; and indiaWinsNavtexId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtexes
	 */
	public int countBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId);

	/**
	 * Caches the india wins navtex in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 */
	public void cacheResult(IndiaWinsNavtex indiaWinsNavtex);

	/**
	 * Caches the india wins navtexes in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexes the india wins navtexes
	 */
	public void cacheResult(java.util.List<IndiaWinsNavtex> indiaWinsNavtexes);

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	public IndiaWinsNavtex create(long indiaWinsNavtexId);

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex remove(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException;

	public IndiaWinsNavtex updateImpl(IndiaWinsNavtex indiaWinsNavtex);

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex findByPrimaryKey(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException;

	/**
	 * Returns the india wins navtex with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex, or <code>null</code> if a india wins navtex with the primary key could not be found
	 */
	public IndiaWinsNavtex fetchByPrimaryKey(long indiaWinsNavtexId);

	/**
	 * Returns all the india wins navtexes.
	 *
	 * @return the india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findAll();

	/**
	 * Returns a range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtexes
	 */
	public java.util.List<IndiaWinsNavtex> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtex>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the india wins navtexes from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	public int countAll();

}