/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.HydrographicNoteForPort;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the hydrographic note for port service. This utility wraps <code>com.nho.service.service.persistence.impl.HydrographicNoteForPortPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortPersistence
 * @generated
 */
public class HydrographicNoteForPortUtil {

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
		HydrographicNoteForPort hydrographicNoteForPort) {

		getPersistence().clearCache(hydrographicNoteForPort);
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
	public static Map<Serializable, HydrographicNoteForPort> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<HydrographicNoteForPort> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<HydrographicNoteForPort> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<HydrographicNoteForPort> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<HydrographicNoteForPort> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static HydrographicNoteForPort update(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return getPersistence().update(hydrographicNoteForPort);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static HydrographicNoteForPort update(
		HydrographicNoteForPort hydrographicNoteForPort,
		ServiceContext serviceContext) {

		return getPersistence().update(hydrographicNoteForPort, serviceContext);
	}

	/**
	 * Caches the hydrographic note for port in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 */
	public static void cacheResult(
		HydrographicNoteForPort hydrographicNoteForPort) {

		getPersistence().cacheResult(hydrographicNoteForPort);
	}

	/**
	 * Caches the hydrographic note for ports in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPorts the hydrographic note for ports
	 */
	public static void cacheResult(
		List<HydrographicNoteForPort> hydrographicNoteForPorts) {

		getPersistence().cacheResult(hydrographicNoteForPorts);
	}

	/**
	 * Creates a new hydrographic note for port with the primary key. Does not add the hydrographic note for port to the database.
	 *
	 * @param hydrographicNoteForPortId the primary key for the new hydrographic note for port
	 * @return the new hydrographic note for port
	 */
	public static HydrographicNoteForPort create(
		long hydrographicNoteForPortId) {

		return getPersistence().create(hydrographicNoteForPortId);
	}

	/**
	 * Removes the hydrographic note for port with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	public static HydrographicNoteForPort remove(long hydrographicNoteForPortId)
		throws com.nho.service.exception.
			NoSuchHydrographicNoteForPortException {

		return getPersistence().remove(hydrographicNoteForPortId);
	}

	public static HydrographicNoteForPort updateImpl(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return getPersistence().updateImpl(hydrographicNoteForPort);
	}

	/**
	 * Returns the hydrographic note for port with the primary key or throws a <code>NoSuchHydrographicNoteForPortException</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	public static HydrographicNoteForPort findByPrimaryKey(
			long hydrographicNoteForPortId)
		throws com.nho.service.exception.
			NoSuchHydrographicNoteForPortException {

		return getPersistence().findByPrimaryKey(hydrographicNoteForPortId);
	}

	/**
	 * Returns the hydrographic note for port with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port, or <code>null</code> if a hydrographic note for port with the primary key could not be found
	 */
	public static HydrographicNoteForPort fetchByPrimaryKey(
		long hydrographicNoteForPortId) {

		return getPersistence().fetchByPrimaryKey(hydrographicNoteForPortId);
	}

	/**
	 * Returns all the hydrographic note for ports.
	 *
	 * @return the hydrographic note for ports
	 */
	public static List<HydrographicNoteForPort> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @return the range of hydrographic note for ports
	 */
	public static List<HydrographicNoteForPort> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of hydrographic note for ports
	 */
	public static List<HydrographicNoteForPort> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteForPort> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of hydrographic note for ports
	 */
	public static List<HydrographicNoteForPort> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteForPort> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the hydrographic note for ports from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of hydrographic note for ports.
	 *
	 * @return the number of hydrographic note for ports
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static HydrographicNoteForPortPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		HydrographicNoteForPortPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile HydrographicNoteForPortPersistence _persistence;

}