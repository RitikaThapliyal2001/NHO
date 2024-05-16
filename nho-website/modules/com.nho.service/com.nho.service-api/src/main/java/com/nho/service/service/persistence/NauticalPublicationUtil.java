/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.NauticalPublication;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the nautical publication service. This utility wraps <code>com.nho.service.service.persistence.impl.NauticalPublicationPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublicationPersistence
 * @generated
 */
public class NauticalPublicationUtil {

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
	public static void clearCache(NauticalPublication nauticalPublication) {
		getPersistence().clearCache(nauticalPublication);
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
	public static Map<Serializable, NauticalPublication> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<NauticalPublication> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<NauticalPublication> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<NauticalPublication> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static NauticalPublication update(
		NauticalPublication nauticalPublication) {

		return getPersistence().update(nauticalPublication);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static NauticalPublication update(
		NauticalPublication nauticalPublication,
		ServiceContext serviceContext) {

		return getPersistence().update(nauticalPublication, serviceContext);
	}

	/**
	 * Returns all the nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching nautical publications
	 */
	public static List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(String status) {

		return getPersistence().findBygetNaticalPublicationData_byStatus(
			status);
	}

	/**
	 * Returns a range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of matching nautical publications
	 */
	public static List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end) {

		return getPersistence().findBygetNaticalPublicationData_byStatus(
			status, start, end);
	}

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching nautical publications
	 */
	public static List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end,
			OrderByComparator<NauticalPublication> orderByComparator) {

		return getPersistence().findBygetNaticalPublicationData_byStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching nautical publications
	 */
	public static List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end,
			OrderByComparator<NauticalPublication> orderByComparator,
			boolean useFinderCache) {

		return getPersistence().findBygetNaticalPublicationData_byStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	public static NauticalPublication
			findBygetNaticalPublicationData_byStatus_First(
				String status,
				OrderByComparator<NauticalPublication> orderByComparator)
		throws com.nho.service.exception.NoSuchNauticalPublicationException {

		return getPersistence().findBygetNaticalPublicationData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	public static NauticalPublication
		fetchBygetNaticalPublicationData_byStatus_First(
			String status,
			OrderByComparator<NauticalPublication> orderByComparator) {

		return getPersistence().fetchBygetNaticalPublicationData_byStatus_First(
			status, orderByComparator);
	}

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	public static NauticalPublication
			findBygetNaticalPublicationData_byStatus_Last(
				String status,
				OrderByComparator<NauticalPublication> orderByComparator)
		throws com.nho.service.exception.NoSuchNauticalPublicationException {

		return getPersistence().findBygetNaticalPublicationData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	public static NauticalPublication
		fetchBygetNaticalPublicationData_byStatus_Last(
			String status,
			OrderByComparator<NauticalPublication> orderByComparator) {

		return getPersistence().fetchBygetNaticalPublicationData_byStatus_Last(
			status, orderByComparator);
	}

	/**
	 * Returns the nautical publications before and after the current nautical publication in the ordered set where status = &#63;.
	 *
	 * @param nauticalPublicationId the primary key of the current nautical publication
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public static NauticalPublication[]
			findBygetNaticalPublicationData_byStatus_PrevAndNext(
				long nauticalPublicationId, String status,
				OrderByComparator<NauticalPublication> orderByComparator)
		throws com.nho.service.exception.NoSuchNauticalPublicationException {

		return getPersistence().
			findBygetNaticalPublicationData_byStatus_PrevAndNext(
				nauticalPublicationId, status, orderByComparator);
	}

	/**
	 * Removes all the nautical publications where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBygetNaticalPublicationData_byStatus(
		String status) {

		getPersistence().removeBygetNaticalPublicationData_byStatus(status);
	}

	/**
	 * Returns the number of nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching nautical publications
	 */
	public static int countBygetNaticalPublicationData_byStatus(String status) {
		return getPersistence().countBygetNaticalPublicationData_byStatus(
			status);
	}

	/**
	 * Caches the nautical publication in the entity cache if it is enabled.
	 *
	 * @param nauticalPublication the nautical publication
	 */
	public static void cacheResult(NauticalPublication nauticalPublication) {
		getPersistence().cacheResult(nauticalPublication);
	}

	/**
	 * Caches the nautical publications in the entity cache if it is enabled.
	 *
	 * @param nauticalPublications the nautical publications
	 */
	public static void cacheResult(
		List<NauticalPublication> nauticalPublications) {

		getPersistence().cacheResult(nauticalPublications);
	}

	/**
	 * Creates a new nautical publication with the primary key. Does not add the nautical publication to the database.
	 *
	 * @param nauticalPublicationId the primary key for the new nautical publication
	 * @return the new nautical publication
	 */
	public static NauticalPublication create(long nauticalPublicationId) {
		return getPersistence().create(nauticalPublicationId);
	}

	/**
	 * Removes the nautical publication with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication that was removed
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public static NauticalPublication remove(long nauticalPublicationId)
		throws com.nho.service.exception.NoSuchNauticalPublicationException {

		return getPersistence().remove(nauticalPublicationId);
	}

	public static NauticalPublication updateImpl(
		NauticalPublication nauticalPublication) {

		return getPersistence().updateImpl(nauticalPublication);
	}

	/**
	 * Returns the nautical publication with the primary key or throws a <code>NoSuchNauticalPublicationException</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public static NauticalPublication findByPrimaryKey(
			long nauticalPublicationId)
		throws com.nho.service.exception.NoSuchNauticalPublicationException {

		return getPersistence().findByPrimaryKey(nauticalPublicationId);
	}

	/**
	 * Returns the nautical publication with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication, or <code>null</code> if a nautical publication with the primary key could not be found
	 */
	public static NauticalPublication fetchByPrimaryKey(
		long nauticalPublicationId) {

		return getPersistence().fetchByPrimaryKey(nauticalPublicationId);
	}

	/**
	 * Returns all the nautical publications.
	 *
	 * @return the nautical publications
	 */
	public static List<NauticalPublication> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of nautical publications
	 */
	public static List<NauticalPublication> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of nautical publications
	 */
	public static List<NauticalPublication> findAll(
		int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of nautical publications
	 */
	public static List<NauticalPublication> findAll(
		int start, int end,
		OrderByComparator<NauticalPublication> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the nautical publications from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of nautical publications.
	 *
	 * @return the number of nautical publications
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static NauticalPublicationPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(
		NauticalPublicationPersistence persistence) {

		_persistence = persistence;
	}

	private static volatile NauticalPublicationPersistence _persistence;

}