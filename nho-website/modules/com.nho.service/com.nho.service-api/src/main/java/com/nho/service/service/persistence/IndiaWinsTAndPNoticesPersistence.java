/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException;
import com.nho.service.model.IndiaWinsTAndPNotices;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the india wins t and p notices service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticesUtil
 * @generated
 */
@ProviderType
public interface IndiaWinsTAndPNoticesPersistence
	extends BasePersistence<IndiaWinsTAndPNotices> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiaWinsTAndPNoticesUtil} to access the india wins t and p notices persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins t and p noticeses
	 */
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byStatus(String status);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byStatus(String status, int start, int end);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the first india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the last india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byStatus_PrevAndNext(
				long indiaWinsTAndPNoticesId, String status,
				com.liferay.portal.kernel.util.OrderByComparator
					<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Removes all the india wins t and p noticeses where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetTandPNoticeData_byStatus(String status);

	/**
	 * Returns the number of india wins t and p noticeses where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins t and p noticeses
	 */
	public int countBygetTandPNoticeData_byStatus(String status);

	/**
	 * Returns all the india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the matching india wins t and p noticeses
	 */
	public java.util.List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice);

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
	public java.util.List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end);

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
	public java.util.List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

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
	public java.util.List<IndiaWinsTAndPNotices> findBystatusOfTAndPNotice(
		String statusOfTAndPNotice, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBystatusOfTAndPNotice_First(
			String statusOfTAndPNotice,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the first india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_First(
		String statusOfTAndPNotice,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBystatusOfTAndPNotice_Last(
			String statusOfTAndPNotice,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the last india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBystatusOfTAndPNotice_Last(
		String statusOfTAndPNotice,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where statusOfTAndPNotice = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices[] findBystatusOfTAndPNotice_PrevAndNext(
			long indiaWinsTAndPNoticesId, String statusOfTAndPNotice,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Removes all the india wins t and p noticeses where statusOfTAndPNotice = &#63; from the database.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 */
	public void removeBystatusOfTAndPNotice(String statusOfTAndPNotice);

	/**
	 * Returns the number of india wins t and p noticeses where statusOfTAndPNotice = &#63;.
	 *
	 * @param statusOfTAndPNotice the status of t and p notice
	 * @return the number of matching india wins t and p noticeses
	 */
	public int countBystatusOfTAndPNotice(String statusOfTAndPNotice);

	/**
	 * Returns all the india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p noticeses
	 */
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(String charts);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(String charts, int start, int end);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator);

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
	public java.util.List<IndiaWinsTAndPNotices>
		findBygetTandPNoticeData_byChartNum(
			String charts, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byChartNum_First(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the first india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byChartNum_First(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPNoticeData_byChartNum_Last(
			String charts,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the last india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPNoticeData_byChartNum_Last(
		String charts,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

	/**
	 * Returns the india wins t and p noticeses before and after the current india wins t and p notices in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the current india wins t and p notices
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices[]
			findBygetTandPNoticeData_byChartNum_PrevAndNext(
				long indiaWinsTAndPNoticesId, String charts,
				com.liferay.portal.kernel.util.OrderByComparator
					<IndiaWinsTAndPNotices> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Removes all the india wins t and p noticeses where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	public void removeBygetTandPNoticeData_byChartNum(String charts);

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	public int countBygetTandPNoticeData_byChartNum(String charts);

	/**
	 * Returns the india wins t and p notices where charts = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPData_byChartNum(String charts)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(String charts);

	/**
	 * Returns the india wins t and p notices where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNum(
		String charts, boolean useFinderCache);

	/**
	 * Removes the india wins t and p notices where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins t and p notices that was removed
	 */
	public IndiaWinsTAndPNotices removeBygetTandPData_byChartNum(String charts)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins t and p noticeses
	 */
	public int countBygetTandPData_byChartNum(String charts);

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices findBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId);

	/**
	 * Returns the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins t and p notices, or <code>null</code> if a matching india wins t and p notices could not be found
	 */
	public IndiaWinsTAndPNotices fetchBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId, boolean useFinderCache);

	/**
	 * Removes the india wins t and p notices where charts = &#63; and indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the india wins t and p notices that was removed
	 */
	public IndiaWinsTAndPNotices removeBygetTandPData_byChartNumAndId(
			String charts, long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the number of india wins t and p noticeses where charts = &#63; and indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p noticeses
	 */
	public int countBygetTandPData_byChartNumAndId(
		String charts, long indiaWinsTAndPNoticesId);

	/**
	 * Caches the india wins t and p notices in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 */
	public void cacheResult(IndiaWinsTAndPNotices indiaWinsTAndPNotices);

	/**
	 * Caches the india wins t and p noticeses in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeses the india wins t and p noticeses
	 */
	public void cacheResult(
		java.util.List<IndiaWinsTAndPNotices> indiaWinsTAndPNoticeses);

	/**
	 * Creates a new india wins t and p notices with the primary key. Does not add the india wins t and p notices to the database.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key for the new india wins t and p notices
	 * @return the new india wins t and p notices
	 */
	public IndiaWinsTAndPNotices create(long indiaWinsTAndPNoticesId);

	/**
	 * Removes the india wins t and p notices with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices remove(long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException;

	public IndiaWinsTAndPNotices updateImpl(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices);

	/**
	 * Returns the india wins t and p notices with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticesException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws NoSuchIndiaWinsTAndPNoticesException if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices findByPrimaryKey(long indiaWinsTAndPNoticesId)
		throws NoSuchIndiaWinsTAndPNoticesException;

	/**
	 * Returns the india wins t and p notices with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices, or <code>null</code> if a india wins t and p notices with the primary key could not be found
	 */
	public IndiaWinsTAndPNotices fetchByPrimaryKey(
		long indiaWinsTAndPNoticesId);

	/**
	 * Returns all the india wins t and p noticeses.
	 *
	 * @return the india wins t and p noticeses
	 */
	public java.util.List<IndiaWinsTAndPNotices> findAll();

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
	public java.util.List<IndiaWinsTAndPNotices> findAll(int start, int end);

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
	public java.util.List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator);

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
	public java.util.List<IndiaWinsTAndPNotices> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsTAndPNotices>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the india wins t and p noticeses from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of india wins t and p noticeses.
	 *
	 * @return the number of india wins t and p noticeses
	 */
	public int countAll();

}