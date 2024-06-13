/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IntmChartIntLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartIntLocalService
 * @generated
 */
public class IntmChartIntLocalServiceWrapper
	implements IntmChartIntLocalService,
			   ServiceWrapper<IntmChartIntLocalService> {

	public IntmChartIntLocalServiceWrapper() {
		this(null);
	}

	public IntmChartIntLocalServiceWrapper(
		IntmChartIntLocalService intmChartIntLocalService) {

		_intmChartIntLocalService = intmChartIntLocalService;
	}

	/**
	 * Adds the intm chart int to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmChartIntLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmChartInt the intm chart int
	 * @return the intm chart int that was added
	 */
	@Override
	public com.nho.service.model.IntmChartInt addIntmChartInt(
		com.nho.service.model.IntmChartInt intmChartInt) {

		return _intmChartIntLocalService.addIntmChartInt(intmChartInt);
	}

	/**
	 * Creates a new intm chart int with the primary key. Does not add the intm chart int to the database.
	 *
	 * @param intmChartIntId the primary key for the new intm chart int
	 * @return the new intm chart int
	 */
	@Override
	public com.nho.service.model.IntmChartInt createIntmChartInt(
		long intmChartIntId) {

		return _intmChartIntLocalService.createIntmChartInt(intmChartIntId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartIntLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the intm chart int from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmChartIntLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmChartInt the intm chart int
	 * @return the intm chart int that was removed
	 */
	@Override
	public com.nho.service.model.IntmChartInt deleteIntmChartInt(
		com.nho.service.model.IntmChartInt intmChartInt) {

		return _intmChartIntLocalService.deleteIntmChartInt(intmChartInt);
	}

	/**
	 * Deletes the intm chart int with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmChartIntLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int that was removed
	 * @throws PortalException if a intm chart int with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IntmChartInt deleteIntmChartInt(
			long intmChartIntId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartIntLocalService.deleteIntmChartInt(intmChartIntId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartIntLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _intmChartIntLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _intmChartIntLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _intmChartIntLocalService.dynamicQuery();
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

		return _intmChartIntLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmChartIntModelImpl</code>.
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

		return _intmChartIntLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmChartIntModelImpl</code>.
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

		return _intmChartIntLocalService.dynamicQuery(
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

		return _intmChartIntLocalService.dynamicQueryCount(dynamicQuery);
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

		return _intmChartIntLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IntmChartInt fetchIntmChartInt(
		long intmChartIntId) {

		return _intmChartIntLocalService.fetchIntmChartInt(intmChartIntId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _intmChartIntLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _intmChartIntLocalService.getIndexableActionableDynamicQuery();
	}

	@Override
	public com.nho.service.model.IntmChartInt getIntChartData_byChartNumber(
			String chartNum)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return _intmChartIntLocalService.getIntChartData_byChartNumber(
			chartNum);
	}

	@Override
	public com.nho.service.model.IntmChartInt
			getIntChartData_byChartNumberStatus(String chartNum)
		throws com.nho.service.exception.NoSuchIntmChartIntException {

		return _intmChartIntLocalService.getIntChartData_byChartNumberStatus(
			chartNum);
	}

	@Override
	public java.util.List<com.nho.service.model.IntmChartInt>
		getIntChartData_byStatus(String status) {

		return _intmChartIntLocalService.getIntChartData_byStatus(status);
	}

	/**
	 * Returns the intm chart int with the primary key.
	 *
	 * @param intmChartIntId the primary key of the intm chart int
	 * @return the intm chart int
	 * @throws PortalException if a intm chart int with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IntmChartInt getIntmChartInt(
			long intmChartIntId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartIntLocalService.getIntmChartInt(intmChartIntId);
	}

	/**
	 * Returns a range of all the intm chart ints.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmChartIntModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chart ints
	 * @param end the upper bound of the range of intm chart ints (not inclusive)
	 * @return the range of intm chart ints
	 */
	@Override
	public java.util.List<com.nho.service.model.IntmChartInt> getIntmChartInts(
		int start, int end) {

		return _intmChartIntLocalService.getIntmChartInts(start, end);
	}

	/**
	 * Returns the number of intm chart ints.
	 *
	 * @return the number of intm chart ints
	 */
	@Override
	public int getIntmChartIntsCount() {
		return _intmChartIntLocalService.getIntmChartIntsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmChartIntLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartIntLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the intm chart int in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmChartIntLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmChartInt the intm chart int
	 * @return the intm chart int that was updated
	 */
	@Override
	public com.nho.service.model.IntmChartInt updateIntmChartInt(
		com.nho.service.model.IntmChartInt intmChartInt) {

		return _intmChartIntLocalService.updateIntmChartInt(intmChartInt);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _intmChartIntLocalService.getBasePersistence();
	}

	@Override
	public IntmChartIntLocalService getWrappedService() {
		return _intmChartIntLocalService;
	}

	@Override
	public void setWrappedService(
		IntmChartIntLocalService intmChartIntLocalService) {

		_intmChartIntLocalService = intmChartIntLocalService;
	}

	private IntmChartIntLocalService _intmChartIntLocalService;

}