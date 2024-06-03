/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsNavtex;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the india wins navtex service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiaWinsNavtexPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexPersistence
 * @generated
 */
public class IndiaWinsNavtexUtil {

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
	public static void clearCache(IndiaWinsNavtex indiaWinsNavtex) {
		getPersistence().clearCache(indiaWinsNavtex);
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
	public static Map<Serializable, IndiaWinsNavtex> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiaWinsNavtex> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiaWinsNavtex> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiaWinsNavtex> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiaWinsNavtex update(IndiaWinsNavtex indiaWinsNavtex) {
		return getPersistence().update(indiaWinsNavtex);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiaWinsNavtex update(
		IndiaWinsNavtex indiaWinsNavtex, ServiceContext serviceContext) {

		return getPersistence().update(indiaWinsNavtex, serviceContext);
	}

	/**
	 * Returns all the india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navtexes
	 */
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status) {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus(status);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus(
			status, start, end);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus(
			status, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_First(
			String status, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_First(
		String status, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavtexData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetIndiaWinNavtexData_byStatus_Last(
			String status, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetIndiaWinNavtexData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byStatus_Last(
		String status, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavtexData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex[]
			findBygetIndiaWinNavtexData_byStatus_PrevAndNext(
				long indiaWinsNavtexId, String status,
				OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().
			findBygetIndiaWinNavtexData_byStatus_PrevAndNext(
				indiaWinsNavtexId, status, orderByComparator);
	}

	/**
	 * Removes all the india wins navtexes where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetIndiaWinNavtexData_byStatus(String status) {
		getPersistence().removeBygetIndiaWinNavtexData_byStatus(status);
	}

	/**
	 * Returns the number of india wins navtexes where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navtexes
	 */
	public static int countBygetIndiaWinNavtexData_byStatus(String status) {
		return getPersistence().countBygetIndiaWinNavtexData_byStatus(status);
	}

	/**
	 * Returns all the india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the matching india wins navtexes
	 */
	public static List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex) {

		return getPersistence().findBystatusofNavtex(statusofNavtex);
	}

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
	public static List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end) {

		return getPersistence().findBystatusofNavtex(
			statusofNavtex, start, end);
	}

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
	public static List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().findBystatusofNavtex(
			statusofNavtex, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavtex> findBystatusofNavtex(
		String statusofNavtex, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBystatusofNavtex(
			statusofNavtex, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBystatusofNavtex_First(
			String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBystatusofNavtex_First(
			statusofNavtex, orderByComparator);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBystatusofNavtex_First(
		String statusofNavtex,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBystatusofNavtex_First(
			statusofNavtex, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBystatusofNavtex_Last(
			String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBystatusofNavtex_Last(
			statusofNavtex, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBystatusofNavtex_Last(
		String statusofNavtex,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBystatusofNavtex_Last(
			statusofNavtex, orderByComparator);
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where statusofNavtex = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param statusofNavtex the statusof navtex
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex[] findBystatusofNavtex_PrevAndNext(
			long indiaWinsNavtexId, String statusofNavtex,
			OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBystatusofNavtex_PrevAndNext(
			indiaWinsNavtexId, statusofNavtex, orderByComparator);
	}

	/**
	 * Removes all the india wins navtexes where statusofNavtex = &#63; from the database.
	 *
	 * @param statusofNavtex the statusof navtex
	 */
	public static void removeBystatusofNavtex(String statusofNavtex) {
		getPersistence().removeBystatusofNavtex(statusofNavtex);
	}

	/**
	 * Returns the number of india wins navtexes where statusofNavtex = &#63;.
	 *
	 * @param statusofNavtex the statusof navtex
	 * @return the number of matching india wins navtexes
	 */
	public static int countBystatusofNavtex(String statusofNavtex) {
		return getPersistence().countBystatusofNavtex(statusofNavtex);
	}

	/**
	 * Returns all the india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtexes
	 */
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts) {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum(charts);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end) {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum(
			charts, start, end);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum(
			charts, start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavtex> findBygetIndiaWinNavtexData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum(
			charts, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_First(
			String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the first india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_First(
		String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavtexData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetIndiaWinNavtexData_byChartNum_Last(
			String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetIndiaWinNavtexData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetIndiaWinNavtexData_byChartNum_Last(
		String charts, OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().fetchBygetIndiaWinNavtexData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the india wins navtexes before and after the current india wins navtex in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavtexId the primary key of the current india wins navtex
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex[]
			findBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
				long indiaWinsNavtexId, String charts,
				OrderByComparator<IndiaWinsNavtex> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().
			findBygetIndiaWinNavtexData_byChartNum_PrevAndNext(
				indiaWinsNavtexId, charts, orderByComparator);
	}

	/**
	 * Removes all the india wins navtexes where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public static void removeBygetIndiaWinNavtexData_byChartNum(String charts) {
		getPersistence().removeBygetIndiaWinNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	public static int countBygetIndiaWinNavtexData_byChartNum(String charts) {
		return getPersistence().countBygetIndiaWinNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetNavtexData_byChartNum(String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetNavtexData_byChartNum(
		String charts) {

		return getPersistence().fetchBygetNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetNavtexData_byChartNum(
		String charts, boolean useFinderCache) {

		return getPersistence().fetchBygetNavtexData_byChartNum(
			charts, useFinderCache);
	}

	/**
	 * Removes the india wins navtex where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navtex that was removed
	 */
	public static IndiaWinsNavtex removeBygetNavtexData_byChartNum(
			String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().removeBygetNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navtexes
	 */
	public static int countBygetNavtexData_byChartNum(String charts) {
		return getPersistence().countBygetNavtexData_byChartNum(charts);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex findBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId) {

		return getPersistence().fetchBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex, or <code>null</code> if a matching india wins navtex could not be found
	 */
	public static IndiaWinsNavtex fetchBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId, boolean useFinderCache) {

		return getPersistence().fetchBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId, useFinderCache);
	}

	/**
	 * Removes the india wins navtex where charts = &#63; and indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex that was removed
	 */
	public static IndiaWinsNavtex removeBygetNavtexData_byChartNumAndId(
			String charts, long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().removeBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);
	}

	/**
	 * Returns the number of india wins navtexes where charts = &#63; and indiaWinsNavtexId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtexes
	 */
	public static int countBygetNavtexData_byChartNumAndId(
		String charts, long indiaWinsNavtexId) {

		return getPersistence().countBygetNavtexData_byChartNumAndId(
			charts, indiaWinsNavtexId);
	}

	/**
	 * Caches the india wins navtex in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 */
	public static void cacheResult(IndiaWinsNavtex indiaWinsNavtex) {
		getPersistence().cacheResult(indiaWinsNavtex);
	}

	/**
	 * Caches the india wins navtexes in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexes the india wins navtexes
	 */
	public static void cacheResult(List<IndiaWinsNavtex> indiaWinsNavtexes) {
		getPersistence().cacheResult(indiaWinsNavtexes);
	}

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	public static IndiaWinsNavtex create(long indiaWinsNavtexId) {
		return getPersistence().create(indiaWinsNavtexId);
	}

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex remove(long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().remove(indiaWinsNavtexId);
	}

	public static IndiaWinsNavtex updateImpl(IndiaWinsNavtex indiaWinsNavtex) {
		return getPersistence().updateImpl(indiaWinsNavtex);
	}

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex findByPrimaryKey(long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getPersistence().findByPrimaryKey(indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex, or <code>null</code> if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex fetchByPrimaryKey(long indiaWinsNavtexId) {
		return getPersistence().fetchByPrimaryKey(indiaWinsNavtexId);
	}

	/**
	 * Returns all the india wins navtexes.
	 *
	 * @return the india wins navtexes
	 */
	public static List<IndiaWinsNavtex> findAll() {
		return getPersistence().findAll();
	}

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
	public static List<IndiaWinsNavtex> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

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
	public static List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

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
	public static List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the india wins navtexes from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiaWinsNavtexPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(IndiaWinsNavtexPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile IndiaWinsNavtexPersistence _persistence;

}