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

import com.nho.service.model.IntmSingleNotice;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IntmSingleNotice. This utility wraps
 * <code>com.nho.service.service.impl.IntmSingleNoticeLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNoticeLocalService
 * @generated
 */
public class IntmSingleNoticeLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IntmSingleNoticeLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the intm single notice to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmSingleNoticeLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmSingleNotice the intm single notice
	 * @return the intm single notice that was added
	 */
	public static IntmSingleNotice addIntmSingleNotice(
		IntmSingleNotice intmSingleNotice) {

		return getService().addIntmSingleNotice(intmSingleNotice);
	}

	/**
	 * Creates a new intm single notice with the primary key. Does not add the intm single notice to the database.
	 *
	 * @param intmSingleNoticeId the primary key for the new intm single notice
	 * @return the new intm single notice
	 */
	public static IntmSingleNotice createIntmSingleNotice(
		long intmSingleNoticeId) {

		return getService().createIntmSingleNotice(intmSingleNoticeId);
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
	 * Deletes the intm single notice from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmSingleNoticeLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmSingleNotice the intm single notice
	 * @return the intm single notice that was removed
	 */
	public static IntmSingleNotice deleteIntmSingleNotice(
		IntmSingleNotice intmSingleNotice) {

		return getService().deleteIntmSingleNotice(intmSingleNotice);
	}

	/**
	 * Deletes the intm single notice with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmSingleNoticeLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice that was removed
	 * @throws PortalException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice deleteIntmSingleNotice(
			long intmSingleNoticeId)
		throws PortalException {

		return getService().deleteIntmSingleNotice(intmSingleNoticeId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmSingleNoticeModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmSingleNoticeModelImpl</code>.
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

	public static IntmSingleNotice fetchIntmSingleNotice(
		long intmSingleNoticeId) {

		return getService().fetchIntmSingleNotice(intmSingleNoticeId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	public static List<IntmSingleNotice> getIntmData_byChartNum(
		String chartNum) {

		return getService().getIntmData_byChartNum(chartNum);
	}

	/**
	 * Returns the intm single notice with the primary key.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice
	 * @throws PortalException if a intm single notice with the primary key could not be found
	 */
	public static IntmSingleNotice getIntmSingleNotice(long intmSingleNoticeId)
		throws PortalException {

		return getService().getIntmSingleNotice(intmSingleNoticeId);
	}

	/**
	 * Returns a range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of intm single notices
	 */
	public static List<IntmSingleNotice> getIntmSingleNotices(
		int start, int end) {

		return getService().getIntmSingleNotices(start, end);
	}

	/**
	 * Returns the number of intm single notices.
	 *
	 * @return the number of intm single notices
	 */
	public static int getIntmSingleNoticesCount() {
		return getService().getIntmSingleNoticesCount();
	}

	public static List<IntmSingleNotice> getIntSingleNoticeData_byStatus(
		String status) {

		return getService().getIntSingleNoticeData_byStatus(status);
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

	public static com.liferay.portal.kernel.json.JSONArray
		getSearchResultsByCharNumber(String chartNumber) {

		return getService().getSearchResultsByCharNumber(chartNumber);
	}

	public static com.liferay.portal.kernel.json.JSONArray
		getSearchResultsByIntNumber(String intNumber) {

		return getService().getSearchResultsByIntNumber(intNumber);
	}

	public static com.liferay.portal.kernel.json.JSONArray
		getSearchResultsByNoticeAndYear(String noticeNumber, String year) {

		return getService().getSearchResultsByNoticeAndYear(noticeNumber, year);
	}

	/**
	 * Updates the intm single notice in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IntmSingleNoticeLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param intmSingleNotice the intm single notice
	 * @return the intm single notice that was updated
	 */
	public static IntmSingleNotice updateIntmSingleNotice(
		IntmSingleNotice intmSingleNotice) {

		return getService().updateIntmSingleNotice(intmSingleNotice);
	}

	public static IntmSingleNoticeLocalService getService() {
		return _service;
	}

	public static void setService(IntmSingleNoticeLocalService service) {
		_service = service;
	}

	private static volatile IntmSingleNoticeLocalService _service;

}