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

import com.nho.service.model.HydrographicNoteForPort;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for HydrographicNoteForPort. This utility wraps
 * <code>com.nho.service.service.impl.HydrographicNoteForPortLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortLocalService
 * @generated
 */
public class HydrographicNoteForPortLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.HydrographicNoteForPortLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the hydrographic note for port to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteForPortLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 * @return the hydrographic note for port that was added
	 */
	public static HydrographicNoteForPort addHydrographicNoteForPort(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return getService().addHydrographicNoteForPort(hydrographicNoteForPort);
	}

	/**
	 * Creates a new hydrographic note for port with the primary key. Does not add the hydrographic note for port to the database.
	 *
	 * @param hydrographicNoteForPortId the primary key for the new hydrographic note for port
	 * @return the new hydrographic note for port
	 */
	public static HydrographicNoteForPort createHydrographicNoteForPort(
		long hydrographicNoteForPortId) {

		return getService().createHydrographicNoteForPort(
			hydrographicNoteForPortId);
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
	 * Deletes the hydrographic note for port from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteForPortLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 */
	public static HydrographicNoteForPort deleteHydrographicNoteForPort(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return getService().deleteHydrographicNoteForPort(
			hydrographicNoteForPort);
	}

	/**
	 * Deletes the hydrographic note for port with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteForPortLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 * @throws PortalException if a hydrographic note for port with the primary key could not be found
	 */
	public static HydrographicNoteForPort deleteHydrographicNoteForPort(
			long hydrographicNoteForPortId)
		throws PortalException {

		return getService().deleteHydrographicNoteForPort(
			hydrographicNoteForPortId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteForPortModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteForPortModelImpl</code>.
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

	public static HydrographicNoteForPort fetchHydrographicNoteForPort(
		long hydrographicNoteForPortId) {

		return getService().fetchHydrographicNoteForPort(
			hydrographicNoteForPortId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	/**
	 * Returns the hydrographic note for port with the primary key.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws PortalException if a hydrographic note for port with the primary key could not be found
	 */
	public static HydrographicNoteForPort getHydrographicNoteForPort(
			long hydrographicNoteForPortId)
		throws PortalException {

		return getService().getHydrographicNoteForPort(
			hydrographicNoteForPortId);
	}

	/**
	 * Returns a range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @return the range of hydrographic note for ports
	 */
	public static List<HydrographicNoteForPort> getHydrographicNoteForPorts(
		int start, int end) {

		return getService().getHydrographicNoteForPorts(start, end);
	}

	/**
	 * Returns the number of hydrographic note for ports.
	 *
	 * @return the number of hydrographic note for ports
	 */
	public static int getHydrographicNoteForPortsCount() {
		return getService().getHydrographicNoteForPortsCount();
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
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
	 * Updates the hydrographic note for port in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteForPortLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 * @return the hydrographic note for port that was updated
	 */
	public static HydrographicNoteForPort updateHydrographicNoteForPort(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return getService().updateHydrographicNoteForPort(
			hydrographicNoteForPort);
	}

	public static HydrographicNoteForPortLocalService getService() {
		return _service;
	}

	public static void setService(HydrographicNoteForPortLocalService service) {
		_service = service;
	}

	private static volatile HydrographicNoteForPortLocalService _service;

}