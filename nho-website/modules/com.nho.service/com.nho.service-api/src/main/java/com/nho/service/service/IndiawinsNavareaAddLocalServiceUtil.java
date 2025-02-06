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

import com.nho.service.model.IndiawinsNavareaAdd;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for IndiawinsNavareaAdd. This utility wraps
 * <code>com.nho.service.service.impl.IndiawinsNavareaAddLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddLocalService
 * @generated
 */
public class IndiawinsNavareaAddLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.IndiawinsNavareaAddLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the indiawins navarea add to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiawinsNavareaAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 * @return the indiawins navarea add that was added
	 */
	public static IndiawinsNavareaAdd addIndiawinsNavareaAdd(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return getService().addIndiawinsNavareaAdd(indiawinsNavareaAdd);
	}

	/**
	 * Creates a new indiawins navarea add with the primary key. Does not add the indiawins navarea add to the database.
	 *
	 * @param indiawinsNavareaAddId the primary key for the new indiawins navarea add
	 * @return the new indiawins navarea add
	 */
	public static IndiawinsNavareaAdd createIndiawinsNavareaAdd(
		long indiawinsNavareaAddId) {

		return getService().createIndiawinsNavareaAdd(indiawinsNavareaAddId);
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
	 * Deletes the indiawins navarea add from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiawinsNavareaAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 */
	public static IndiawinsNavareaAdd deleteIndiawinsNavareaAdd(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return getService().deleteIndiawinsNavareaAdd(indiawinsNavareaAdd);
	}

	/**
	 * Deletes the indiawins navarea add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiawinsNavareaAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 * @throws PortalException if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd deleteIndiawinsNavareaAdd(
			long indiawinsNavareaAddId)
		throws PortalException {

		return getService().deleteIndiawinsNavareaAdd(indiawinsNavareaAddId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiawinsNavareaAddModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiawinsNavareaAddModelImpl</code>.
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

	public static IndiawinsNavareaAdd fetchIndiawinsNavareaAdd(
		long indiawinsNavareaAddId) {

		return getService().fetchIndiawinsNavareaAdd(indiawinsNavareaAddId);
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
	 * Returns the indiawins navarea add with the primary key.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws PortalException if a indiawins navarea add with the primary key could not be found
	 */
	public static IndiawinsNavareaAdd getIndiawinsNavareaAdd(
			long indiawinsNavareaAddId)
		throws PortalException {

		return getService().getIndiawinsNavareaAdd(indiawinsNavareaAddId);
	}

	/**
	 * Returns a range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of indiawins navarea adds
	 */
	public static List<IndiawinsNavareaAdd> getIndiawinsNavareaAdds(
		int start, int end) {

		return getService().getIndiawinsNavareaAdds(start, end);
	}

	/**
	 * Returns the number of indiawins navarea adds.
	 *
	 * @return the number of indiawins navarea adds
	 */
	public static int getIndiawinsNavareaAddsCount() {
		return getService().getIndiawinsNavareaAddsCount();
	}

	public static List<IndiawinsNavareaAdd> getlatitude_longitude(
		long indiaWinsNavareaId) {

		return getService().getlatitude_longitude(indiaWinsNavareaId);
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

	public static void removeAllByIndiaWinsNavareaId(long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		getService().removeAllByIndiaWinsNavareaId(indiaWinsNavareaId);
	}

	/**
	 * Updates the indiawins navarea add in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiawinsNavareaAddLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 * @return the indiawins navarea add that was updated
	 */
	public static IndiawinsNavareaAdd updateIndiawinsNavareaAdd(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return getService().updateIndiawinsNavareaAdd(indiawinsNavareaAdd);
	}

	public static IndiawinsNavareaAddLocalService getService() {
		return _service;
	}

	public static void setService(IndiawinsNavareaAddLocalService service) {
		_service = service;
	}

	private static volatile IndiawinsNavareaAddLocalService _service;

}