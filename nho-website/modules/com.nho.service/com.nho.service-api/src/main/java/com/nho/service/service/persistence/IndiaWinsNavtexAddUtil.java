/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsNavtexAdd;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the india wins navtex add service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiaWinsNavtexAddPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAddPersistence
 * @generated
 */
public class IndiaWinsNavtexAddUtil {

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
	public static void clearCache(IndiaWinsNavtexAdd indiaWinsNavtexAdd) {
		getPersistence().clearCache(indiaWinsNavtexAdd);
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
	public static Map<Serializable, IndiaWinsNavtexAdd> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiaWinsNavtexAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiaWinsNavtexAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiaWinsNavtexAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiaWinsNavtexAdd update(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return getPersistence().update(indiaWinsNavtexAdd);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiaWinsNavtexAdd update(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd, ServiceContext serviceContext) {

		return getPersistence().update(indiaWinsNavtexAdd, serviceContext);
	}

	/**
	 * Returns all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId) {

		return getPersistence().findBygetlatitude_longitude(indiaWinsNavtexId);
	}

	/**
	 * Returns a range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of matching india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavtexId, start, end);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavtexId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavtexId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd findBygetlatitude_longitude_First(
			long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().findBygetlatitude_longitude_First(
			indiaWinsNavtexId, orderByComparator);
	}

	/**
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavtexId,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_First(
			indiaWinsNavtexId, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().findBygetlatitude_longitude_Last(
			indiaWinsNavtexId, orderByComparator);
	}

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavtexId,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_Last(
			indiaWinsNavtexId, orderByComparator);
	}

	/**
	 * Returns the india wins navtex adds before and after the current india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the current india wins navtex add
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiaWinsNavtexAddId, long indiaWinsNavtexId,
			OrderByComparator<IndiaWinsNavtexAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().findBygetlatitude_longitude_PrevAndNext(
			indiaWinsNavtexAddId, indiaWinsNavtexId, orderByComparator);
	}

	/**
	 * Removes all the india wins navtex adds where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 */
	public static void removeBygetlatitude_longitude(long indiaWinsNavtexId) {
		getPersistence().removeBygetlatitude_longitude(indiaWinsNavtexId);
	}

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	public static int countBygetlatitude_longitude(long indiaWinsNavtexId) {
		return getPersistence().countBygetlatitude_longitude(indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd findByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().findByremoveLat_long_By_primary_key(
			indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId) {

		return getPersistence().fetchByremoveLat_long_By_primary_key(
			indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public static IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId, boolean useFinderCache) {

		return getPersistence().fetchByremoveLat_long_By_primary_key(
			indiaWinsNavtexId, useFinderCache);
	}

	/**
	 * Removes the india wins navtex add where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex add that was removed
	 */
	public static IndiaWinsNavtexAdd removeByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().removeByremoveLat_long_By_primary_key(
			indiaWinsNavtexId);
	}

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	public static int countByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId) {

		return getPersistence().countByremoveLat_long_By_primary_key(
			indiaWinsNavtexId);
	}

	/**
	 * Caches the india wins navtex add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 */
	public static void cacheResult(IndiaWinsNavtexAdd indiaWinsNavtexAdd) {
		getPersistence().cacheResult(indiaWinsNavtexAdd);
	}

	/**
	 * Caches the india wins navtex adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdds the india wins navtex adds
	 */
	public static void cacheResult(
		List<IndiaWinsNavtexAdd> indiaWinsNavtexAdds) {

		getPersistence().cacheResult(indiaWinsNavtexAdds);
	}

	/**
	 * Creates a new india wins navtex add with the primary key. Does not add the india wins navtex add to the database.
	 *
	 * @param indiaWinsNavtexAddId the primary key for the new india wins navtex add
	 * @return the new india wins navtex add
	 */
	public static IndiaWinsNavtexAdd create(long indiaWinsNavtexAddId) {
		return getPersistence().create(indiaWinsNavtexAddId);
	}

	/**
	 * Removes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd remove(long indiaWinsNavtexAddId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().remove(indiaWinsNavtexAddId);
	}

	public static IndiaWinsNavtexAdd updateImpl(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return getPersistence().updateImpl(indiaWinsNavtexAdd);
	}

	/**
	 * Returns the india wins navtex add with the primary key or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd findByPrimaryKey(long indiaWinsNavtexAddId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getPersistence().findByPrimaryKey(indiaWinsNavtexAddId);
	}

	/**
	 * Returns the india wins navtex add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add, or <code>null</code> if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd fetchByPrimaryKey(
		long indiaWinsNavtexAddId) {

		return getPersistence().fetchByPrimaryKey(indiaWinsNavtexAddId);
	}

	/**
	 * Returns all the india wins navtex adds.
	 *
	 * @return the india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtexAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the india wins navtex adds from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of india wins navtex adds.
	 *
	 * @return the number of india wins navtex adds
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiaWinsNavtexAddPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		IndiaWinsNavtexAddPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile IndiaWinsNavtexAddPersistence _persistence;

}