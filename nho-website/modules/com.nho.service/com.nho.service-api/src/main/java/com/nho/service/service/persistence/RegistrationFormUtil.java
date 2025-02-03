/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.RegistrationForm;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the registration form service. This utility wraps <code>com.nho.service.service.persistence.impl.RegistrationFormPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationFormPersistence
 * @generated
 */
public class RegistrationFormUtil {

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
	public static void clearCache(RegistrationForm registrationForm) {
		getPersistence().clearCache(registrationForm);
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
	public static Map<Serializable, RegistrationForm> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<RegistrationForm> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<RegistrationForm> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<RegistrationForm> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<RegistrationForm> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static RegistrationForm update(RegistrationForm registrationForm) {
		return getPersistence().update(registrationForm);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static RegistrationForm update(
		RegistrationForm registrationForm, ServiceContext serviceContext) {

		return getPersistence().update(registrationForm, serviceContext);
	}

	/**
	 * Caches the registration form in the entity cache if it is enabled.
	 *
	 * @param registrationForm the registration form
	 */
	public static void cacheResult(RegistrationForm registrationForm) {
		getPersistence().cacheResult(registrationForm);
	}

	/**
	 * Caches the registration forms in the entity cache if it is enabled.
	 *
	 * @param registrationForms the registration forms
	 */
	public static void cacheResult(List<RegistrationForm> registrationForms) {
		getPersistence().cacheResult(registrationForms);
	}

	/**
	 * Creates a new registration form with the primary key. Does not add the registration form to the database.
	 *
	 * @param registrationFormId the primary key for the new registration form
	 * @return the new registration form
	 */
	public static RegistrationForm create(long registrationFormId) {
		return getPersistence().create(registrationFormId);
	}

	/**
	 * Removes the registration form with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param registrationFormId the primary key of the registration form
	 * @return the registration form that was removed
	 * @throws NoSuchRegistrationFormException if a registration form with the primary key could not be found
	 */
	public static RegistrationForm remove(long registrationFormId)
		throws com.nho.service.exception.NoSuchRegistrationFormException {

		return getPersistence().remove(registrationFormId);
	}

	public static RegistrationForm updateImpl(
		RegistrationForm registrationForm) {

		return getPersistence().updateImpl(registrationForm);
	}

	/**
	 * Returns the registration form with the primary key or throws a <code>NoSuchRegistrationFormException</code> if it could not be found.
	 *
	 * @param registrationFormId the primary key of the registration form
	 * @return the registration form
	 * @throws NoSuchRegistrationFormException if a registration form with the primary key could not be found
	 */
	public static RegistrationForm findByPrimaryKey(long registrationFormId)
		throws com.nho.service.exception.NoSuchRegistrationFormException {

		return getPersistence().findByPrimaryKey(registrationFormId);
	}

	/**
	 * Returns the registration form with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param registrationFormId the primary key of the registration form
	 * @return the registration form, or <code>null</code> if a registration form with the primary key could not be found
	 */
	public static RegistrationForm fetchByPrimaryKey(long registrationFormId) {
		return getPersistence().fetchByPrimaryKey(registrationFormId);
	}

	/**
	 * Returns all the registration forms.
	 *
	 * @return the registration forms
	 */
	public static List<RegistrationForm> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the registration forms.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of registration forms
	 * @param end the upper bound of the range of registration forms (not inclusive)
	 * @return the range of registration forms
	 */
	public static List<RegistrationForm> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the registration forms.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of registration forms
	 * @param end the upper bound of the range of registration forms (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of registration forms
	 */
	public static List<RegistrationForm> findAll(
		int start, int end,
		OrderByComparator<RegistrationForm> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the registration forms.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of registration forms
	 * @param end the upper bound of the range of registration forms (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of registration forms
	 */
	public static List<RegistrationForm> findAll(
		int start, int end,
		OrderByComparator<RegistrationForm> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the registration forms from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of registration forms.
	 *
	 * @return the number of registration forms
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static RegistrationFormPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(RegistrationFormPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile RegistrationFormPersistence _persistence;

}