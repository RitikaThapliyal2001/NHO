/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiaWinsNavareaLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavareaLocalService
 * @generated
 */
public class IndiaWinsNavareaLocalServiceWrapper
	implements IndiaWinsNavareaLocalService,
			   ServiceWrapper<IndiaWinsNavareaLocalService> {

	public IndiaWinsNavareaLocalServiceWrapper() {
		this(null);
	}

	public IndiaWinsNavareaLocalServiceWrapper(
		IndiaWinsNavareaLocalService indiaWinsNavareaLocalService) {

		_indiaWinsNavareaLocalService = indiaWinsNavareaLocalService;
	}

	/**
	 * Adds the india wins navarea to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was added
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea addIndiaWinsNavarea(
		com.nho.service.model.IndiaWinsNavarea indiaWinsNavarea) {

		return _indiaWinsNavareaLocalService.addIndiaWinsNavarea(
			indiaWinsNavarea);
	}

	/**
	 * Creates a new india wins navarea with the primary key. Does not add the india wins navarea to the database.
	 *
	 * @param indiaWinsNavareaId the primary key for the new india wins navarea
	 * @return the new india wins navarea
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea createIndiaWinsNavarea(
		long indiaWinsNavareaId) {

		return _indiaWinsNavareaLocalService.createIndiaWinsNavarea(
			indiaWinsNavareaId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavareaLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the india wins navarea from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was removed
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea deleteIndiaWinsNavarea(
		com.nho.service.model.IndiaWinsNavarea indiaWinsNavarea) {

		return _indiaWinsNavareaLocalService.deleteIndiaWinsNavarea(
			indiaWinsNavarea);
	}

	/**
	 * Deletes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws PortalException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea deleteIndiaWinsNavarea(
			long indiaWinsNavareaId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavareaLocalService.deleteIndiaWinsNavarea(
			indiaWinsNavareaId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavareaLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiaWinsNavareaLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiaWinsNavareaLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiaWinsNavareaLocalService.dynamicQuery();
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

		return _indiaWinsNavareaLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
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

		return _indiaWinsNavareaLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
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

		return _indiaWinsNavareaLocalService.dynamicQuery(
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

		return _indiaWinsNavareaLocalService.dynamicQueryCount(dynamicQuery);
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

		return _indiaWinsNavareaLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavarea fetchIndiaWinsNavarea(
		long indiaWinsNavareaId) {

		return _indiaWinsNavareaLocalService.fetchIndiaWinsNavarea(
			indiaWinsNavareaId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiaWinsNavareaLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiaWinsNavareaLocalService.
			getIndexableActionableDynamicQuery();
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavarea>
		getIndiaWinNavarea(String status) {

		return _indiaWinsNavareaLocalService.getIndiaWinNavarea(status);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavarea>
		getIndiaWinNavareaData_byChartNum(String ChartNum) {

		return _indiaWinsNavareaLocalService.getIndiaWinNavareaData_byChartNum(
			ChartNum);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavarea>
		getIndiaWinNavareaData_byStatus(String status) {

		return _indiaWinsNavareaLocalService.getIndiaWinNavareaData_byStatus(
			status);
	}

	/**
	 * Returns the india wins navarea with the primary key.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws PortalException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea getIndiaWinsNavarea(
			long indiaWinsNavareaId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavareaLocalService.getIndiaWinsNavarea(
			indiaWinsNavareaId);
	}

	/**
	 * Returns a range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of india wins navareas
	 */
	@Override
	public java.util.List<com.nho.service.model.IndiaWinsNavarea>
		getIndiaWinsNavareas(int start, int end) {

		return _indiaWinsNavareaLocalService.getIndiaWinsNavareas(start, end);
	}

	/**
	 * Returns the number of india wins navareas.
	 *
	 * @return the number of india wins navareas
	 */
	@Override
	public int getIndiaWinsNavareasCount() {
		return _indiaWinsNavareaLocalService.getIndiaWinsNavareasCount();
	}

	@Override
	public com.nho.service.model.IndiaWinsNavarea getNavareaData_byChartNum(
			String ChartNum)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return _indiaWinsNavareaLocalService.getNavareaData_byChartNum(
			ChartNum);
	}

	@Override
	public com.nho.service.model.IndiaWinsNavarea
			getNavareaData_byChartNumAndId(
				String ChartNum, long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavareaException {

		return _indiaWinsNavareaLocalService.getNavareaData_byChartNumAndId(
			ChartNum, indiaWinsNavareaId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsNavareaLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsNavareaLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the india wins navarea in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was updated
	 */
	@Override
	public com.nho.service.model.IndiaWinsNavarea updateIndiaWinsNavarea(
		com.nho.service.model.IndiaWinsNavarea indiaWinsNavarea) {

		return _indiaWinsNavareaLocalService.updateIndiaWinsNavarea(
			indiaWinsNavarea);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiaWinsNavareaLocalService.getBasePersistence();
	}

	@Override
	public IndiaWinsNavareaLocalService getWrappedService() {
		return _indiaWinsNavareaLocalService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsNavareaLocalService indiaWinsNavareaLocalService) {

		_indiaWinsNavareaLocalService = indiaWinsNavareaLocalService;
	}

	private IndiaWinsNavareaLocalService _indiaWinsNavareaLocalService;

}