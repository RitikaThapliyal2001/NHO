/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link INTMChartsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see INTMChartsLocalService
 * @generated
 */
public class INTMChartsLocalServiceWrapper
	implements INTMChartsLocalService, ServiceWrapper<INTMChartsLocalService> {

	public INTMChartsLocalServiceWrapper() {
		this(null);
	}

	public INTMChartsLocalServiceWrapper(
		INTMChartsLocalService intmChartsLocalService) {

		_intmChartsLocalService = intmChartsLocalService;
	}

	/**
	 * Adds the intm charts to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect INTMChartsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmCharts the intm charts
	 * @return the intm charts that was added
	 */
	@Override
	public com.nho.service.model.INTMCharts addINTMCharts(
		com.nho.service.model.INTMCharts intmCharts) {

		return _intmChartsLocalService.addINTMCharts(intmCharts);
	}

	/**
	 * Creates a new intm charts with the primary key. Does not add the intm charts to the database.
	 *
	 * @param intmChartsId the primary key for the new intm charts
	 * @return the new intm charts
	 */
	@Override
	public com.nho.service.model.INTMCharts createINTMCharts(
		long intmChartsId) {

		return _intmChartsLocalService.createINTMCharts(intmChartsId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartsLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the intm charts from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect INTMChartsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmCharts the intm charts
	 * @return the intm charts that was removed
	 */
	@Override
	public com.nho.service.model.INTMCharts deleteINTMCharts(
		com.nho.service.model.INTMCharts intmCharts) {

		return _intmChartsLocalService.deleteINTMCharts(intmCharts);
	}

	/**
	 * Deletes the intm charts with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect INTMChartsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts that was removed
	 * @throws PortalException if a intm charts with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.INTMCharts deleteINTMCharts(long intmChartsId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartsLocalService.deleteINTMCharts(intmChartsId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartsLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _intmChartsLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _intmChartsLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _intmChartsLocalService.dynamicQuery();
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

		return _intmChartsLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.INTMChartsModelImpl</code>.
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

		return _intmChartsLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.INTMChartsModelImpl</code>.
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

		return _intmChartsLocalService.dynamicQuery(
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

		return _intmChartsLocalService.dynamicQueryCount(dynamicQuery);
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

		return _intmChartsLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.INTMCharts fetchINTMCharts(long intmChartsId) {
		return _intmChartsLocalService.fetchINTMCharts(intmChartsId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _intmChartsLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _intmChartsLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the intm charts with the primary key.
	 *
	 * @param intmChartsId the primary key of the intm charts
	 * @return the intm charts
	 * @throws PortalException if a intm charts with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.INTMCharts getINTMCharts(long intmChartsId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartsLocalService.getINTMCharts(intmChartsId);
	}

	/**
	 * Returns a range of all the intm chartses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.INTMChartsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm chartses
	 * @param end the upper bound of the range of intm chartses (not inclusive)
	 * @return the range of intm chartses
	 */
	@Override
	public java.util.List<com.nho.service.model.INTMCharts> getINTMChartses(
		int start, int end) {

		return _intmChartsLocalService.getINTMChartses(start, end);
	}

	/**
	 * Returns the number of intm chartses.
	 *
	 * @return the number of intm chartses
	 */
	@Override
	public int getINTMChartsesCount() {
		return _intmChartsLocalService.getINTMChartsesCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmChartsLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmChartsLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the intm charts in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect INTMChartsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmCharts the intm charts
	 * @return the intm charts that was updated
	 */
	@Override
	public com.nho.service.model.INTMCharts updateINTMCharts(
		com.nho.service.model.INTMCharts intmCharts) {

		return _intmChartsLocalService.updateINTMCharts(intmCharts);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _intmChartsLocalService.getBasePersistence();
	}

	@Override
	public INTMChartsLocalService getWrappedService() {
		return _intmChartsLocalService;
	}

	@Override
	public void setWrappedService(
		INTMChartsLocalService intmChartsLocalService) {

		_intmChartsLocalService = intmChartsLocalService;
	}

	private INTMChartsLocalService _intmChartsLocalService;

}