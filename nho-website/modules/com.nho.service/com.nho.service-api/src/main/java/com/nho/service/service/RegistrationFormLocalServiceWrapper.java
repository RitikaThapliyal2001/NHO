/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link RegistrationFormLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationFormLocalService
 * @generated
 */
public class RegistrationFormLocalServiceWrapper
	implements RegistrationFormLocalService,
			   ServiceWrapper<RegistrationFormLocalService> {

	public RegistrationFormLocalServiceWrapper() {
		this(null);
	}

	public RegistrationFormLocalServiceWrapper(
		RegistrationFormLocalService registrationFormLocalService) {

		_registrationFormLocalService = registrationFormLocalService;
	}

	/**
	 * Adds the registration form to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect RegistrationFormLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param registrationForm the registration form
	 * @return the registration form that was added
	 */
	@Override
	public com.nho.service.model.RegistrationForm addRegistrationForm(
		com.nho.service.model.RegistrationForm registrationForm) {

		return _registrationFormLocalService.addRegistrationForm(
			registrationForm);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _registrationFormLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Creates a new registration form with the primary key. Does not add the registration form to the database.
	 *
	 * @param registrationFormId the primary key for the new registration form
	 * @return the new registration form
	 */
	@Override
	public com.nho.service.model.RegistrationForm createRegistrationForm(
		long registrationFormId) {

		return _registrationFormLocalService.createRegistrationForm(
			registrationFormId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _registrationFormLocalService.deletePersistedModel(
			persistedModel);
	}

	/**
	 * Deletes the registration form with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect RegistrationFormLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param registrationFormId the primary key of the registration form
	 * @return the registration form that was removed
	 * @throws PortalException if a registration form with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.RegistrationForm deleteRegistrationForm(
			long registrationFormId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _registrationFormLocalService.deleteRegistrationForm(
			registrationFormId);
	}

	/**
	 * Deletes the registration form from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect RegistrationFormLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param registrationForm the registration form
	 * @return the registration form that was removed
	 */
	@Override
	public com.nho.service.model.RegistrationForm deleteRegistrationForm(
		com.nho.service.model.RegistrationForm registrationForm) {

		return _registrationFormLocalService.deleteRegistrationForm(
			registrationForm);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _registrationFormLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _registrationFormLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _registrationFormLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _registrationFormLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _registrationFormLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _registrationFormLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _registrationFormLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _registrationFormLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.RegistrationForm fetchRegistrationForm(
		long registrationFormId) {

		return _registrationFormLocalService.fetchRegistrationForm(
			registrationFormId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _registrationFormLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _registrationFormLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _registrationFormLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _registrationFormLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the registration form with the primary key.
	 *
	 * @param registrationFormId the primary key of the registration form
	 * @return the registration form
	 * @throws PortalException if a registration form with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.RegistrationForm getRegistrationForm(
			long registrationFormId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _registrationFormLocalService.getRegistrationForm(
			registrationFormId);
	}

	/**
	 * Returns a range of all the registration forms.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.RegistrationFormModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of registration forms
	 * @param end the upper bound of the range of registration forms (not inclusive)
	 * @return the range of registration forms
	 */
	@Override
	public java.util.List<com.nho.service.model.RegistrationForm>
		getRegistrationForms(int start, int end) {

		return _registrationFormLocalService.getRegistrationForms(start, end);
	}

	/**
	 * Returns the number of registration forms.
	 *
	 * @return the number of registration forms
	 */
	@Override
	public int getRegistrationFormsCount() {
		return _registrationFormLocalService.getRegistrationFormsCount();
	}

	/**
	 * Updates the registration form in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect RegistrationFormLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param registrationForm the registration form
	 * @return the registration form that was updated
	 */
	@Override
	public com.nho.service.model.RegistrationForm updateRegistrationForm(
		com.nho.service.model.RegistrationForm registrationForm) {

		return _registrationFormLocalService.updateRegistrationForm(
			registrationForm);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _registrationFormLocalService.getBasePersistence();
	}

	@Override
	public RegistrationFormLocalService getWrappedService() {
		return _registrationFormLocalService;
	}

	@Override
	public void setWrappedService(
		RegistrationFormLocalService registrationFormLocalService) {

		_registrationFormLocalService = registrationFormLocalService;
	}

	private RegistrationFormLocalService _registrationFormLocalService;

}