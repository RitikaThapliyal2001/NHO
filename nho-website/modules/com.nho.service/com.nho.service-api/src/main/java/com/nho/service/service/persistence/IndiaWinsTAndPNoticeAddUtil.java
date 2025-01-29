/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsTAndPNoticeAdd;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the india wins t and p notice add service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiaWinsTAndPNoticeAddPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddPersistence
 * @generated
 */
public class IndiaWinsTAndPNoticeAddUtil {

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
	public static void clearCache(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		getPersistence().clearCache(indiaWinsTAndPNoticeAdd);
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
	public static Map<Serializable, IndiaWinsTAndPNoticeAdd> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiaWinsTAndPNoticeAdd update(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		return getPersistence().update(indiaWinsTAndPNoticeAdd);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiaWinsTAndPNoticeAdd update(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd,
		ServiceContext serviceContext) {

		return getPersistence().update(indiaWinsTAndPNoticeAdd, serviceContext);
	}

	/**
	 * Returns all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns a range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of matching india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsTAndPNoticesId, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_First(
			long indiaWinsTAndPNoticesId,
			OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws com.nho.service.exception.
			NoSuchIndiaWinsTAndPNoticeAddException {

		return getPersistence().findBygetlatitude_longitude_First(
			indiaWinsTAndPNoticesId, orderByComparator);
	}

	/**
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_First(
		long indiaWinsTAndPNoticesId,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_First(
			indiaWinsTAndPNoticesId, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_Last(
			long indiaWinsTAndPNoticesId,
			OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws com.nho.service.exception.
			NoSuchIndiaWinsTAndPNoticeAddException {

		return getPersistence().findBygetlatitude_longitude_Last(
			indiaWinsTAndPNoticesId, orderByComparator);
	}

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsTAndPNoticesId,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_Last(
			indiaWinsTAndPNoticesId, orderByComparator);
	}

	/**
	 * Returns the india wins t and p notice adds before and after the current india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the current india wins t and p notice add
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd[]
			findBygetlatitude_longitude_PrevAndNext(
				long indiaWinsTAndPNoticeAddId, long indiaWinsTAndPNoticesId,
				OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws com.nho.service.exception.
			NoSuchIndiaWinsTAndPNoticeAddException {

		return getPersistence().findBygetlatitude_longitude_PrevAndNext(
			indiaWinsTAndPNoticeAddId, indiaWinsTAndPNoticesId,
			orderByComparator);
	}

	/**
	 * Removes all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 */
	public static void removeBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId) {

		getPersistence().removeBygetlatitude_longitude(indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the number of india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p notice adds
	 */
	public static int countBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId) {

		return getPersistence().countBygetlatitude_longitude(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * Caches the india wins t and p notice add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 */
	public static void cacheResult(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		getPersistence().cacheResult(indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Caches the india wins t and p notice adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdds the india wins t and p notice adds
	 */
	public static void cacheResult(
		List<IndiaWinsTAndPNoticeAdd> indiaWinsTAndPNoticeAdds) {

		getPersistence().cacheResult(indiaWinsTAndPNoticeAdds);
	}

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	public static IndiaWinsTAndPNoticeAdd create(
		long indiaWinsTAndPNoticeAddId) {

		return getPersistence().create(indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Removes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd remove(long indiaWinsTAndPNoticeAddId)
		throws com.nho.service.exception.
			NoSuchIndiaWinsTAndPNoticeAddException {

		return getPersistence().remove(indiaWinsTAndPNoticeAddId);
	}

	public static IndiaWinsTAndPNoticeAdd updateImpl(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		return getPersistence().updateImpl(indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Returns the india wins t and p notice add with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticeAddException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd findByPrimaryKey(
			long indiaWinsTAndPNoticeAddId)
		throws com.nho.service.exception.
			NoSuchIndiaWinsTAndPNoticeAddException {

		return getPersistence().findByPrimaryKey(indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns the india wins t and p notice add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add, or <code>null</code> if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd fetchByPrimaryKey(
		long indiaWinsTAndPNoticeAddId) {

		return getPersistence().fetchByPrimaryKey(indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns all the india wins t and p notice adds.
	 *
	 * @return the india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsTAndPNoticeAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the india wins t and p notice adds from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiaWinsTAndPNoticeAddPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		IndiaWinsTAndPNoticeAddPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile IndiaWinsTAndPNoticeAddPersistence _persistence;

}