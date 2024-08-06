/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.OcEnc;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the oc enc service. This utility wraps <code>com.nho.service.service.persistence.impl.OcEncPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcEncPersistence
 * @generated
 */
public class OcEncUtil {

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
	public static void clearCache(OcEnc ocEnc) {
		getPersistence().clearCache(ocEnc);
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
	public static Map<Serializable, OcEnc> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<OcEnc> findWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<OcEnc> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<OcEnc> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static OcEnc update(OcEnc ocEnc) {
		return getPersistence().update(ocEnc);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static OcEnc update(OcEnc ocEnc, ServiceContext serviceContext) {
		return getPersistence().update(ocEnc, serviceContext);
	}

	/**
	 * Returns all the oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc encs
	 */
	public static List<OcEnc> findBygetOcEncData_byStatus(String status) {
		return getPersistence().findBygetOcEncData_byStatus(status);
	}

	/**
	 * Returns a range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetOcEncData_byStatus(status, start, end);
	}

	/**
	 * Returns an ordered range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().findBygetOcEncData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the oc encs where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		OrderByComparator<OcEnc> orderByComparator, boolean useFinderCache) {

		return getPersistence().findBygetOcEncData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEncData_byStatus_First(
			String status, OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEncData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byStatus_First(
		String status, OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().fetchBygetOcEncData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEncData_byStatus_Last(
			String status, OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEncData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byStatus_Last(
		String status, OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().fetchBygetOcEncData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where status = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public static OcEnc[] findBygetOcEncData_byStatus_PrevAndNext(
			long ocEncId, String status,
			OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEncData_byStatus_PrevAndNext(
			ocEncId, status, orderByComparator);
	}

	/**
	 * Removes all the oc encs where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetOcEncData_byStatus(String status) {
		getPersistence().removeBygetOcEncData_byStatus(status);
	}

	/**
	 * Returns the number of oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc encs
	 */
	public static int countBygetOcEncData_byStatus(String status) {
		return getPersistence().countBygetOcEncData_byStatus(status);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEncData_byChartNum(String chartNum)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEncData_byChartNum(chartNum);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byChartNum(String chartNum) {
		return getPersistence().fetchBygetOcEncData_byChartNum(chartNum);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byChartNum(
		String chartNum, boolean useFinderCache) {

		return getPersistence().fetchBygetOcEncData_byChartNum(
			chartNum, useFinderCache);
	}

	/**
	 * Removes the oc enc where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the oc enc that was removed
	 */
	public static OcEnc removeBygetOcEncData_byChartNum(String chartNum)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().removeBygetOcEncData_byChartNum(chartNum);
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	public static int countBygetOcEncData_byChartNum(String chartNum) {
		return getPersistence().countBygetOcEncData_byChartNum(chartNum);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEncData_byChartNumAndId(
			chartNum, ocEncId);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId) {

		return getPersistence().fetchBygetOcEncData_byChartNumAndId(
			chartNum, ocEncId);
	}

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId, boolean useFinderCache) {

		return getPersistence().fetchBygetOcEncData_byChartNumAndId(
			chartNum, ocEncId, useFinderCache);
	}

	/**
	 * Removes the oc enc where chartNum = &#63; and ocEncId = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the oc enc that was removed
	 */
	public static OcEnc removeBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().removeBygetOcEncData_byChartNumAndId(
			chartNum, ocEncId);
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63; and ocEncId = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the number of matching oc encs
	 */
	public static int countBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId) {

		return getPersistence().countBygetOcEncData_byChartNumAndId(
			chartNum, ocEncId);
	}

	/**
	 * Returns all the oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc encs
	 */
	public static List<OcEnc> findBygetOcEnc_byChartNum(String chartNum) {
		return getPersistence().findBygetOcEnc_byChartNum(chartNum);
	}

	/**
	 * Returns a range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end) {

		return getPersistence().findBygetOcEnc_byChartNum(chartNum, start, end);
	}

	/**
	 * Returns an ordered range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().findBygetOcEnc_byChartNum(
			chartNum, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the oc encs where chartNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param chartNum the chart num
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc encs
	 */
	public static List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		OrderByComparator<OcEnc> orderByComparator, boolean useFinderCache) {

		return getPersistence().findBygetOcEnc_byChartNum(
			chartNum, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEnc_byChartNum_First(
			String chartNum, OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEnc_byChartNum_First(
			chartNum, orderByComparator);
	}

	/**
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEnc_byChartNum_First(
		String chartNum, OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().fetchBygetOcEnc_byChartNum_First(
			chartNum, orderByComparator);
	}

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public static OcEnc findBygetOcEnc_byChartNum_Last(
			String chartNum, OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEnc_byChartNum_Last(
			chartNum, orderByComparator);
	}

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public static OcEnc fetchBygetOcEnc_byChartNum_Last(
		String chartNum, OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().fetchBygetOcEnc_byChartNum_Last(
			chartNum, orderByComparator);
	}

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public static OcEnc[] findBygetOcEnc_byChartNum_PrevAndNext(
			long ocEncId, String chartNum,
			OrderByComparator<OcEnc> orderByComparator)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findBygetOcEnc_byChartNum_PrevAndNext(
			ocEncId, chartNum, orderByComparator);
	}

	/**
	 * Removes all the oc encs where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 */
	public static void removeBygetOcEnc_byChartNum(String chartNum) {
		getPersistence().removeBygetOcEnc_byChartNum(chartNum);
	}

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	public static int countBygetOcEnc_byChartNum(String chartNum) {
		return getPersistence().countBygetOcEnc_byChartNum(chartNum);
	}

	/**
	 * Caches the oc enc in the entity cache if it is enabled.
	 *
	 * @param ocEnc the oc enc
	 */
	public static void cacheResult(OcEnc ocEnc) {
		getPersistence().cacheResult(ocEnc);
	}

	/**
	 * Caches the oc encs in the entity cache if it is enabled.
	 *
	 * @param ocEncs the oc encs
	 */
	public static void cacheResult(List<OcEnc> ocEncs) {
		getPersistence().cacheResult(ocEncs);
	}

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	public static OcEnc create(long ocEncId) {
		return getPersistence().create(ocEncId);
	}

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public static OcEnc remove(long ocEncId)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().remove(ocEncId);
	}

	public static OcEnc updateImpl(OcEnc ocEnc) {
		return getPersistence().updateImpl(ocEnc);
	}

	/**
	 * Returns the oc enc with the primary key or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public static OcEnc findByPrimaryKey(long ocEncId)
		throws com.nho.service.exception.NoSuchOcEncException {

		return getPersistence().findByPrimaryKey(ocEncId);
	}

	/**
	 * Returns the oc enc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc, or <code>null</code> if a oc enc with the primary key could not be found
	 */
	public static OcEnc fetchByPrimaryKey(long ocEncId) {
		return getPersistence().fetchByPrimaryKey(ocEncId);
	}

	/**
	 * Returns all the oc encs.
	 *
	 * @return the oc encs
	 */
	public static List<OcEnc> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of oc encs
	 */
	public static List<OcEnc> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc encs
	 */
	public static List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc encs
	 */
	public static List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the oc encs from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static OcEncPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(OcEncPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile OcEncPersistence _persistence;

}