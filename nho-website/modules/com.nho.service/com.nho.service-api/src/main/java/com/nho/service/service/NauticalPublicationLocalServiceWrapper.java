/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link NauticalPublicationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublicationLocalService
 * @generated
 */
public class NauticalPublicationLocalServiceWrapper
	implements NauticalPublicationLocalService,
			   ServiceWrapper<NauticalPublicationLocalService> {

	public NauticalPublicationLocalServiceWrapper() {
		this(null);
	}

	public NauticalPublicationLocalServiceWrapper(
		NauticalPublicationLocalService nauticalPublicationLocalService) {

		_nauticalPublicationLocalService = nauticalPublicationLocalService;
	}

	/**
	 * Adds the nautical publication to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect NauticalPublicationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param nauticalPublication the nautical publication
	 * @return the nautical publication that was added
	 */
	@Override
	public com.nho.service.model.NauticalPublication addNauticalPublication(
		com.nho.service.model.NauticalPublication nauticalPublication) {

		return _nauticalPublicationLocalService.addNauticalPublication(
			nauticalPublication);
	}

	/**
	 * Creates a new nautical publication with the primary key. Does not add the nautical publication to the database.
	 *
	 * @param nauticalPublicationId the primary key for the new nautical publication
	 * @return the new nautical publication
	 */
	@Override
	public com.nho.service.model.NauticalPublication createNauticalPublication(
		long nauticalPublicationId) {

		return _nauticalPublicationLocalService.createNauticalPublication(
			nauticalPublicationId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _nauticalPublicationLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the nautical publication with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect NauticalPublicationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication that was removed
	 * @throws PortalException if a nautical publication with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.NauticalPublication deleteNauticalPublication(
			long nauticalPublicationId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _nauticalPublicationLocalService.deleteNauticalPublication(
			nauticalPublicationId);
	}

	/**
	 * Deletes the nautical publication from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect NauticalPublicationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param nauticalPublication the nautical publication
	 * @return the nautical publication that was removed
	 */
	@Override
	public com.nho.service.model.NauticalPublication deleteNauticalPublication(
		com.nho.service.model.NauticalPublication nauticalPublication) {

		return _nauticalPublicationLocalService.deleteNauticalPublication(
			nauticalPublication);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _nauticalPublicationLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _nauticalPublicationLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _nauticalPublicationLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _nauticalPublicationLocalService.dynamicQuery();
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

		return _nauticalPublicationLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.NauticalPublicationModelImpl</code>.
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

		return _nauticalPublicationLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.NauticalPublicationModelImpl</code>.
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

		return _nauticalPublicationLocalService.dynamicQuery(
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

		return _nauticalPublicationLocalService.dynamicQueryCount(dynamicQuery);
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

		return _nauticalPublicationLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.NauticalPublication fetchNauticalPublication(
		long nauticalPublicationId) {

		return _nauticalPublicationLocalService.fetchNauticalPublication(
			nauticalPublicationId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _nauticalPublicationLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _nauticalPublicationLocalService.
			getIndexableActionableDynamicQuery();
	}

	@Override
	public java.util.List<com.nho.service.model.NauticalPublication>
		getNaticalPublicationData_byStatus(String status) {

		return _nauticalPublicationLocalService.
			getNaticalPublicationData_byStatus(status);
	}

	/**
	 * Returns the nautical publication with the primary key.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication
	 * @throws PortalException if a nautical publication with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.NauticalPublication getNauticalPublication(
			long nauticalPublicationId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _nauticalPublicationLocalService.getNauticalPublication(
			nauticalPublicationId);
	}

	/**
	 * Returns a range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of nautical publications
	 */
	@Override
	public java.util.List<com.nho.service.model.NauticalPublication>
		getNauticalPublications(int start, int end) {

		return _nauticalPublicationLocalService.getNauticalPublications(
			start, end);
	}

	/**
	 * Returns the number of nautical publications.
	 *
	 * @return the number of nautical publications
	 */
	@Override
	public int getNauticalPublicationsCount() {
		return _nauticalPublicationLocalService.getNauticalPublicationsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _nauticalPublicationLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _nauticalPublicationLocalService.getPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Updates the nautical publication in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect NauticalPublicationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param nauticalPublication the nautical publication
	 * @return the nautical publication that was updated
	 */
	@Override
	public com.nho.service.model.NauticalPublication updateNauticalPublication(
		com.nho.service.model.NauticalPublication nauticalPublication) {

		return _nauticalPublicationLocalService.updateNauticalPublication(
			nauticalPublication);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _nauticalPublicationLocalService.getBasePersistence();
	}

	@Override
	public NauticalPublicationLocalService getWrappedService() {
		return _nauticalPublicationLocalService;
	}

	@Override
	public void setWrappedService(
		NauticalPublicationLocalService nauticalPublicationLocalService) {

		_nauticalPublicationLocalService = nauticalPublicationLocalService;
	}

	private NauticalPublicationLocalService _nauticalPublicationLocalService;

}