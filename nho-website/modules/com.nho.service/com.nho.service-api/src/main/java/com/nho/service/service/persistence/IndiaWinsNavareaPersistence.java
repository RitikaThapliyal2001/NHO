/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiaWinsNavareaException;
import com.nho.service.model.IndiaWinsNavarea;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the india wins navarea service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavareaUtil
 * @generated
 */
@ProviderType
public interface IndiaWinsNavareaPersistence
	extends BasePersistence<IndiaWinsNavarea> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiaWinsNavareaUtil} to access the india wins navarea persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byStatus(String status);

	/**
	 * Returns a range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byStatus(
			String status, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea[] findBygetIndiaWinNavareaData_byStatus_PrevAndNext(
			long indiaWinsNavareaId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Removes all the india wins navareas where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetIndiaWinNavareaData_byStatus(String status);

	/**
	 * Returns the number of india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navareas
	 */
	public int countBygetIndiaWinNavareaData_byStatus(String status);

	/**
	 * Returns all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea);

	/**
	 * Returns a range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBystatusOfNavarea_First(
			String statusOfNavarea,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBystatusOfNavarea_First(
		String statusOfNavarea,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBystatusOfNavarea_Last(
			String statusOfNavarea,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBystatusOfNavarea_Last(
		String statusOfNavarea,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea[] findBystatusOfNavarea_PrevAndNext(
			long indiaWinsNavareaId, String statusOfNavarea,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Removes all the india wins navareas where statusOfNavarea = &#63; from the database.
	 *
	 * @param statusOfNavarea the status of navarea
	 */
	public void removeBystatusOfNavarea(String statusOfNavarea);

	/**
	 * Returns the number of india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the number of matching india wins navareas
	 */
	public int countBystatusOfNavarea(String statusOfNavarea);

	/**
	 * Returns all the india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(String charts);

	/**
	 * Returns a range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byChartNum_First(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byChartNum_First(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byChartNum_Last(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
				orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byChartNum_Last(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea[]
			findBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				long indiaWinsNavareaId, String charts,
				com.liferay.portal.kernel.util.OrderByComparator
					<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Removes all the india wins navareas where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public void removeBygetIndiaWinNavareaData_byChartNum(String charts);

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	public int countBygetIndiaWinNavareaData_byChartNum(String charts);

	/**
	 * Returns the india wins navarea where charts = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetNavareaData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNum(String charts);

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNum(
		String charts, boolean useFinderCache);

	/**
	 * Removes the india wins navarea where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navarea that was removed
	 */
	public IndiaWinsNavarea removeBygetNavareaData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	public int countBygetNavareaData_byChartNum(String charts);

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea findBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId);

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId, boolean useFinderCache);

	/**
	 * Removes the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the india wins navarea that was removed
	 */
	public IndiaWinsNavarea removeBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the number of india wins navareas where charts = &#63; and indiaWinsNavareaId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching india wins navareas
	 */
	public int countBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId);

	/**
	 * Caches the india wins navarea in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 */
	public void cacheResult(IndiaWinsNavarea indiaWinsNavarea);

	/**
	 * Caches the india wins navareas in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavareas the india wins navareas
	 */
	public void cacheResult(java.util.List<IndiaWinsNavarea> indiaWinsNavareas);

	/**
	 * Creates a new india wins navarea with the primary key. Does not add the india wins navarea to the database.
	 *
	 * @param indiaWinsNavareaId the primary key for the new india wins navarea
	 * @return the new india wins navarea
	 */
	public IndiaWinsNavarea create(long indiaWinsNavareaId);

	/**
	 * Removes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea remove(long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException;

	public IndiaWinsNavarea updateImpl(IndiaWinsNavarea indiaWinsNavarea);

	/**
	 * Returns the india wins navarea with the primary key or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea findByPrimaryKey(long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the india wins navarea with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea, or <code>null</code> if a india wins navarea with the primary key could not be found
	 */
	public IndiaWinsNavarea fetchByPrimaryKey(long indiaWinsNavareaId);

	/**
	 * Returns all the india wins navareas.
	 *
	 * @return the india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findAll();

	/**
	 * Returns a range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navareas
	 */
	public java.util.List<IndiaWinsNavarea> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavarea>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the india wins navareas from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of india wins navareas.
	 *
	 * @return the number of india wins navareas
	 */
	public int countAll();

}