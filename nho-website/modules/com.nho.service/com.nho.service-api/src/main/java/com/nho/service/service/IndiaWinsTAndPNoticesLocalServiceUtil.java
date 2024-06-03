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

import com.nho.service.model.IndiaWinsTAndPNotices;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IndiaWinsTAndPNotices. This utility wraps
 * <code>com.nho.service.service.impl.IndiaWinsTAndPNoticesLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticesLocalService
 * @generated
 */
public class IndiaWinsTAndPNoticesLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsTAndPNoticesLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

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
	public static IndiaWinsTAndPNotices addIndiaWinsTAndPNotices(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return getService().addIndiaWinsTAndPNotices(indiaWinsTAndPNotices);
	}

	/**
	 * Creates a new india wins t and p notices with the primary key. Does not add the india wins t and p notices to the database.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key for the new india wins t and p notices
	 * @return the new india wins t and p notices
	 */
	public static IndiaWinsTAndPNotices createIndiaWinsTAndPNotices(
		long indiaWinsTAndPNoticesId) {

		return getService().createIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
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
	 * Deletes the india wins t and p notices from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticesLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNotices the india wins t and p notices
	 * @return the india wins t and p notices that was removed
	 */
	public static IndiaWinsTAndPNotices deleteIndiaWinsTAndPNotices(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return getService().deleteIndiaWinsTAndPNotices(indiaWinsTAndPNotices);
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
	public static IndiaWinsTAndPNotices deleteIndiaWinsTAndPNotices(
			long indiaWinsTAndPNoticesId)
		throws PortalException {

		return getService().deleteIndiaWinsTAndPNotices(
			indiaWinsTAndPNoticesId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticesModelImpl</code>.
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

	public static IndiaWinsTAndPNotices fetchIndiaWinsTAndPNotices(
		long indiaWinsTAndPNoticesId) {

		return getService().fetchIndiaWinsTAndPNotices(indiaWinsTAndPNoticesId);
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

	/**
	 * Returns the india wins t and p notices with the primary key.
	 *
	 * @param indiaWinsTAndPNoticesId the primary key of the india wins t and p notices
	 * @return the india wins t and p notices
	 * @throws PortalException if a india wins t and p notices with the primary key could not be found
	 */
	public static IndiaWinsTAndPNotices getIndiaWinsTAndPNotices(
			long indiaWinsTAndPNoticesId)
		throws PortalException {

		return getService().getIndiaWinsTAndPNotices(indiaWinsTAndPNoticesId);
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
	public static List<IndiaWinsTAndPNotices> getIndiaWinsTAndPNoticeses(
		int start, int end) {

		return getService().getIndiaWinsTAndPNoticeses(start, end);
	}

	/**
	 * Returns the number of india wins t and p noticeses.
	 *
	 * @return the number of india wins t and p noticeses
	 */
	public static int getIndiaWinsTAndPNoticesesCount() {
		return getService().getIndiaWinsTAndPNoticesesCount();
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

	public static IndiaWinsTAndPNotices getTandPData_byChartNum(String ChartNum)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getService().getTandPData_byChartNum(ChartNum);
	}

	public static IndiaWinsTAndPNotices getTandPData_byChartNumAndId(
			String ChartNum, long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiaWinsTAndPNoticesException {

		return getService().getTandPData_byChartNumAndId(
			ChartNum, indiaWinsTAndPNoticesId);
	}

	public static List<IndiaWinsTAndPNotices> getTandPNoticeData_byChartNum(
		String ChartNum) {

		return getService().getTandPNoticeData_byChartNum(ChartNum);
	}

	public static List<IndiaWinsTAndPNotices> getTandPNoticeData_byStatus(
		String status) {

		return getService().getTandPNoticeData_byStatus(status);
	}

	public static List<IndiaWinsTAndPNotices> getTandPNotices(String status) {
		return getService().getTandPNotices(status);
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
	public static IndiaWinsTAndPNotices updateIndiaWinsTAndPNotices(
		IndiaWinsTAndPNotices indiaWinsTAndPNotices) {

		return getService().updateIndiaWinsTAndPNotices(indiaWinsTAndPNotices);
	}

	public static IndiaWinsTAndPNoticesLocalService getService() {
		return _service;
	}

	public static void setService(IndiaWinsTAndPNoticesLocalService service) {
		_service = service;
	}

	private static volatile IndiaWinsTAndPNoticesLocalService _service;

}