/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiawinsNavareaAdd;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the indiawins navarea add service. This utility wraps <code>com.nho.service.service.persistence.impl.IndiawinsNavareaAddPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddPersistence
 * @generated
 */
public class IndiawinsNavareaAddUtil {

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
	public static void clearCache(IndiawinsNavareaAdd indiawinsNavareaAdd) {
		getPersistence().clearCache(indiawinsNavareaAdd);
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
	public static Map<Serializable, IndiawinsNavareaAdd> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<IndiawinsNavareaAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<IndiawinsNavareaAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<IndiawinsNavareaAdd> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static IndiawinsNavareaAdd update(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return getPersistence().update(indiawinsNavareaAdd);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static IndiawinsNavareaAdd update(
		IndiawinsNavareaAdd indiawinsNavareaAdd,
		ServiceContext serviceContext) {

		return getPersistence().update(indiawinsNavareaAdd, serviceContext);
	}

	/**
	 * Returns all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId) {

		return getPersistence().findBygetlatitude_longitude(indiaWinsNavareaId);
	}

	/**
	 * Returns a range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of matching indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavareaId, start, end);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavareaId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBygetlatitude_longitude(
			indiaWinsNavareaId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	public static IndiawinsNavareaAdd findBygetlatitude_longitude_First(
			long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		return getPersistence().findBygetlatitude_longitude_First(
			indiaWinsNavareaId, orderByComparator);
	}

	/**
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	public static IndiawinsNavareaAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavareaId,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_First(
			indiaWinsNavareaId, orderByComparator);
	}

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	public static IndiawinsNavareaAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		return getPersistence().findBygetlatitude_longitude_Last(
			indiaWinsNavareaId, orderByComparator);
	}

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	public static IndiawinsNavareaAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavareaId,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return getPersistence().fetchBygetlatitude_longitude_Last(
			indiaWinsNavareaId, orderByComparator);
	}

	/**
	 * Returns the indiawins navarea adds before and after the current indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiawinsNavareaAddId the primary key of the current indiawins navarea add
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiawinsNavareaAddId, long indiaWinsNavareaId,
			OrderByComparator<IndiawinsNavareaAdd> orderByComparator)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		return getPersistence().findBygetlatitude_longitude_PrevAndNext(
			indiawinsNavareaAddId, indiaWinsNavareaId, orderByComparator);
	}

	/**
	 * Removes all the indiawins navarea adds where indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 */
	public static void removeBygetlatitude_longitude(long indiaWinsNavareaId) {
		getPersistence().removeBygetlatitude_longitude(indiaWinsNavareaId);
	}

	/**
	 * Returns the number of indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching indiawins navarea adds
	 */
	public static int countBygetlatitude_longitude(long indiaWinsNavareaId) {
		return getPersistence().countBygetlatitude_longitude(
			indiaWinsNavareaId);
	}

	/**
	 * Caches the indiawins navarea add in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 */
	public static void cacheResult(IndiawinsNavareaAdd indiawinsNavareaAdd) {
		getPersistence().cacheResult(indiawinsNavareaAdd);
	}

	/**
	 * Caches the indiawins navarea adds in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdds the indiawins navarea adds
	 */
	public static void cacheResult(
		List<IndiawinsNavareaAdd> indiawinsNavareaAdds) {

		getPersistence().cacheResult(indiawinsNavareaAdds);
	}

	/**
	 * Creates a new indiawins navarea add with the primary key. Does not add the indiawins navarea add to the database.
	 *
	 * @param indiawinsNavareaAddId the primary key for the new indiawins navarea add
	 * @return the new indiawins navarea add
	 */
	public static IndiawinsNavareaAdd create(long indiawinsNavareaAddId) {
		return getPersistence().create(indiawinsNavareaAddId);
	}

	/**
	 * Removes the indiawins navarea add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd remove(long indiawinsNavareaAddId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		return getPersistence().remove(indiawinsNavareaAddId);
	}

	public static IndiawinsNavareaAdd updateImpl(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return getPersistence().updateImpl(indiawinsNavareaAdd);
	}

	/**
	 * Returns the indiawins navarea add with the primary key or throws a <code>NoSuchIndiawinsNavareaAddException</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd findByPrimaryKey(
			long indiawinsNavareaAddId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		return getPersistence().findByPrimaryKey(indiawinsNavareaAddId);
	}

	/**
	 * Returns the indiawins navarea add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add, or <code>null</code> if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd fetchByPrimaryKey(
		long indiawinsNavareaAddId) {

		return getPersistence().fetchByPrimaryKey(indiawinsNavareaAddId);
	}

	/**
	 * Returns all the indiawins navarea adds.
	 *
	 * @return the indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		OrderByComparator<IndiawinsNavareaAdd> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the indiawins navarea adds from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of indiawins navarea adds.
	 *
	 * @return the number of indiawins navarea adds
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static IndiawinsNavareaAddPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		IndiawinsNavareaAddPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile IndiawinsNavareaAddPersistence _persistence;

}