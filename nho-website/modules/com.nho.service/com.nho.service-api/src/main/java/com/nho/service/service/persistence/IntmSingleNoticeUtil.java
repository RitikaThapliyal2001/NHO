/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IntmSingleNotice;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the intm single notice service. This utility wraps <code>com.nho.service.service.persistence.impl.IntmSingleNoticePersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNoticePersistence
 * @generated
 */
public class IntmSingleNoticeUtil {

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
	public static void clearCache(IntmSingleNotice intmSingleNotice) {
		getPersistence().clearCache(intmSingleNotice);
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
	public static Map<Serializable, IntmSingleNotice> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IntmSingleNotice> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IntmSingleNotice> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IntmSingleNotice> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IntmSingleNotice update(IntmSingleNotice intmSingleNotice) {
		return getPersistence().update(intmSingleNotice);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IntmSingleNotice update(
		IntmSingleNotice intmSingleNotice, ServiceContext serviceContext) {

		return getPersistence().update(intmSingleNotice, serviceContext);
	}

	/**
	 * Returns all the intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status) {

		return getPersistence().findBygetIntSingleNoticeData_byStatus(status);
	}

	/**
	 * Returns a range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end) {

		return getPersistence().findBygetIntSingleNoticeData_byStatus(
			status, start, end);
	}

	/**
	 * Returns an ordered range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().findBygetIntSingleNoticeData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIntSingleNoticeData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice findBygetIntSingleNoticeData_byStatus_First(
			String status,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findBygetIntSingleNoticeData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_First(
		String status, OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().fetchBygetIntSingleNoticeData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice findBygetIntSingleNoticeData_byStatus_Last(
			String status,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findBygetIntSingleNoticeData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_Last(
		String status, OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().fetchBygetIntSingleNoticeData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where status = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice[]
			findBygetIntSingleNoticeData_byStatus_PrevAndNext(
				long intmSingleNoticeId, String status,
				OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().
			findBygetIntSingleNoticeData_byStatus_PrevAndNext(
				intmSingleNoticeId, status, orderByComparator);
	}

	/**
	 * Removes all the intm single notices where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetIntSingleNoticeData_byStatus(String status) {
		getPersistence().removeBygetIntSingleNoticeData_byStatus(status);
	}

	/**
	 * Returns the number of intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm single notices
	 */
	public static int countBygetIntSingleNoticeData_byStatus(String status) {
		return getPersistence().countBygetIntSingleNoticeData_byStatus(status);
	}

	/**
	 * Returns all the intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum) {

		return getPersistence().findBygetIntmData_byChartNum(noticeNum);
	}

	/**
	 * Returns a range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end) {

		return getPersistence().findBygetIntmData_byChartNum(
			noticeNum, start, end);
	}

	/**
	 * Returns an ordered range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().findBygetIntmData_byChartNum(
			noticeNum, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm single notices
	 */
	public static List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetIntmData_byChartNum(
			noticeNum, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice findBygetIntmData_byChartNum_First(
			String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findBygetIntmData_byChartNum_First(
			noticeNum, orderByComparator);
	}

	/**
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice fetchBygetIntmData_byChartNum_First(
		String noticeNum,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().fetchBygetIntmData_byChartNum_First(
			noticeNum, orderByComparator);
	}

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice findBygetIntmData_byChartNum_Last(
			String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findBygetIntmData_byChartNum_Last(
			noticeNum, orderByComparator);
	}

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public static IntmSingleNotice fetchBygetIntmData_byChartNum_Last(
		String noticeNum,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().fetchBygetIntmData_byChartNum_Last(
			noticeNum, orderByComparator);
	}

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice[] findBygetIntmData_byChartNum_PrevAndNext(
			long intmSingleNoticeId, String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findBygetIntmData_byChartNum_PrevAndNext(
			intmSingleNoticeId, noticeNum, orderByComparator);
	}

	/**
	 * Removes all the intm single notices where noticeNum = &#63; from the database.
	 *
	 * @param noticeNum the notice num
	 */
	public static void removeBygetIntmData_byChartNum(String noticeNum) {
		getPersistence().removeBygetIntmData_byChartNum(noticeNum);
	}

	/**
	 * Returns the number of intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the number of matching intm single notices
	 */
	public static int countBygetIntmData_byChartNum(String noticeNum) {
		return getPersistence().countBygetIntmData_byChartNum(noticeNum);
	}

	/**
	 * Caches the intm single notice in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotice the intm single notice
	 */
	public static void cacheResult(IntmSingleNotice intmSingleNotice) {
		getPersistence().cacheResult(intmSingleNotice);
	}

	/**
	 * Caches the intm single notices in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotices the intm single notices
	 */
	public static void cacheResult(List<IntmSingleNotice> intmSingleNotices) {
		getPersistence().cacheResult(intmSingleNotices);
	}

	/**
	 * Creates a new intm single notice with the primary key. Does not add the intm single notice to the database.
	 *
	 * @param intmSingleNoticeId the primary key for the new intm single notice
	 * @return the new intm single notice
	 */
	public static IntmSingleNotice create(long intmSingleNoticeId) {
		return getPersistence().create(intmSingleNoticeId);
	}

	/**
	 * Removes the intm single notice with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice that was removed
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice remove(long intmSingleNoticeId)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().remove(intmSingleNoticeId);
	}

	public static IntmSingleNotice updateImpl(
		IntmSingleNotice intmSingleNotice) {

		return getPersistence().updateImpl(intmSingleNotice);
	}

	/**
	 * Returns the intm single notice with the primary key or throws a <code>NoSuchIntmSingleNoticeException</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice findByPrimaryKey(long intmSingleNoticeId)
		throws com.nho.service.exception.NoSuchIntmSingleNoticeException {

		return getPersistence().findByPrimaryKey(intmSingleNoticeId);
	}

	/**
	 * Returns the intm single notice with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice, or <code>null</code> if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice fetchByPrimaryKey(long intmSingleNoticeId) {
		return getPersistence().fetchByPrimaryKey(intmSingleNoticeId);
	}

	/**
	 * Returns all the intm single notices.
	 *
	 * @return the intm single notices
	 */
	public static List<IntmSingleNotice> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of intm single notices
	 */
	public static List<IntmSingleNotice> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm single notices
	 */
	public static List<IntmSingleNotice> findAll(
		int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm single notices
	 */
	public static List<IntmSingleNotice> findAll(
		int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the intm single notices from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of intm single notices.
	 *
	 * @return the number of intm single notices
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IntmSingleNoticePersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(IntmSingleNoticePersistence persistence) {
		_persistence = persistence;
	}

	private static volatile IntmSingleNoticePersistence _persistence;

}