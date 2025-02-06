/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiaWinsTAndPNoticeAddLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddLocalService
 * @generated
 */
public class IndiaWinsTAndPNoticeAddLocalServiceWrapper
	implements IndiaWinsTAndPNoticeAddLocalService,
			   ServiceWrapper<IndiaWinsTAndPNoticeAddLocalService> {

	public IndiaWinsTAndPNoticeAddLocalServiceWrapper() {
		this(null);
	}

	public IndiaWinsTAndPNoticeAddLocalServiceWrapper(
		IndiaWinsTAndPNoticeAddLocalService
			indiaWinsTAndPNoticeAddLocalService) {

		_indiaWinsTAndPNoticeAddLocalService =
			indiaWinsTAndPNoticeAddLocalService;
	}

	/**
	 * Adds the india wins t and p notice add to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was added
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
		addIndiaWinsTAndPNoticeAdd(
			com.nho.service.model.IndiaWinsTAndPNoticeAdd
				indiaWinsTAndPNoticeAdd) {

		return _indiaWinsTAndPNoticeAddLocalService.addIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
		createIndiaWinsTAndPNoticeAdd(long indiaWinsTAndPNoticeAddId) {

		return _indiaWinsTAndPNoticeAddLocalService.
			createIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticeAddLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the india wins t and p notice add from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
		deleteIndiaWinsTAndPNoticeAdd(
			com.nho.service.model.IndiaWinsTAndPNoticeAdd
				indiaWinsTAndPNoticeAdd) {

		return _indiaWinsTAndPNoticeAddLocalService.
			deleteIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Deletes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws PortalException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
			deleteIndiaWinsTAndPNoticeAdd(long indiaWinsTAndPNoticeAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticeAddLocalService.
			deleteIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticeAddLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiaWinsTAndPNoticeAddLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiaWinsTAndPNoticeAddLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiaWinsTAndPNoticeAddLocalService.dynamicQuery();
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

		return _indiaWinsTAndPNoticeAddLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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

		return _indiaWinsTAndPNoticeAddLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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

		return _indiaWinsTAndPNoticeAddLocalService.dynamicQuery(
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

		return _indiaWinsTAndPNoticeAddLocalService.dynamicQueryCount(
			dynamicQuery);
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

		return _indiaWinsTAndPNoticeAddLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
		fetchIndiaWinsTAndPNoticeAdd(long indiaWinsTAndPNoticeAddId) {

		return _indiaWinsTAndPNoticeAddLocalService.
			fetchIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAddId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiaWinsTAndPNoticeAddLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiaWinsTAndPNoticeAddLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the india wins t and p notice add with the primary key.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws PortalException if a india wins t and p notice add with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
			getIndiaWinsTAndPNoticeAdd(long indiaWinsTAndPNoticeAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticeAddLocalService.getIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns a range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of india wins t and p notice adds
	 */
	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNoticeAdd>
		getIndiaWinsTAndPNoticeAdds(int start, int end) {

		return _indiaWinsTAndPNoticeAddLocalService.getIndiaWinsTAndPNoticeAdds(
			start, end);
	}

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
	 */
	@Override
	public int getIndiaWinsTAndPNoticeAddsCount() {
		return _indiaWinsTAndPNoticeAddLocalService.
			getIndiaWinsTAndPNoticeAddsCount();
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNoticeAdd>
		getlatitude_longitude(long indiaWinsTAndPNoticesId) {

		return _indiaWinsTAndPNoticeAddLocalService.getlatitude_longitude(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsTAndPNoticeAddLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticeAddLocalService.getPersistedModel(
			primaryKeyObj);
	}

	@Override
	public void removeAllByIndiaWinsTAndPNoticeAddId(
			long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		_indiaWinsTAndPNoticeAddLocalService.
			removeAllByIndiaWinsTAndPNoticeAddId(indiaWinsTAndPNoticesId);
	}

	/**
	 * Updates the india wins t and p notice add in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was updated
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNoticeAdd
		updateIndiaWinsTAndPNoticeAdd(
			com.nho.service.model.IndiaWinsTAndPNoticeAdd
				indiaWinsTAndPNoticeAdd) {

		return _indiaWinsTAndPNoticeAddLocalService.
			updateIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAdd);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiaWinsTAndPNoticeAddLocalService.getBasePersistence();
	}

	@Override
	public IndiaWinsTAndPNoticeAddLocalService getWrappedService() {
		return _indiaWinsTAndPNoticeAddLocalService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsTAndPNoticeAddLocalService
			indiaWinsTAndPNoticeAddLocalService) {

		_indiaWinsTAndPNoticeAddLocalService =
			indiaWinsTAndPNoticeAddLocalService;
	}

	private IndiaWinsTAndPNoticeAddLocalService
		_indiaWinsTAndPNoticeAddLocalService;

}