/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchOcChartException;
import com.nho.service.model.OcChart;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the oc chart service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcChartUtil
 * @generated
 */
@ProviderType
public interface OcChartPersistence extends BasePersistence<OcChart> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link OcChartUtil} to access the oc chart persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc charts
	 */
	public java.util.List<OcChart> findBygetOcChartData_byStatus(String status);

	/**
	 * Returns a range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @return the range of matching oc charts
	 */
	public java.util.List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end);

	/**
	 * Returns an ordered range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching oc charts
	 */
	public java.util.List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator);

	/**
	 * Returns an ordered range of all the oc charts where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching oc charts
	 */
	public java.util.List<OcChart> findBygetOcChartData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	public OcChart findBygetOcChartData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcChart>
				orderByComparator)
		throws NoSuchOcChartException;

	/**
	 * Returns the first oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	public OcChart fetchBygetOcChartData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator);

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart
	 * @throws NoSuchOcChartException if a matching oc chart could not be found
	 */
	public OcChart findBygetOcChartData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcChart>
				orderByComparator)
		throws NoSuchOcChartException;

	/**
	 * Returns the last oc chart in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc chart, or <code>null</code> if a matching oc chart could not be found
	 */
	public OcChart fetchBygetOcChartData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator);

	/**
	 * Returns the oc charts before and after the current oc chart in the ordered set where status = &#63;.
	 *
	 * @param ocChartId the primary key of the current oc chart
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	public OcChart[] findBygetOcChartData_byStatus_PrevAndNext(
			long ocChartId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcChart>
				orderByComparator)
		throws NoSuchOcChartException;

	/**
	 * Removes all the oc charts where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetOcChartData_byStatus(String status);

	/**
	 * Returns the number of oc charts where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc charts
	 */
	public int countBygetOcChartData_byStatus(String status);

	/**
	 * Caches the oc chart in the entity cache if it is enabled.
	 *
	 * @param ocChart the oc chart
	 */
	public void cacheResult(OcChart ocChart);

	/**
	 * Caches the oc charts in the entity cache if it is enabled.
	 *
	 * @param ocCharts the oc charts
	 */
	public void cacheResult(java.util.List<OcChart> ocCharts);

	/**
	 * Creates a new oc chart with the primary key. Does not add the oc chart to the database.
	 *
	 * @param ocChartId the primary key for the new oc chart
	 * @return the new oc chart
	 */
	public OcChart create(long ocChartId);

	/**
	 * Removes the oc chart with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart that was removed
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	public OcChart remove(long ocChartId) throws NoSuchOcChartException;

	public OcChart updateImpl(OcChart ocChart);

	/**
	 * Returns the oc chart with the primary key or throws a <code>NoSuchOcChartException</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart
	 * @throws NoSuchOcChartException if a oc chart with the primary key could not be found
	 */
	public OcChart findByPrimaryKey(long ocChartId)
		throws NoSuchOcChartException;

	/**
	 * Returns the oc chart with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart, or <code>null</code> if a oc chart with the primary key could not be found
	 */
	public OcChart fetchByPrimaryKey(long ocChartId);

	/**
	 * Returns all the oc charts.
	 *
	 * @return the oc charts
	 */
	public java.util.List<OcChart> findAll();

	/**
	 * Returns a range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @return the range of oc charts
	 */
	public java.util.List<OcChart> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc charts
	 */
	public java.util.List<OcChart> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator);

	/**
	 * Returns an ordered range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc charts
	 */
	public java.util.List<OcChart> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcChart>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the oc charts from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of oc charts.
	 *
	 * @return the number of oc charts
	 */
	public int countAll();

}