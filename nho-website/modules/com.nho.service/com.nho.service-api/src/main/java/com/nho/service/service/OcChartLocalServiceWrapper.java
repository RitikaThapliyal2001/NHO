/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link OcChartLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OcChartLocalService
 * @generated
 */
public class OcChartLocalServiceWrapper
	implements OcChartLocalService, ServiceWrapper<OcChartLocalService> {

	public OcChartLocalServiceWrapper() {
		this(null);
	}

	public OcChartLocalServiceWrapper(OcChartLocalService ocChartLocalService) {
		_ocChartLocalService = ocChartLocalService;
	}

	/**
	 * Adds the oc chart to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcChartLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocChart the oc chart
	 * @return the oc chart that was added
	 */
	@Override
	public com.nho.service.model.OcChart addOcChart(
		com.nho.service.model.OcChart ocChart) {

		return _ocChartLocalService.addOcChart(ocChart);
	}

	/**
	 * Creates a new oc chart with the primary key. Does not add the oc chart to the database.
	 *
	 * @param ocChartId the primary key for the new oc chart
	 * @return the new oc chart
	 */
	@Override
	public com.nho.service.model.OcChart createOcChart(long ocChartId) {
		return _ocChartLocalService.createOcChart(ocChartId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocChartLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the oc chart with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcChartLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart that was removed
	 * @throws PortalException if a oc chart with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.OcChart deleteOcChart(long ocChartId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocChartLocalService.deleteOcChart(ocChartId);
	}

	/**
	 * Deletes the oc chart from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcChartLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocChart the oc chart
	 * @return the oc chart that was removed
	 */
	@Override
	public com.nho.service.model.OcChart deleteOcChart(
		com.nho.service.model.OcChart ocChart) {

		return _ocChartLocalService.deleteOcChart(ocChart);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocChartLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _ocChartLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _ocChartLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _ocChartLocalService.dynamicQuery();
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

		return _ocChartLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcChartModelImpl</code>.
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

		return _ocChartLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcChartModelImpl</code>.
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

		return _ocChartLocalService.dynamicQuery(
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

		return _ocChartLocalService.dynamicQueryCount(dynamicQuery);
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

		return _ocChartLocalService.dynamicQueryCount(dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.OcChart fetchOcChart(long ocChartId) {
		return _ocChartLocalService.fetchOcChart(ocChartId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _ocChartLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _ocChartLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the oc chart with the primary key.
	 *
	 * @param ocChartId the primary key of the oc chart
	 * @return the oc chart
	 * @throws PortalException if a oc chart with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.OcChart getOcChart(long ocChartId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocChartLocalService.getOcChart(ocChartId);
	}

	@Override
	public java.util.List<com.nho.service.model.OcChart>
		getOcChartData_byStatus(String status) {

		return _ocChartLocalService.getOcChartData_byStatus(status);
	}

	/**
	 * Returns a range of all the oc charts.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcChartModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc charts
	 * @param end the upper bound of the range of oc charts (not inclusive)
	 * @return the range of oc charts
	 */
	@Override
	public java.util.List<com.nho.service.model.OcChart> getOcCharts(
		int start, int end) {

		return _ocChartLocalService.getOcCharts(start, end);
	}

	/**
	 * Returns the number of oc charts.
	 *
	 * @return the number of oc charts
	 */
	@Override
	public int getOcChartsCount() {
		return _ocChartLocalService.getOcChartsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _ocChartLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocChartLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the oc chart in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcChartLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocChart the oc chart
	 * @return the oc chart that was updated
	 */
	@Override
	public com.nho.service.model.OcChart updateOcChart(
		com.nho.service.model.OcChart ocChart) {

		return _ocChartLocalService.updateOcChart(ocChart);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _ocChartLocalService.getBasePersistence();
	}

	@Override
	public OcChartLocalService getWrappedService() {
		return _ocChartLocalService;
	}

	@Override
	public void setWrappedService(OcChartLocalService ocChartLocalService) {
		_ocChartLocalService = ocChartLocalService;
	}

	private OcChartLocalService _ocChartLocalService;

}