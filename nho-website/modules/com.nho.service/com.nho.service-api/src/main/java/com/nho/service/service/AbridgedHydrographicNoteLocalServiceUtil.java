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

import com.nho.service.model.AbridgedHydrographicNote;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for AbridgedHydrographicNote. This utility wraps
 * <code>com.nho.service.service.impl.AbridgedHydrographicNoteLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNoteLocalService
 * @generated
 */
public class AbridgedHydrographicNoteLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.nho.service.service.impl.AbridgedHydrographicNoteLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the abridged hydrographic note to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AbridgedHydrographicNoteLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param abridgedHydrographicNote the abridged hydrographic note
	 * @return the abridged hydrographic note that was added
	 */
	public static AbridgedHydrographicNote addAbridgedHydrographicNote(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		return getService().addAbridgedHydrographicNote(
			abridgedHydrographicNote);
	}

	/**
	 * Creates a new abridged hydrographic note with the primary key. Does not add the abridged hydrographic note to the database.
	 *
	 * @param abridgedHydrographicNoteId the primary key for the new abridged hydrographic note
	 * @return the new abridged hydrographic note
	 */
	public static AbridgedHydrographicNote createAbridgedHydrographicNote(
		long abridgedHydrographicNoteId) {

		return getService().createAbridgedHydrographicNote(
			abridgedHydrographicNoteId);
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
	 * Deletes the abridged hydrographic note from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AbridgedHydrographicNoteLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param abridgedHydrographicNote the abridged hydrographic note
	 * @return the abridged hydrographic note that was removed
	 */
	public static AbridgedHydrographicNote deleteAbridgedHydrographicNote(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		return getService().deleteAbridgedHydrographicNote(
			abridgedHydrographicNote);
	}

	/**
	 * Deletes the abridged hydrographic note with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AbridgedHydrographicNoteLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note that was removed
	 * @throws PortalException if a abridged hydrographic note with the primary key could not be found
	 */
	public static AbridgedHydrographicNote deleteAbridgedHydrographicNote(
			long abridgedHydrographicNoteId)
		throws PortalException {

		return getService().deleteAbridgedHydrographicNote(
			abridgedHydrographicNoteId);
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.AbridgedHydrographicNoteModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.AbridgedHydrographicNoteModelImpl</code>.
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

	public static AbridgedHydrographicNote fetchAbridgedHydrographicNote(
		long abridgedHydrographicNoteId) {

		return getService().fetchAbridgedHydrographicNote(
			abridgedHydrographicNoteId);
	}

	/**
	 * Returns the abridged hydrographic note with the primary key.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note
	 * @throws PortalException if a abridged hydrographic note with the primary key could not be found
	 */
	public static AbridgedHydrographicNote getAbridgedHydrographicNote(
			long abridgedHydrographicNoteId)
		throws PortalException {

		return getService().getAbridgedHydrographicNote(
			abridgedHydrographicNoteId);
	}

	/**
	 * Returns a range of all the abridged hydrographic notes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.AbridgedHydrographicNoteModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of abridged hydrographic notes
	 * @param end the upper bound of the range of abridged hydrographic notes (not inclusive)
	 * @return the range of abridged hydrographic notes
	 */
	public static List<AbridgedHydrographicNote> getAbridgedHydrographicNotes(
		int start, int end) {

		return getService().getAbridgedHydrographicNotes(start, end);
	}

	/**
	 * Returns the number of abridged hydrographic notes.
	 *
	 * @return the number of abridged hydrographic notes
	 */
	public static int getAbridgedHydrographicNotesCount() {
		return getService().getAbridgedHydrographicNotesCount();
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
	 * Updates the abridged hydrographic note in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AbridgedHydrographicNoteLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param abridgedHydrographicNote the abridged hydrographic note
	 * @return the abridged hydrographic note that was updated
	 */
	public static AbridgedHydrographicNote updateAbridgedHydrographicNote(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		return getService().updateAbridgedHydrographicNote(
			abridgedHydrographicNote);
	}

	public static AbridgedHydrographicNoteLocalService getService() {
		return _service;
	}

	public static void setService(
		AbridgedHydrographicNoteLocalService service) {

		_service = service;
	}

	private static volatile AbridgedHydrographicNoteLocalService _service;

}