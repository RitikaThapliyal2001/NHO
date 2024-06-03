/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsNavarea;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the india wins navarea service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiaWinsNavareaPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavareaPersistence
 * @generated
 */
public class IndiaWinsNavareaUtil {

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
	public static void clearCache(IndiaWinsNavarea indiaWinsNavarea) {
		getPersistence().clearCache(indiaWinsNavarea);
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
	public static Map<Serializable, IndiaWinsNavarea> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiaWinsNavarea> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiaWinsNavarea> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiaWinsNavarea> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiaWinsNavarea update(IndiaWinsNavarea indiaWinsNavarea) {
		return getPersistence().update(indiaWinsNavarea);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiaWinsNavarea update(
		IndiaWinsNavarea indiaWinsNavarea, ServiceContext serviceContext) {

		return getPersistence().update(indiaWinsNavarea, serviceContext);
	}

	/**
	 * Returns all the india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navareas
	 */
	public static List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status) {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus(status);
	}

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
	public static List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus(
			status, start, end);
	}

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
	public static List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus(
			status, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_First(
			String status,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_First(
		String status, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavareaData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_Last(
			String status,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetIndiaWinNavareaData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_Last(
		String status, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavareaData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea[]
			findBygetIndiaWinNavareaData_byStatus_PrevAndNext(
				long indiaWinsNavareaId, String status,
				OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().
			findBygetIndiaWinNavareaData_byStatus_PrevAndNext(
				indiaWinsNavareaId, status, orderByComparator);
	}

	/**
	 * Removes all the india wins navareas where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetIndiaWinNavareaData_byStatus(String status) {
		getPersistence().removeBygetIndiaWinNavareaData_byStatus(status);
	}

	/**
	 * Returns the number of india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navareas
	 */
	public static int countBygetIndiaWinNavareaData_byStatus(String status) {
		return getPersistence().countBygetIndiaWinNavareaData_byStatus(status);
	}

	/**
	 * Returns all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the matching india wins navareas
	 */
	public static List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea) {

		return getPersistence().findBystatusOfNavarea(statusOfNavarea);
	}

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
	public static List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end) {

		return getPersistence().findBystatusOfNavarea(
			statusOfNavarea, start, end);
	}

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
	public static List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().findBystatusOfNavarea(
			statusOfNavarea, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBystatusOfNavarea(
			statusOfNavarea, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBystatusOfNavarea_First(
			String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBystatusOfNavarea_First(
			statusOfNavarea, orderByComparator);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBystatusOfNavarea_First(
		String statusOfNavarea,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBystatusOfNavarea_First(
			statusOfNavarea, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBystatusOfNavarea_Last(
			String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBystatusOfNavarea_Last(
			statusOfNavarea, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBystatusOfNavarea_Last(
		String statusOfNavarea,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBystatusOfNavarea_Last(
			statusOfNavarea, orderByComparator);
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea[] findBystatusOfNavarea_PrevAndNext(
			long indiaWinsNavareaId, String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBystatusOfNavarea_PrevAndNext(
			indiaWinsNavareaId, statusOfNavarea, orderByComparator);
	}

	/**
	 * Removes all the india wins navareas where statusOfNavarea = &#63; from the database.
	 *
	 * @param statusOfNavarea the status of navarea
	 */
	public static void removeBystatusOfNavarea(String statusOfNavarea) {
		getPersistence().removeBystatusOfNavarea(statusOfNavarea);
	}

	/**
	 * Returns the number of india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the number of matching india wins navareas
	 */
	public static int countBystatusOfNavarea(String statusOfNavarea) {
		return getPersistence().countBystatusOfNavarea(statusOfNavarea);
	}

	/**
	 * Returns all the india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navareas
	 */
	public static List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(String charts) {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum(charts);
	}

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
	public static List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end) {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum(
			charts, start, end);
	}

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
	public static List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end,
			OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum(
			charts, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavarea>
		findBygetIndiaWinNavareaData_byChartNum(
			String charts, int start, int end,
			OrderByComparator<IndiaWinsNavarea> orderByComparator,
			boolean useFinderCache) {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum(
			charts, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea
			findBygetIndiaWinNavareaData_byChartNum_First(
				String charts,
				OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea
		fetchBygetIndiaWinNavareaData_byChartNum_First(
			String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavareaData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBygetIndiaWinNavareaData_byChartNum_Last(
			String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetIndiaWinNavareaData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea
		fetchBygetIndiaWinNavareaData_byChartNum_Last(
			String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavareaData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea[]
			findBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				long indiaWinsNavareaId, String charts,
				OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().
			findBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				indiaWinsNavareaId, charts, orderByComparator);
	}

	/**
	 * Removes all the india wins navareas where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public static void removeBygetIndiaWinNavareaData_byChartNum(
		String charts) {

		getPersistence().removeBygetIndiaWinNavareaData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	public static int countBygetIndiaWinNavareaData_byChartNum(String charts) {
		return getPersistence().countBygetIndiaWinNavareaData_byChartNum(
			charts);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBygetNavareaData_byChartNum(
			String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetNavareaData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetNavareaData_byChartNum(
		String charts) {

		return getPersistence().fetchBygetNavareaData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetNavareaData_byChartNum(
		String charts, boolean useFinderCache) {

		return getPersistence().fetchBygetNavareaData_byChartNum(
			charts, useFinderCache);
	}

	/**
	 * Removes the india wins navarea where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navarea that was removed
	 */
	public static IndiaWinsNavarea removeBygetNavareaData_byChartNum(
			String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().removeBygetNavareaData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	public static int countBygetNavareaData_byChartNum(String charts) {
		return getPersistence().countBygetNavareaData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea findBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId) {

		return getPersistence().fetchBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	public static IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId, boolean useFinderCache) {

		return getPersistence().fetchBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId, useFinderCache);
	}

	/**
	 * Removes the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the india wins navarea that was removed
	 */
	public static IndiaWinsNavarea removeBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().removeBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId);
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63; and indiaWinsNavareaId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching india wins navareas
	 */
	public static int countBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId) {

		return getPersistence().countBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId);
	}

	/**
	 * Caches the india wins navarea in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 */
	public static void cacheResult(IndiaWinsNavarea indiaWinsNavarea) {
		getPersistence().cacheResult(indiaWinsNavarea);
	}

	/**
	 * Caches the india wins navareas in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavareas the india wins navareas
	 */
	public static void cacheResult(List<IndiaWinsNavarea> indiaWinsNavareas) {
		getPersistence().cacheResult(indiaWinsNavareas);
	}

	/**
	 * Creates a new india wins navarea with the primary key. Does not add the india wins navarea to the database.
	 *
	 * @param indiaWinsNavareaId the primary key for the new india wins navarea
	 * @return the new india wins navarea
	 */
	public static IndiaWinsNavarea create(long indiaWinsNavareaId) {
		return getPersistence().create(indiaWinsNavareaId);
	}

	/**
	 * Removes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea remove(long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().remove(indiaWinsNavareaId);
	}

	public static IndiaWinsNavarea updateImpl(
		IndiaWinsNavarea indiaWinsNavarea) {

		return getPersistence().updateImpl(indiaWinsNavarea);
	}

	/**
	 * Returns the india wins navarea with the primary key or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea findByPrimaryKey(long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return getPersistence().findByPrimaryKey(indiaWinsNavareaId);
	}

	/**
	 * Returns the india wins navarea with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea, or <code>null</code> if a india wins navarea with the primary key could not be found
	 */
	public static IndiaWinsNavarea fetchByPrimaryKey(long indiaWinsNavareaId) {
		return getPersistence().fetchByPrimaryKey(indiaWinsNavareaId);
	}

	/**
	 * Returns all the india wins navareas.
	 *
	 * @return the india wins navareas
	 */
	public static List<IndiaWinsNavarea> findAll() {
		return getPersistence().findAll();
	}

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
	public static List<IndiaWinsNavarea> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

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
	public static List<IndiaWinsNavarea> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavarea> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the india wins navareas from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of india wins navareas.
	 *
	 * @return the number of india wins navareas
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiaWinsNavareaPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(IndiaWinsNavareaPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile IndiaWinsNavareaPersistence _persistence;

}