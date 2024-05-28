/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchINTMChartsException;
import com.nho.service.model.INTMCharts;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the intm charts service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see INTMChartsUtil
 * @generated
 */
@ProviderType
public interface INTMChartsPersistence extends BasePersistence<INTMCharts> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link INTMChartsUtil} to access the intm charts persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the matching intm chartses
	 */
	public java.util.List<INTMCharts> findBynoticeId(long noticeId);

	/**
	 * Returns a range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end);

	/**
	 * Returns an ordered range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns an ordered range of all the intm chartses where noticeId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param noticeId the notice ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findBynoticeId(
		long noticeId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public INTMCharts findBynoticeId_First(
			long noticeId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Returns the first intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public INTMCharts fetchBynoticeId_First(
		long noticeId,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public INTMCharts findBynoticeId_Last(
			long noticeId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Returns the last intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public INTMCharts fetchBynoticeId_Last(
		long noticeId,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns the intm chartses before and after the current intm charts in the ordered set where noticeId = &#63;.
	 *
	 * @param intmChartsId the primary key of the current intm charts
	 * @param noticeId the notice ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public INTMCharts[] findBynoticeId_PrevAndNext(
			long intmChartsId, long noticeId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Removes all the intm chartses where noticeId = &#63; from the database.
	 *
	 * @param noticeId the notice ID
	 */
	public void removeBynoticeId(long noticeId);

	/**
	 * Returns the number of intm chartses where noticeId = &#63;.
	 *
	 * @param noticeId the notice ID
	 * @return the number of matching intm chartses
	 */
	public int countBynoticeId(long noticeId);

	/**
	 * Returns all the intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the matching intm chartses
	 */
	public java.util.List<INTMCharts> findByintmChartIntId(long intmChartIntId);

	/**
	 * Returns a range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end);

	/**
	 * Returns an ordered range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns an ordered range of all the intm chartses where intmChartIntId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm chartses
	 */
	public java.util.List<INTMCharts> findByintmChartIntId(
		long intmChartIntId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public INTMCharts findByintmChartIntId_First(
			long intmChartIntId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Returns the first intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public INTMCharts fetchByintmChartIntId_First(
		long intmChartIntId,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts
	 * @throws NoSuchINTMChartsException if a matching intm charts could not be found
	 */
	public INTMCharts findByintmChartIntId_Last(
			long intmChartIntId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Returns the last intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm charts, or <code>null</code> if a matching intm charts could not be found
	 */
	public INTMCharts fetchByintmChartIntId_Last(
		long intmChartIntId,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns the intm chartses before and after the current intm charts in the ordered set where intmChartIntId = &#63;.
	 *
	 * @param intmChartsId the primary key of the current intm charts
	 * @param intmChartIntId the intm chart int ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public INTMCharts[] findByintmChartIntId_PrevAndNext(
			long intmChartsId, long intmChartIntId,
			com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
				orderByComparator)
		throws NoSuchINTMChartsException;

	/**
	 * Removes all the intm chartses where intmChartIntId = &#63; from the database.
	 *
	 * @param intmChartIntId the intm chart int ID
	 */
	public void removeByintmChartIntId(long intmChartIntId);

	/**
	 * Returns the number of intm chartses where intmChartIntId = &#63;.
	 *
	 * @param intmChartIntId the intm chart int ID
	 * @return the number of matching intm chartses
	 */
	public int countByintmChartIntId(long intmChartIntId);

	/**
	 * Caches the intm charts in the entity cache if it is enabled.
	 *
	 * @param intmCharts the intm charts
	 */
	public void cacheResult(INTMCharts intmCharts);

	/**
	 * Caches the intm chartses in the entity cache if it is enabled.
	 *
	 * @param intmChartses the intm chartses
	 */
	public void cacheResult(java.util.List<INTMCharts> intmChartses);

	/**
	 * Creates a new intm charts with the primary key. Does not add the intm charts to the database.
	 *
	 * @param intmChartsId the primary key for the new intm charts
	 * @return the new intm charts
	 */
	public INTMCharts create(long intmChartsId);

	/**
	 * Removes the intm charts with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts that was removed
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public INTMCharts remove(long intmChartsId)
		throws NoSuchINTMChartsException;

	public INTMCharts updateImpl(INTMCharts intmCharts);

	/**
	 * Returns the intm charts with the primary key or throws a <code>NoSuchINTMChartsException</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts
	 * @throws NoSuchINTMChartsException if a intm charts with the primary key could not be found
	 */
	public INTMCharts findByPrimaryKey(long intmChartsId)
		throws NoSuchINTMChartsException;

	/**
	 * Returns the intm charts with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts, or <code>null</code> if a intm charts with the primary key could not be found
	 */
	public INTMCharts fetchByPrimaryKey(long intmChartsId);

	/**
	 * Returns all the intm chartses.
	 *
	 * @return the intm chartses
	 */
	public java.util.List<INTMCharts> findAll();

	/**
	 * Returns a range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of intm chartses
	 */
	public java.util.List<INTMCharts> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm chartses
	 */
	public java.util.List<INTMCharts> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator);

	/**
	 * Returns an ordered range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm chartses
	 */
	public java.util.List<INTMCharts> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<INTMCharts>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the intm chartses from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of intm chartses.
	 *
	 * @return the number of intm chartses
	 */
	public int countAll();

}