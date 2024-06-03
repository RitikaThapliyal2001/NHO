/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiaWinsNavtexLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexLocalService
 * @generated
 */
public class IndiaWinsNavtexLocalServiceWrapper
	implements IndiaWinsNavtexLocalService,
			   ServiceWrapper<IndiaWinsNavtexLocalService> {

	public IndiaWinsNavtexLocalServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavtexLocalServiceWrapper(
		IndiaWinsNavtexLocalService indiaWinsNavtexLocalService) {

		_indiaWinsNavtexLocalService = indiaWinsNavtexLocalService;
	}

	/**
	 * Adds the india wins navtex to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 * @return the india wins navtex that was added
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex addIndiaWinsNavtex(
		com.nho.service.model.IndiaWinsNavtex indiaWinsNavtex) {

		return _indiaWinsNavtexLocalService.addIndiaWinsNavtex(indiaWinsNavtex);
	}

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex createIndiaWinsNavtex(
		long indiaWinsNavtexId) {

		return _indiaWinsNavtexLocalService.createIndiaWinsNavtex(
			indiaWinsNavtexId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the india wins navtex from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 * @return the india wins navtex that was removed
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex deleteIndiaWinsNavtex(
		com.nho.service.model.IndiaWinsNavtex indiaWinsNavtex) {

		return _indiaWinsNavtexLocalService.deleteIndiaWinsNavtex(
			indiaWinsNavtex);
	}

	/**
	 * Deletes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws PortalException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex deleteIndiaWinsNavtex(
			long indiaWinsNavtexId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexLocalService.deleteIndiaWinsNavtex(
			indiaWinsNavtexId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiaWinsNavtexLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiaWinsNavtexLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiaWinsNavtexLocalService.dynamicQuery();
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

		return _indiaWinsNavtexLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexModelImpl</code>.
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

		return _indiaWinsNavtexLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexModelImpl</code>.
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

		return _indiaWinsNavtexLocalService.dynamicQuery(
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

		return _indiaWinsNavtexLocalService.dynamicQueryCount(dynamicQuery);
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

		return _indiaWinsNavtexLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavtex fetchIndiaWinsNavtex(
		long indiaWinsNavtexId) {

		return _indiaWinsNavtexLocalService.fetchIndiaWinsNavtex(
			indiaWinsNavtexId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiaWinsNavtexLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiaWinsNavtexLocalService.
			getIndexableActionableDynamicQuery();
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtex>
		getIndiaWinNavtex(String status) {

		return _indiaWinsNavtexLocalService.getIndiaWinNavtex(status);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtex>
		getIndiaWinNavtexData_byChartNum(String ChartNum) {

		return _indiaWinsNavtexLocalService.getIndiaWinNavtexData_byChartNum(
			ChartNum);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtex>
		getIndiaWinNavtexData_byStatus(String status) {

		return _indiaWinsNavtexLocalService.getIndiaWinNavtexData_byStatus(
			status);
	}

	/**
	 * Returns the india wins navtex with the primary key.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws PortalException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex getIndiaWinsNavtex(
			long indiaWinsNavtexId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexLocalService.getIndiaWinsNavtex(
			indiaWinsNavtexId);
	}

	/**
	 * Returns a range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of india wins navtexes
	 */
	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavtex>
		getIndiaWinsNavtexes(int start, int end) {

		return _indiaWinsNavtexLocalService.getIndiaWinsNavtexes(start, end);
	}

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	@Override
	public int getIndiaWinsNavtexesCount() {
		return _indiaWinsNavtexLocalService.getIndiaWinsNavtexesCount();
	}

	@Override
	public com.nho.service.model.IndiaWinsNavtex getNavtexData_byChartNum(
			String ChartNum)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return _indiaWinsNavtexLocalService.getNavtexData_byChartNum(ChartNum);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavtex getNavtexData_byChartNumAndId(
			String ChartNum, long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return _indiaWinsNavtexLocalService.getNavtexData_byChartNumAndId(
			ChartNum, indiaWinsNavtexId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavtexLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavtexLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the india wins navtex in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 * @return the india wins navtex that was updated
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavtex updateIndiaWinsNavtex(
		com.nho.service.model.IndiaWinsNavtex indiaWinsNavtex) {

		return _indiaWinsNavtexLocalService.updateIndiaWinsNavtex(
			indiaWinsNavtex);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiaWinsNavtexLocalService.getBasePersistence();
	}

	@Override
	public IndiaWinsNavtexLocalService getWrappedService() {
		return _indiaWinsNavtexLocalService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavtexLocalService indiaWinsNavtexLocalService) {

		_indiaWinsNavtexLocalService = indiaWinsNavtexLocalService;
	}

	private IndiaWinsNavtexLocalService _indiaWinsNavtexLocalService;

}