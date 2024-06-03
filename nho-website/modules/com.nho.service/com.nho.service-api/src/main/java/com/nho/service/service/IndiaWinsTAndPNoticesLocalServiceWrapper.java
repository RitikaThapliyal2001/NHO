/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiaWinsTAndPNoticesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticesLocalService
 * @generated
 */
public class IndiaWinsTAndPNoticesLocalServiceWrapper
	implements IndiaWinsTAndPNoticesLocalService,
			   ServiceWrapper<IndiaWinsTAndPNoticesLocalService> {

	public IndiaWinsTAndPNoticesLocalServiceWrapper() {
		this(null);
	}

	public IndiaWinsTAndPNoticesLocalServiceWrapper(
		IndiaWinsTAndPNoticesLocalService indiaWinsTAndPNoticesLocalService) {

		_indiaWinsTAndPNoticesLocalService = indiaWinsTAndPNoticesLocalService;
	}

	/**
	 * Adds the india wins t and p notices to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticesLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 * @return the india wins t and p notices that was added
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices addIndiaWinsTAndPNotices(
		com.nho.service.model.IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return _indiaWinsTAndPNoticesLocalService.addIndiaWinsTAndPNotices(
			indiaWinsTAndPNotices);
	}

	/**
	 * Creates a new india wins t and p notices with the primary key. Does not add the india wins t and p notices to the database.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key for the new india wins t and p notices
	 * @return the new india wins t and p notices
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
		createIndiaWinsTAndPNotices(long indiaWinsTAndPNoticesId) {

		return _indiaWinsTAndPNoticesLocalService.createIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticesLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the india wins t and p notices from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticesLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
		deleteIndiaWinsTAndPNotices(
			com.nho.service.model.IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return _indiaWinsTAndPNoticesLocalService.deleteIndiaWinsTAndPNotices(
			indiaWinsTAndPNotices);
	}

	/**
	 * Deletes the india wins t and p notices with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticesLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 * @throws PortalException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
			deleteIndiaWinsTAndPNotices(long indiaWinsTAndPNoticesId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticesLocalService.deleteIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticesLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiaWinsTAndPNoticesLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiaWinsTAndPNoticesLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiaWinsTAndPNoticesLocalService.dynamicQuery();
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

		return _indiaWinsTAndPNoticesLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl</code>.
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

		return _indiaWinsTAndPNoticesLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl</code>.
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

		return _indiaWinsTAndPNoticesLocalService.dynamicQuery(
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

		return _indiaWinsTAndPNoticesLocalService.dynamicQueryCount(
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

		return _indiaWinsTAndPNoticesLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
		fetchIndiaWinsTAndPNotices(long indiaWinsTAndPNoticesId) {

		return _indiaWinsTAndPNoticesLocalService.fetchIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiaWinsTAndPNoticesLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiaWinsTAndPNoticesLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the india wins t and p notices with the primary key.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws PortalException if a india wins t and p notices with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices getIndiaWinsTAndPNotices(
			long indiaWinsTAndPNoticesId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticesLocalService.getIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * Returns a range of all the india wins t and p noticeses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p noticeses
	 * @param end the upper bound of the range of india wins t and p noticeses (not inclusive)
	 * @return the range of india wins t and p noticeses
	 */
	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNotices>
		getIndiaWinsTAndPNoticeses(int start, int end) {

		return _indiaWinsTAndPNoticesLocalService.getIndiaWinsTAndPNoticeses(
			start, end);
	}

	/**
	 * Returns the number of india wins t and p noticeses.
	 *
	 * @return the number of india wins t and p noticeses
	 */
	@Override
	public int getIndiaWinsTAndPNoticesesCount() {
		return _indiaWinsTAndPNoticesLocalService.
			getIndiaWinsTAndPNoticesesCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiaWinsTAndPNoticesLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiaWinsTAndPNoticesLocalService.getPersistedModel(
			primaryKeyObj);
	}

	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices getTandPData_byChartNum(
			String ChartNum)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return _indiaWinsTAndPNoticesLocalService.getTandPData_byChartNum(
			ChartNum);
	}

	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
			getTandPData_byChartNumAndId(
				String ChartNum, long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return _indiaWinsTAndPNoticesLocalService.getTandPData_byChartNumAndId(
			ChartNum, indiaWinsTAndPNoticesId);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNotices>
		getTandPNoticeData_byChartNum(String ChartNum) {

		return _indiaWinsTAndPNoticesLocalService.getTandPNoticeData_byChartNum(
			ChartNum);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNotices>
		getTandPNoticeData_byStatus(String status) {

		return _indiaWinsTAndPNoticesLocalService.getTandPNoticeData_byStatus(
			status);
	}

	@Override
	public java.util.List<com.nho.service.model.IndiaWinsTAndPNotices>
		getTandPNotices(String status) {

		return _indiaWinsTAndPNoticesLocalService.getTandPNotices(status);
	}

	/**
	 * Updates the india wins t and p notices in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticesLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 * @return the india wins t and p notices that was updated
	 */
	@Override
	public com.nho.service.model.IndiaWinsTAndPNotices
		updateIndiaWinsTAndPNotices(
			com.nho.service.model.IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return _indiaWinsTAndPNoticesLocalService.updateIndiaWinsTAndPNotices(
			indiaWinsTAndPNotices);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiaWinsTAndPNoticesLocalService.getBasePersistence();
	}

	@Override
	public IndiaWinsTAndPNoticesLocalService getWrappedService() {
		return _indiaWinsTAndPNoticesLocalService;
	}

	@Override
	public void setWrappedService(
		IndiaWinsTAndPNoticesLocalService indiaWinsTAndPNoticesLocalService) {

		_indiaWinsTAndPNoticesLocalService = indiaWinsTAndPNoticesLocalService;
	}

	private IndiaWinsTAndPNoticesLocalService
		_indiaWinsTAndPNoticesLocalService;

}