/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiaWinsNavtexAddLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAddLocalService
 * @generated
 */
public class IndiaWinsNavtexAddLocalServiceWrapper
	implements IndiaWinsNavtexAddLocalService,
			   ServiceWrapper<IndiaWinsNavtexAddLocalService> {

	public IndiaWinsNavtexAddLocalServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavtexAddLocalServiceWrapper(
		IndiaWinsNavtexAddLocalService indiaWinsNavtexAddLocalService) {

		_indiaWinsNavtexAddLocalService = indiaWinsNavtexAddLocalService;
	}

	/**
	 * Adds the india wins navtex add to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was added
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd addIndiaWinsNavtexAdd(
		com.nho.service.model.IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return _indiaWinsNavtexAddLocalService.addIndiaWinsNavtexAdd(
			indiaWinsNavtexAdd);
	}

	/**
	 * Creates a new india wins navtex add with the primary key. Does not add the india wins navtex add to the database.
	 *
	 * @param indiaWinsNavtexAddId the primary key for the new india wins navtex add
	 * @return the new india wins navtex add
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd createIndiaWinsNavtexAdd(
		long indiaWinsNavtexAddId) {

		return _indiaWinsNavtexAddLocalService.createIndiaWinsNavtexAdd(
			indiaWinsNavtexAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexAddLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the india wins navtex add from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was removed
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd deleteIndiaWinsNavtexAdd(
		com.nho.service.model.IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return _indiaWinsNavtexAddLocalService.deleteIndiaWinsNavtexAdd(
			indiaWinsNavtexAdd);
	}

	/**
	 * Deletes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws PortalException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd deleteIndiaWinsNavtexAdd(
			long indiaWinsNavtexAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexAddLocalService.deleteIndiaWinsNavtexAdd(
			indiaWinsNavtexAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexAddLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiaWinsNavtexAddLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiaWinsNavtexAddLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiaWinsNavtexAddLocalService.dynamicQuery();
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

		return _indiaWinsNavtexAddLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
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

		return _indiaWinsNavtexAddLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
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

		return _indiaWinsNavtexAddLocalService.dynamicQuery(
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

		return _indiaWinsNavtexAddLocalService.dynamicQueryCount(dynamicQuery);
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

		return _indiaWinsNavtexAddLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd fetchIndiaWinsNavtexAdd(
		long indiaWinsNavtexAddId) {

		return _indiaWinsNavtexAddLocalService.fetchIndiaWinsNavtexAdd(
			indiaWinsNavtexAddId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiaWinsNavtexAddLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiaWinsNavtexAddLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the india wins navtex add with the primary key.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws PortalException if a india wins navtex add with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd getIndiaWinsNavtexAdd(
			long indiaWinsNavtexAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexAddLocalService.getIndiaWinsNavtexAdd(
			indiaWinsNavtexAddId);
	}

	/**
	 * Returns a range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of india wins navtex adds
	 */
	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtexAdd>
		getIndiaWinsNavtexAdds(int start, int end) {

		return _indiaWinsNavtexAddLocalService.getIndiaWinsNavtexAdds(
			start, end);
	}

	/**
	 * Returns the number of india wins navtex adds.
	 *
	 * @return the number of india wins navtex adds
	 */
	@Override
	public int getIndiaWinsNavtexAddsCount() {
		return _indiaWinsNavtexAddLocalService.getIndiaWinsNavtexAddsCount();
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtexAdd>
		getlatitude_longitude(long indiaWinsNavtexId) {

		return _indiaWinsNavtexAddLocalService.getlatitude_longitude(
			indiaWinsNavtexId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavtexAddLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexAddLocalService.getPersistedModel(primaryKeyObj);
	}

	@Override
	public void removeAllByIndiaWinsNavtexId(long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		_indiaWinsNavtexAddLocalService.removeAllByIndiaWinsNavtexId(
			indiaWinsNavtexId);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd removeLatitude_longitude(
			long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return _indiaWinsNavtexAddLocalService.removeLatitude_longitude(
			indiaWinsNavtexId);
	}

	@Override
	public void removeMultipleLatitude_longitude(
		java.util.List<Long> indiaWinsNavtexIds) {

		_indiaWinsNavtexAddLocalService.removeMultipleLatitude_longitude(
			indiaWinsNavtexIds);
	}

	/**
	 * Updates the india wins navtex add in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was updated
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtexAdd updateIndiaWinsNavtexAdd(
		com.nho.service.model.IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return _indiaWinsNavtexAddLocalService.updateIndiaWinsNavtexAdd(
			indiaWinsNavtexAdd);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiaWinsNavtexAddLocalService.getBasePersistence();
	}

	@Override
	public IndiaWinsNavtexAddLocalService getWrappedService() {
		return _indiaWinsNavtexAddLocalService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavtexAddLocalService indiaWinsNavtexAddLocalService) {

		_indiaWinsNavtexAddLocalService = indiaWinsNavtexAddLocalService;
	}

	private IndiaWinsNavtexAddLocalService _indiaWinsNavtexAddLocalService;

}