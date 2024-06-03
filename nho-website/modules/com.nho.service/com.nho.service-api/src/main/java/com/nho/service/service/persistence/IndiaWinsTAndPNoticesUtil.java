/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsTAndPNotices;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the india wins t and p notices service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiaWinsTAndPNoticesPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticesPersistence
 * @generated
 */
public class IndiaWinsTAndPNoticesUtil {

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
	public static void clearCache(IndiaWinsTAndPNotices indiaWinsTAndPNotices) {
		getPersistence().clearCache(indiaWinsTAndPNotices);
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
	public static Map<Serializable, IndiaWinsTAndPNotices> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiaWinsTAndPNotices> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiaWinsTAndPNotices> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiaWinsTAndPNotices> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiaWinsTAndPNotices update(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return getPersistence().update(indiaWinsTAndPNotices);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiaWinsTAndPNotices update(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices,
		ServiceContext serviceContext) {

		return getPersistence().update(indiaWinsTAndPNotices, serviceContext);
	}

	/**
	 * Returns all the india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status) {

		return getPersistence().findBygetTandPNoticeData_byStatus(status);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetTandPNoticeData_byStatus(
			status, start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().findBygetTandPNoticeData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBygetTandPNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetTandPNoticeData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_First(
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices
		fetchBygetTandPNoticeData_byStatus_First(
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBygetTandPNoticeData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_Last(
			String status,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byStatus_Last(
		String status,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBygetTandPNoticeData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byStatus_PrevAndNext(
				long indiaWinsTAndPNoticesId, String status,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byStatus_PrevAndNext(
			indiaWinsTAndPNoticesId, status, orderByComparator);
	}

	/**
	 * Removes all the india wins t and p noticeses where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetTandPNoticeData_byStatus(String status) {
		getPersistence().removeBygetTandPNoticeData_byStatus(status);
	}

	/**
	 * Returns the number of india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins t and p noticeses
	 */
	public static int countBygetTandPNoticeData_byStatus(String status) {
		return getPersistence().countBygetTandPNoticeData_byStatus(status);
	}

	/**
	 * Returns all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice) {

		return getPersistence().findBystatusOfTAndPNotice(statusOfTAndPNotice);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end) {

		return getPersistence().findBystatusOfTAndPNotice(
			statusOfTAndPNotice, start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().findBystatusOfTAndPNotice(
			statusOfTAndPNotice, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBystatusOfTAndPNotice(
			statusOfTAndPNotice, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBystatusOfTAndPNotice_First(
			String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBystatusOfTAndPNotice_First(
			statusOfTAndPNotice, orderByComparator);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_First(
		String statusOfTAndPNotice,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBystatusOfTAndPNotice_First(
			statusOfTAndPNotice, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBystatusOfTAndPNotice_Last(
			String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBystatusOfTAndPNotice_Last(
			statusOfTAndPNotice, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_Last(
		String statusOfTAndPNotice,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBystatusOfTAndPNotice_Last(
			statusOfTAndPNotice, orderByComparator);
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices[] findBystatusOfTAndPNotice_PrevAndNext(
			long indiaWinsTAndPNoticesId, String statusOfTAndPNotice,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBystatusOfTAndPNotice_PrevAndNext(
			indiaWinsTAndPNoticesId, statusOfTAndPNotice, orderByComparator);
	}

	/**
	 * Removes all the india wins t and p noticeses where statusOfTAndPNotice = &#63; from the database.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 */
	public static void removeBystatusOfTAndPNotice(String statusOfTAndPNotice) {
		getPersistence().removeBystatusOfTAndPNotice(statusOfTAndPNotice);
	}

	/**
	 * Returns the number of india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the number of matching india wins t and p noticeses
	 */
	public static int countBystatusOfTAndPNotice(String statusOfTAndPNotice) {
		return getPersistence().countBystatusOfTAndPNotice(statusOfTAndPNotice);
	}

	/**
	 * Returns all the india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(String charts) {

		return getPersistence().findBygetTandPNoticeData_byChartNum(charts);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(String charts, int start, int end) {

		return getPersistence().findBygetTandPNoticeData_byChartNum(
			charts, start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(
			String charts, int start, int end,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().findBygetTandPNoticeData_byChartNum(
			charts, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(
			String charts, int start, int end,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
			boolean useFinderCache) {

		return getPersistence().findBygetTandPNoticeData_byChartNum(
			charts, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices
			findBygetTandPNoticeData_byChartNum_First(
				String charts,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices
		fetchBygetTandPNoticeData_byChartNum_First(
			String charts,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBygetTandPNoticeData_byChartNum_First(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices
			findBygetTandPNoticeData_byChartNum_Last(
				String charts,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices
		fetchBygetTandPNoticeData_byChartNum_Last(
			String charts,
			OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().fetchBygetTandPNoticeData_byChartNum_Last(
			charts, orderByComparator);
	}

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byChartNum_PrevAndNext(
				long indiaWinsTAndPNoticesId, String charts,
				OrderByComparator<IndiaWinsTAndPNotices> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPNoticeData_byChartNum_PrevAndNext(
			indiaWinsTAndPNoticesId, charts, orderByComparator);
	}

	/**
	 * Removes all the india wins t and p noticeses where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public static void removeBygetTandPNoticeData_byChartNum(String charts) {
		getPersistence().removeBygetTandPNoticeData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	public static int countBygetTandPNoticeData_byChartNum(String charts) {
		return getPersistence().countBygetTandPNoticeData_byChartNum(charts);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBygetTandPData_byChartNum(
			String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPData_byChartNum(charts);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(
		String charts) {

		return getPersistence().fetchBygetTandPData_byChartNum(charts);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(
		String charts, boolean useFinderCache) {

		return getPersistence().fetchBygetTandPData_byChartNum(
			charts, useFinderCache);
	}

	/**
	 * Removes the india wins t and p notices where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins t and p notices that was removed
	 */
	public static IndiaWinsTAndPNotices removeBygetTandPData_byChartNum(
			String charts)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().removeBygetTandPData_byChartNum(charts);
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	public static int countBygetTandPData_byChartNum(String charts) {
		return getPersistence().countBygetTandPData_byChartNum(charts);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices findBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId) {

		return getPersistence().fetchBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public static IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId, boolean useFinderCache) {

		return getPersistence().fetchBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId, useFinderCache);
	}

	/**
	 * Removes the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the india wins t and p notices that was removed
	 */
	public static IndiaWinsTAndPNotices removeBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().removeBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63; and indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p noticeses
	 */
	public static int countBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId) {

		return getPersistence().countBygetTandPData_byChartNumAndId(
			charts, indiaWinsTAndPNoticesId);
	}

	/**
	 * Caches the india wins t and p notices in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 */
	public static void cacheResult(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		getPersistence().cacheResult(indiaWinsTAndPNotices);
	}

	/**
	 * Caches the india wins t and p noticeses in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeses the india wins t and p noticeses
	 */
	public static void cacheResult(
		List<IndiaWinsTAndPNotices> indiaWinsTAndPNoticeses) {

		getPersistence().cacheResult(indiaWinsTAndPNoticeses);
	}

	/**
	 * Creates a new india wins t and p notices with the primary key. Does not add the india wins t and p notices to the database.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key for the new india wins t and p notices
	 * @return the new india wins t and p notices
	 */
	public static IndiaWinsTAndPNotices create(long indiaWinsTAndPNoticesId) {
		return getPersistence().create(indiaWinsTAndPNoticesId);
	}

	/**
	 * Removes the india wins t and p notices with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices remove(long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().remove(indiaWinsTAndPNoticesId);
	}

	public static IndiaWinsTAndPNotices updateImpl(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return getPersistence().updateImpl(indiaWinsTAndPNotices);
	}

	/**
	 * Returns the india wins t and p notices with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices findByPrimaryKey(
			long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getPersistence().findByPrimaryKey(indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the india wins t and p notices with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices, or <code>null</code> if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices fetchByPrimaryKey(
		long indiaWinsTAndPNoticesId) {

		return getPersistence().fetchByPrimaryKey(indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns all the india wins t and p noticeses.
	 *
	 * @return the india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins t and p noticeses
	 */
	public static List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNotices> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the india wins t and p noticeses from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of india wins t and p noticeses.
	 *
	 * @return the number of india wins t and p noticeses
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiaWinsTAndPNoticesPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		IndiaWinsTAndPNoticesPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile IndiaWinsTAndPNoticesPersistence _persistence;

}