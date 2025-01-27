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

import com.nho.service.model.IndiaWinsNavtexAdd;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IndiaWinsNavtexAdd. This utility wraps
 * <code>com.nho.service.service.impl.IndiaWinsNavtexAddLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAddLocalService
 * @generated
 */
public class IndiaWinsNavtexAddLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsNavtexAddLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the india wins navtex add to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was added
	 */
	public static IndiaWinsNavtexAdd addIndiaWinsNavtexAdd(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return getService().addIndiaWinsNavtexAdd(indiaWinsNavtexAdd);
	}

	/**
	 * Creates a new india wins navtex add with the primary key. Does not add the india wins navtex add to the database.
	 *
	 * @param indiaWinsNavtexAddId the primary key for the new india wins navtex add
	 * @return the new india wins navtex add
	 */
	public static IndiaWinsNavtexAdd createIndiaWinsNavtexAdd(
		long indiaWinsNavtexAddId) {

		return getService().createIndiaWinsNavtexAdd(indiaWinsNavtexAddId);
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
	 * Deletes the india wins navtex add from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was removed
	 */
	public static IndiaWinsNavtexAdd deleteIndiaWinsNavtexAdd(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return getService().deleteIndiaWinsNavtexAdd(indiaWinsNavtexAdd);
	}

	/**
	 * Deletes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws PortalException if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd deleteIndiaWinsNavtexAdd(
			long indiaWinsNavtexAddId)
		throws PortalException {

		return getService().deleteIndiaWinsNavtexAdd(indiaWinsNavtexAddId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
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

	public static IndiaWinsNavtexAdd fetchIndiaWinsNavtexAdd(
		long indiaWinsNavtexAddId) {

		return getService().fetchIndiaWinsNavtexAdd(indiaWinsNavtexAddId);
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
	 * Returns the india wins navtex add with the primary key.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws PortalException if a india wins navtex add with the primary key could not be found
	 */
	public static IndiaWinsNavtexAdd getIndiaWinsNavtexAdd(
			long indiaWinsNavtexAddId)
		throws PortalException {

		return getService().getIndiaWinsNavtexAdd(indiaWinsNavtexAddId);
	}

	/**
	 * Returns a range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of india wins navtex adds
	 */
	public static List<IndiaWinsNavtexAdd> getIndiaWinsNavtexAdds(
		int start, int end) {

		return getService().getIndiaWinsNavtexAdds(start, end);
	}

	/**
	 * Returns the number of india wins navtex adds.
	 *
	 * @return the number of india wins navtex adds
	 */
	public static int getIndiaWinsNavtexAddsCount() {
		return getService().getIndiaWinsNavtexAddsCount();
	}

	public static List<IndiaWinsNavtexAdd> getlatitude_longitude(
		long indiaWinsNavtexId) {

		return getService().getlatitude_longitude(indiaWinsNavtexId);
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

	public static void removeAllByIndiaWinsNavtexId(long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		getService().removeAllByIndiaWinsNavtexId(indiaWinsNavtexId);
	}

	public static IndiaWinsNavtexAdd removeLatitude_longitude(
			long indiaWinsNavtexId)
		throws com.nho.service.exception.NoSuchIndiaWinsNavtexAddException {

		return getService().removeLatitude_longitude(indiaWinsNavtexId);
	}

	public static void removeMultipleLatitude_longitude(
		List<Long> indiaWinsNavtexIds) {

		getService().removeMultipleLatitude_longitude(indiaWinsNavtexIds);
	}

	/**
	 * Updates the india wins navtex add in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavtexAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 * @return the india wins navtex add that was updated
	 */
	public static IndiaWinsNavtexAdd updateIndiaWinsNavtexAdd(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return getService().updateIndiaWinsNavtexAdd(indiaWinsNavtexAdd);
	}

	public static IndiaWinsNavtexAddLocalService getService() {
		return _service;
	}

	public static void setService(IndiaWinsNavtexAddLocalService service) {
		_service = service;
	}

	private static volatile IndiaWinsNavtexAddLocalService _service;

}