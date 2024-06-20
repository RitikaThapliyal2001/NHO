/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IntmMonthlyReportLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReportLocalService
 * @generated
 */
public class IntmMonthlyReportLocalServiceWrapper
	implements IntmMonthlyReportLocalService,
			   ServiceWrapper<IntmMonthlyReportLocalService> {

	public IntmMonthlyReportLocalServiceWrapper() {
		this(null);
	}

	public IntmMonthlyReportLocalServiceWrapper(
		IntmMonthlyReportLocalService intmMonthlyReportLocalService) {

		_intmMonthlyReportLocalService = intmMonthlyReportLocalService;
	}

	/**
	 * Adds the intm monthly report to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmMonthlyReportLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmMonthlyReport the intm monthly report
	 * @return the intm monthly report that was added
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport addIntmMonthlyReport(
		com.nho.service.model.IntmMonthlyReport intmMonthlyReport) {

		return _intmMonthlyReportLocalService.addIntmMonthlyReport(
			intmMonthlyReport);
	}

	/**
	 * Creates a new intm monthly report with the primary key. Does not add the intm monthly report to the database.
	 *
	 * @param intmMonthlyReportId the primary key for the new intm monthly report
	 * @return the new intm monthly report
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport createIntmMonthlyReport(
		long intmMonthlyReportId) {

		return _intmMonthlyReportLocalService.createIntmMonthlyReport(
			intmMonthlyReportId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmMonthlyReportLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the intm monthly report from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmMonthlyReportLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmMonthlyReport the intm monthly report
	 * @return the intm monthly report that was removed
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport deleteIntmMonthlyReport(
		com.nho.service.model.IntmMonthlyReport intmMonthlyReport) {

		return _intmMonthlyReportLocalService.deleteIntmMonthlyReport(
			intmMonthlyReport);
	}

	/**
	 * Deletes the intm monthly report with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmMonthlyReportLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report that was removed
	 * @throws PortalException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport deleteIntmMonthlyReport(
			long intmMonthlyReportId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmMonthlyReportLocalService.deleteIntmMonthlyReport(
			intmMonthlyReportId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmMonthlyReportLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _intmMonthlyReportLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _intmMonthlyReportLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _intmMonthlyReportLocalService.dynamicQuery();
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

		return _intmMonthlyReportLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmMonthlyReportModelImpl</code>.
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

		return _intmMonthlyReportLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmMonthlyReportModelImpl</code>.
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

		return _intmMonthlyReportLocalService.dynamicQuery(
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

		return _intmMonthlyReportLocalService.dynamicQueryCount(dynamicQuery);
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

		return _intmMonthlyReportLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IntmMonthlyReport fetchIntmMonthlyReport(
		long intmMonthlyReportId) {

		return _intmMonthlyReportLocalService.fetchIntmMonthlyReport(
			intmMonthlyReportId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _intmMonthlyReportLocalService.getActionableDynamicQuery();
	}

	@Override
	public java.util.List<String> getDistinctYears() {
		return _intmMonthlyReportLocalService.getDistinctYears();
	}

	@Override
	public java.util.List<String> getEditionsByYear(String year) {
		return _intmMonthlyReportLocalService.getEditionsByYear(year);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _intmMonthlyReportLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the intm monthly report with the primary key.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws PortalException if a intm monthly report with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport getIntmMonthlyReport(
			long intmMonthlyReportId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmMonthlyReportLocalService.getIntmMonthlyReport(
			intmMonthlyReportId);
	}

	/**
	 * Returns a range of all the intm monthly reports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmMonthlyReportModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm monthly reports
	 * @param end the upper bound of the range of intm monthly reports (not inclusive)
	 * @return the range of intm monthly reports
	 */
	@Override
	public java.util.List<com.nho.service.model.IntmMonthlyReport>
		getIntmMonthlyReports(int start, int end) {

		return _intmMonthlyReportLocalService.getIntmMonthlyReports(start, end);
	}

	/**
	 * Returns the number of intm monthly reports.
	 *
	 * @return the number of intm monthly reports
	 */
	@Override
	public int getIntmMonthlyReportsCount() {
		return _intmMonthlyReportLocalService.getIntmMonthlyReportsCount();
	}

	@Override
	public long getIntmMonthReportIdByYearEdition(String year, String edition) {
		return _intmMonthlyReportLocalService.getIntmMonthReportIdByYearEdition(
			year, edition);
	}

	@Override
	public java.util.List<com.nho.service.model.IntmMonthlyReport>
		getIntMonthlyReportData_byStatus(String status) {

		return _intmMonthlyReportLocalService.getIntMonthlyReportData_byStatus(
			status);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _intmMonthlyReportLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _intmMonthlyReportLocalService.getPersistedModel(primaryKeyObj);
	}

	@Override
	public java.util.List<com.nho.service.model.IntmMonthlyReport>
		getSearchResultsByYear(String year) {

		return _intmMonthlyReportLocalService.getSearchResultsByYear(year);
	}

	/**
	 * Updates the intm monthly report in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmMonthlyReportLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmMonthlyReport the intm monthly report
	 * @return the intm monthly report that was updated
	 */
	@Override
	public com.nho.service.model.IntmMonthlyReport updateIntmMonthlyReport(
		com.nho.service.model.IntmMonthlyReport intmMonthlyReport) {

		return _intmMonthlyReportLocalService.updateIntmMonthlyReport(
			intmMonthlyReport);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _intmMonthlyReportLocalService.getBasePersistence();
	}

	@Override
	public IntmMonthlyReportLocalService getWrappedService() {
		return _intmMonthlyReportLocalService;
	}

	@Override
	public void setWrappedService(
		IntmMonthlyReportLocalService intmMonthlyReportLocalService) {

		_intmMonthlyReportLocalService = intmMonthlyReportLocalService;
	}

	private IntmMonthlyReportLocalService _intmMonthlyReportLocalService;

}