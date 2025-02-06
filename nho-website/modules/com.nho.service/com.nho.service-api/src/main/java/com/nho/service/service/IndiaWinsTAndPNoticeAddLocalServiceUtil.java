/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.model.IndiaWinsTAndPNoticeAdd;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IndiaWinsTAndPNoticeAdd. This utility wraps
 * <code>com.nho.service.service.impl.IndiaWinsTAndPNoticeAddLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddLocalService
 * @generated
 */
public class IndiaWinsTAndPNoticeAddLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsTAndPNoticeAddLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the india wins t and p notice add to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was added
	 */
	public static IndiaWinsTAndPNoticeAdd addIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		return getService().addIndiaWinsTAndPNoticeAdd(indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	public static IndiaWinsTAndPNoticeAdd createIndiaWinsTAndPNoticeAdd(
		long indiaWinsTAndPNoticeAddId) {

		return getService().createIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAddId);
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
	 * Deletes the india wins t and p notice add from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 */
	public static IndiaWinsTAndPNoticeAdd deleteIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		return getService().deleteIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAdd);
	}

	/**
	 * Deletes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws PortalException if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd deleteIndiaWinsTAndPNoticeAdd(
			long indiaWinsTAndPNoticeAddId)
		throws PortalException {

		return getService().deleteIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAddId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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

	public static IndiaWinsTAndPNoticeAdd fetchIndiaWinsTAndPNoticeAdd(
		long indiaWinsTAndPNoticeAddId) {

		return getService().fetchIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAddId);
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
	 * Returns the india wins t and p notice add with the primary key.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws PortalException if a india wins t and p notice add with the primary key could not be found
	 */
	public static IndiaWinsTAndPNoticeAdd getIndiaWinsTAndPNoticeAdd(
			long indiaWinsTAndPNoticeAddId)
		throws PortalException {

		return getService().getIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAddId);
	}

	/**
	 * Returns a range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of india wins t and p notice adds
	 */
	public static List<IndiaWinsTAndPNoticeAdd> getIndiaWinsTAndPNoticeAdds(
		int start, int end) {

		return getService().getIndiaWinsTAndPNoticeAdds(start, end);
	}

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
	 */
	public static int getIndiaWinsTAndPNoticeAddsCount() {
		return getService().getIndiaWinsTAndPNoticeAddsCount();
	}

	public static List<IndiaWinsTAndPNoticeAdd> getlatitude_longitude(
		long indiaWinsTAndPNoticesId) {

		return getService().getlatitude_longitude(indiaWinsTAndPNoticesId);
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

	public static void removeAllByIndiaWinsTAndPNoticeAddId(
			long indiaWinsTAndPNoticesId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		getService().removeAllByIndiaWinsTAndPNoticeAddId(
			indiaWinsTAndPNoticesId);
	}

	/**
	 * Updates the india wins t and p notice add in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsTAndPNoticeAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 * @return the india wins t and p notice add that was updated
	 */
	public static IndiaWinsTAndPNoticeAdd updateIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

		return getService().updateIndiaWinsTAndPNoticeAdd(
			indiaWinsTAndPNoticeAdd);
	}

	public static IndiaWinsTAndPNoticeAddLocalService getService() {
		return _service;
	}

	public static void setService(IndiaWinsTAndPNoticeAddLocalService service) {
		_service = service;
	}

	private static volatile IndiaWinsTAndPNoticeAddLocalService _service;

}