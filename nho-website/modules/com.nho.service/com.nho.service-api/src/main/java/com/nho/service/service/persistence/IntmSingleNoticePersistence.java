/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIntmSingleNoticeException;
import com.nho.service.model.IntmSingleNotice;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the intm single notice service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNoticeUtil
 * @generated
 */
@ProviderType
public interface IntmSingleNoticePersistence
	extends BasePersistence<IntmSingleNotice> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IntmSingleNoticeUtil} to access the intm single notice persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm single notices
	 */
	public java.util.List<IntmSingleNotice>
		findBygetIntSingleNoticeData_byStatus(String status);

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
	public java.util.List<IntmSingleNotice>
		findBygetIntSingleNoticeData_byStatus(
			String status, int start, int end);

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
	public java.util.List<IntmSingleNotice>
		findBygetIntSingleNoticeData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator);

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
	public java.util.List<IntmSingleNotice>
		findBygetIntSingleNoticeData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public IntmSingleNotice findBygetIntSingleNoticeData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public IntmSingleNotice findBygetIntSingleNoticeData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where status = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public IntmSingleNotice[] findBygetIntSingleNoticeData_byStatus_PrevAndNext(
			long intmSingleNoticeId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Removes all the intm single notices where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetIntSingleNoticeData_byStatus(String status);

	/**
	 * Returns the number of intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm single notices
	 */
	public int countBygetIntSingleNoticeData_byStatus(String status);

	/**
	 * Returns all the intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the matching intm single notices
	 */
	public java.util.List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum);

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
	public java.util.List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end);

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
	public java.util.List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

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
	public java.util.List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public IntmSingleNotice findBygetIntmData_byChartNum_First(
			String noticeNum,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public IntmSingleNotice fetchBygetIntmData_byChartNum_First(
		String noticeNum,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	public IntmSingleNotice findBygetIntmData_byChartNum_Last(
			String noticeNum,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	public IntmSingleNotice fetchBygetIntmData_byChartNum_Last(
		String noticeNum,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public IntmSingleNotice[] findBygetIntmData_byChartNum_PrevAndNext(
			long intmSingleNoticeId, String noticeNum,
			com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
				orderByComparator)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Removes all the intm single notices where noticeNum = &#63; from the database.
	 *
	 * @param noticeNum the notice num
	 */
	public void removeBygetIntmData_byChartNum(String noticeNum);

	/**
	 * Returns the number of intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the number of matching intm single notices
	 */
	public int countBygetIntmData_byChartNum(String noticeNum);

	/**
	 * Caches the intm single notice in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotice the intm single notice
	 */
	public void cacheResult(IntmSingleNotice intmSingleNotice);

	/**
	 * Caches the intm single notices in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotices the intm single notices
	 */
	public void cacheResult(java.util.List<IntmSingleNotice> intmSingleNotices);

	/**
	 * Creates a new intm single notice with the primary key. Does not add the intm single notice to the database.
	 *
	 * @param intmSingleNoticeId the primary key for the new intm single notice
	 * @return the new intm single notice
	 */
	public IntmSingleNotice create(long intmSingleNoticeId);

	/**
	 * Removes the intm single notice with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice that was removed
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public IntmSingleNotice remove(long intmSingleNoticeId)
		throws NoSuchIntmSingleNoticeException;

	public IntmSingleNotice updateImpl(IntmSingleNotice intmSingleNotice);

	/**
	 * Returns the intm single notice with the primary key or throws a <code>NoSuchIntmSingleNoticeException</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	public IntmSingleNotice findByPrimaryKey(long intmSingleNoticeId)
		throws NoSuchIntmSingleNoticeException;

	/**
	 * Returns the intm single notice with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice, or <code>null</code> if a intm single notice with the primary key could not be found
	 */
	public IntmSingleNotice fetchByPrimaryKey(long intmSingleNoticeId);

	/**
	 * Returns all the intm single notices.
	 *
	 * @return the intm single notices
	 */
	public java.util.List<IntmSingleNotice> findAll();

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
	public java.util.List<IntmSingleNotice> findAll(int start, int end);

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
	public java.util.List<IntmSingleNotice> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator);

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
	public java.util.List<IntmSingleNotice> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IntmSingleNotice>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the intm single notices from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of intm single notices.
	 *
	 * @return the number of intm single notices
	 */
	public int countAll();

}