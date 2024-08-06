/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchOcEncException;
import com.nho.service.model.OcEnc;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the oc enc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcEncUtil
 * @generated
 */
@ProviderType
public interface OcEncPersistence extends BasePersistence<OcEnc> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link OcEncUtil} to access the oc enc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching oc encs
	 */
	public java.util.List<OcEnc> findBygetOcEncData_byStatus(String status);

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
	public java.util.List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end);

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
	public java.util.List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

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
	public java.util.List<OcEnc> findBygetOcEncData_byStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEncData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Returns the first oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEncData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Returns the last oc enc in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where status = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc[] findBygetOcEncData_byStatus_PrevAndNext(
			long ocEncId, String status,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Removes all the oc encs where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetOcEncData_byStatus(String status);

	/**
	 * Returns the number of oc encs where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching oc encs
	 */
	public int countBygetOcEncData_byStatus(String status);

	/**
	 * Returns the oc enc where chartNum = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEncData_byChartNum(String chartNum)
		throws NoSuchOcEncException;

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byChartNum(String chartNum);

	/**
	 * Returns the oc enc where chartNum = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byChartNum(
		String chartNum, boolean useFinderCache);

	/**
	 * Removes the oc enc where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @return the oc enc that was removed
	 */
	public OcEnc removeBygetOcEncData_byChartNum(String chartNum)
		throws NoSuchOcEncException;

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	public int countBygetOcEncData_byChartNum(String chartNum);

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws NoSuchOcEncException;

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId);

	/**
	 * Returns the oc enc where chartNum = &#63; and ocEncId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId, boolean useFinderCache);

	/**
	 * Removes the oc enc where chartNum = &#63; and ocEncId = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the oc enc that was removed
	 */
	public OcEnc removeBygetOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws NoSuchOcEncException;

	/**
	 * Returns the number of oc encs where chartNum = &#63; and ocEncId = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param ocEncId the oc enc ID
	 * @return the number of matching oc encs
	 */
	public int countBygetOcEncData_byChartNumAndId(
		String chartNum, long ocEncId);

	/**
	 * Returns all the oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the matching oc encs
	 */
	public java.util.List<OcEnc> findBygetOcEnc_byChartNum(String chartNum);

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
	public java.util.List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end);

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
	public java.util.List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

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
	public java.util.List<OcEnc> findBygetOcEnc_byChartNum(
		String chartNum, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEnc_byChartNum_First(
			String chartNum,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Returns the first oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEnc_byChartNum_First(
		String chartNum,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc
	 * @throws NoSuchOcEncException if a matching oc enc could not be found
	 */
	public OcEnc findBygetOcEnc_byChartNum_Last(
			String chartNum,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Returns the last oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching oc enc, or <code>null</code> if a matching oc enc could not be found
	 */
	public OcEnc fetchBygetOcEnc_byChartNum_Last(
		String chartNum,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

	/**
	 * Returns the oc encs before and after the current oc enc in the ordered set where chartNum = &#63;.
	 *
	 * @param ocEncId the primary key of the current oc enc
	 * @param chartNum the chart num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc[] findBygetOcEnc_byChartNum_PrevAndNext(
			long ocEncId, String chartNum,
			com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
				orderByComparator)
		throws NoSuchOcEncException;

	/**
	 * Removes all the oc encs where chartNum = &#63; from the database.
	 *
	 * @param chartNum the chart num
	 */
	public void removeBygetOcEnc_byChartNum(String chartNum);

	/**
	 * Returns the number of oc encs where chartNum = &#63;.
	 *
	 * @param chartNum the chart num
	 * @return the number of matching oc encs
	 */
	public int countBygetOcEnc_byChartNum(String chartNum);

	/**
	 * Caches the oc enc in the entity cache if it is enabled.
	 *
	 * @param ocEnc the oc enc
	 */
	public void cacheResult(OcEnc ocEnc);

	/**
	 * Caches the oc encs in the entity cache if it is enabled.
	 *
	 * @param ocEncs the oc encs
	 */
	public void cacheResult(java.util.List<OcEnc> ocEncs);

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	public OcEnc create(long ocEncId);

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc remove(long ocEncId) throws NoSuchOcEncException;

	public OcEnc updateImpl(OcEnc ocEnc);

	/**
	 * Returns the oc enc with the primary key or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc findByPrimaryKey(long ocEncId) throws NoSuchOcEncException;

	/**
	 * Returns the oc enc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc, or <code>null</code> if a oc enc with the primary key could not be found
	 */
	public OcEnc fetchByPrimaryKey(long ocEncId);

	/**
	 * Returns all the oc encs.
	 *
	 * @return the oc encs
	 */
	public java.util.List<OcEnc> findAll();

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
	public java.util.List<OcEnc> findAll(int start, int end);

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
	public java.util.List<OcEnc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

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
	public java.util.List<OcEnc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the oc encs from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	public int countAll();

}