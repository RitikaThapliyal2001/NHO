/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IntmMonthlyReport;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IntmMonthlyReport. This utility wraps
 * <code>com.nho.service.service.impl.IntmMonthlyReportLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReportLocalService
 * @generated
 */
public class IntmMonthlyReportLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IntmMonthlyReportLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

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
	public static IntmMonthlyReport addIntmMonthlyReport(
		IntmMonthlyReport intmMonthlyReport) {

		return getService().addIntmMonthlyReport(intmMonthlyReport);
	}

	/**
	 * Creates a new intm monthly report with the primary key. Does not add the intm monthly report to the database.
	 *
	 * @param intmMonthlyReportId the primary key for the new intm monthly report
	 * @return the new intm monthly report
	 */
	public static IntmMonthlyReport createIntmMonthlyReport(
		long intmMonthlyReportId) {

		return getService().createIntmMonthlyReport(intmMonthlyReportId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel createPersistedModel(
			Serializable primaryKeyObj)
		throws PortalException {

		return getService().createPersistedModel(primaryKeyObj);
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
	public static IntmMonthlyReport deleteIntmMonthlyReport(
		IntmMonthlyReport intmMonthlyReport) {

		return getService().deleteIntmMonthlyReport(intmMonthlyReport);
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
	public static IntmMonthlyReport deleteIntmMonthlyReport(
			long intmMonthlyReportId)
		throws PortalException {

		return getService().deleteIntmMonthlyReport(intmMonthlyReportId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel deletePersistedModel(
			PersistedModel persistedModel)
		throws PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	public static <T> T dslQuery(DSLQuery dslQuery) {
		return getService().dslQuery(dslQuery);
	}

	public static int dslQueryCount(DSLQuery dslQuery) {
		return getService().dslQueryCount(dslQuery);
	}

	public static DynamicQuery dynamicQuery() {
		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery) {
		return getService().dynamicQuery(dynamicQuery);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(DynamicQuery dynamicQuery) {
		return getService().dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static IntmMonthlyReport fetchIntmMonthlyReport(
		long intmMonthlyReportId) {

		return getService().fetchIntmMonthlyReport(intmMonthlyReportId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static List<String> getDistinctYears() {
		return getService().getDistinctYears();
	}

	public static List<String> getEditionsByYear(String year) {
		return getService().getEditionsByYear(year);
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the intm monthly report with the primary key.
	 *
	 * @param intmMonthlyReportId the primary key of the intm monthly report
	 * @return the intm monthly report
	 * @throws PortalException if a intm monthly report with the primary key could not be found
	 */
	public static IntmMonthlyReport getIntmMonthlyReport(
			long intmMonthlyReportId)
		throws PortalException {

		return getService().getIntmMonthlyReport(intmMonthlyReportId);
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
	public static List<IntmMonthlyReport> getIntmMonthlyReports(
		int start, int end) {

		return getService().getIntmMonthlyReports(start, end);
	}

	/**
	 * Returns the number of intm monthly reports.
	 *
	 * @return the number of intm monthly reports
	 */
	public static int getIntmMonthlyReportsCount() {
		return getService().getIntmMonthlyReportsCount();
	}

	public static long getIntmMonthReportIdByYearEdition(
		String year, String edition) {

		return getService().getIntmMonthReportIdByYearEdition(year, edition);
	}

	public static List<IntmMonthlyReport> getIntMonthlyReportData_byStatus(
		String status) {

		return getService().getIntMonthlyReportData_byStatus(status);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException {

		return getService().getPersistedModel(primaryKeyObj);
	}

	public static List<IntmMonthlyReport> getSearchResultsByYear(String year) {
		return getService().getSearchResultsByYear(year);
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
	public static IntmMonthlyReport updateIntmMonthlyReport(
		IntmMonthlyReport intmMonthlyReport) {

		return getService().updateIntmMonthlyReport(intmMonthlyReport);
	}

	public static IntmMonthlyReportLocalService getService() {
		return _service;
	}

	public static void setService(IntmMonthlyReportLocalService service) {
		_service = service;
	}

	private static volatile IntmMonthlyReportLocalService _service;

}