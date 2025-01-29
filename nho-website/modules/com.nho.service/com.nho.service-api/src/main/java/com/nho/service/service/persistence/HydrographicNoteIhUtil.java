/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.HydrographicNoteIh;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the hydrographic note ih service. This utility wraps <code>com.nho.service.service.persistence.impl.HydrographicNoteIhPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIhPersistence
 * @generated
 */
public class HydrographicNoteIhUtil {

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
	public static void clearCache(HydrographicNoteIh hydrographicNoteIh) {
		getPersistence().clearCache(hydrographicNoteIh);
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
	public static Map<Serializable, HydrographicNoteIh> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<HydrographicNoteIh> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<HydrographicNoteIh> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<HydrographicNoteIh> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<HydrographicNoteIh> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static HydrographicNoteIh update(
		HydrographicNoteIh hydrographicNoteIh) {

		return getPersistence().update(hydrographicNoteIh);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static HydrographicNoteIh update(
		HydrographicNoteIh hydrographicNoteIh, ServiceContext serviceContext) {

		return getPersistence().update(hydrographicNoteIh, serviceContext);
	}

	/**
	 * Caches the hydrographic note ih in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 */
	public static void cacheResult(HydrographicNoteIh hydrographicNoteIh) {
		getPersistence().cacheResult(hydrographicNoteIh);
	}

	/**
	 * Caches the hydrographic note ihs in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIhs the hydrographic note ihs
	 */
	public static void cacheResult(
		List<HydrographicNoteIh> hydrographicNoteIhs) {

		getPersistence().cacheResult(hydrographicNoteIhs);
	}

	/**
	 * Creates a new hydrographic note ih with the primary key. Does not add the hydrographic note ih to the database.
	 *
	 * @param hydrographicNoteIhId the primary key for the new hydrographic note ih
	 * @return the new hydrographic note ih
	 */
	public static HydrographicNoteIh create(long hydrographicNoteIhId) {
		return getPersistence().create(hydrographicNoteIhId);
	}

	/**
	 * Removes the hydrographic note ih with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	public static HydrographicNoteIh remove(long hydrographicNoteIhId)
		throws com.nho.service.exception.NoSuchHydrographicNoteIhException {

		return getPersistence().remove(hydrographicNoteIhId);
	}

	public static HydrographicNoteIh updateImpl(
		HydrographicNoteIh hydrographicNoteIh) {

		return getPersistence().updateImpl(hydrographicNoteIh);
	}

	/**
	 * Returns the hydrographic note ih with the primary key or throws a <code>NoSuchHydrographicNoteIhException</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	public static HydrographicNoteIh findByPrimaryKey(long hydrographicNoteIhId)
		throws com.nho.service.exception.NoSuchHydrographicNoteIhException {

		return getPersistence().findByPrimaryKey(hydrographicNoteIhId);
	}

	/**
	 * Returns the hydrographic note ih with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih, or <code>null</code> if a hydrographic note ih with the primary key could not be found
	 */
	public static HydrographicNoteIh fetchByPrimaryKey(
		long hydrographicNoteIhId) {

		return getPersistence().fetchByPrimaryKey(hydrographicNoteIhId);
	}

	/**
	 * Returns all the hydrographic note ihs.
	 *
	 * @return the hydrographic note ihs
	 */
	public static List<HydrographicNoteIh> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @return the range of hydrographic note ihs
	 */
	public static List<HydrographicNoteIh> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of hydrographic note ihs
	 */
	public static List<HydrographicNoteIh> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteIh> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of hydrographic note ihs
	 */
	public static List<HydrographicNoteIh> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteIh> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the hydrographic note ihs from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of hydrographic note ihs.
	 *
	 * @return the number of hydrographic note ihs
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static HydrographicNoteIhPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		HydrographicNoteIhPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile HydrographicNoteIhPersistence _persistence;

}