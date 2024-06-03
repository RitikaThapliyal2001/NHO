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

import com.nho.service.model.IndiaWinsNavtex;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IndiaWinsNavtex. This utility wraps
 * <code>com.nho.service.service.impl.IndiaWinsNavtexLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexLocalService
 * @generated
 */
public class IndiaWinsNavtexLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsNavtexLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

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
	public static IndiaWinsNavtex addIndiaWinsNavtex(
		IndiaWinsNavtex indiaWinsNavtex) {

		return getService().addIndiaWinsNavtex(indiaWinsNavtex);
	}

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	public static IndiaWinsNavtex createIndiaWinsNavtex(
		long indiaWinsNavtexId) {

		return getService().createIndiaWinsNavtex(indiaWinsNavtexId);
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
	 * Deletes the india wins navtex from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 * @return the india wins navtex that was removed
	 */
	public static IndiaWinsNavtex deleteIndiaWinsNavtex(
		IndiaWinsNavtex indiaWinsNavtex) {

		return getService().deleteIndiaWinsNavtex(indiaWinsNavtex);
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
	public static IndiaWinsNavtex deleteIndiaWinsNavtex(long indiaWinsNavtexId)
		throws PortalException {

		return getService().deleteIndiaWinsNavtex(indiaWinsNavtexId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexModelImpl</code>.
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

	public static IndiaWinsNavtex fetchIndiaWinsNavtex(long indiaWinsNavtexId) {
		return getService().fetchIndiaWinsNavtex(indiaWinsNavtexId);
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

	public static List<IndiaWinsNavtex> getIndiaWinNavtex(String status) {
		return getService().getIndiaWinNavtex(status);
	}

	public static List<IndiaWinsNavtex> getIndiaWinNavtexData_byChartNum(
		String ChartNum) {

		return getService().getIndiaWinNavtexData_byChartNum(ChartNum);
	}

	public static List<IndiaWinsNavtex> getIndiaWinNavtexData_byStatus(
		String status) {

		return getService().getIndiaWinNavtexData_byStatus(status);
	}

	/**
	 * Returns the india wins navtex with the primary key.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws PortalException if a india wins navtex with the primary key could not be found
	 */
	public static IndiaWinsNavtex getIndiaWinsNavtex(long indiaWinsNavtexId)
		throws PortalException {

		return getService().getIndiaWinsNavtex(indiaWinsNavtexId);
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
	public static List<IndiaWinsNavtex> getIndiaWinsNavtexes(
		int start, int end) {

		return getService().getIndiaWinsNavtexes(start, end);
	}

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	public static int getIndiaWinsNavtexesCount() {
		return getService().getIndiaWinsNavtexesCount();
	}

	public static IndiaWinsNavtex getNavtexData_byChartNum(String ChartNum)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getService().getNavtexData_byChartNum(ChartNum);
	}

	public static IndiaWinsNavtex getNavtexData_byChartNumAndId(
			String ChartNum, long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexException {

		return getService().getNavtexData_byChartNumAndId(
			ChartNum, indiaWinsNavtexId);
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
	public static IndiaWinsNavtex updateIndiaWinsNavtex(
		IndiaWinsNavtex indiaWinsNavtex) {

		return getService().updateIndiaWinsNavtex(indiaWinsNavtex);
	}

	public static IndiaWinsNavtexLocalService getService() {
		return _service;
	}

	public static void setService(IndiaWinsNavtexLocalService service) {
		_service = service;
	}

	private static volatile IndiaWinsNavtexLocalService _service;

}