/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link AbridgedHydrographicNoteLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNoteLocalService
 * @generated
 */
public class AbridgedHydrographicNoteLocalServiceWrapper
	implements AbridgedHydrographicNoteLocalService,
			   ServiceWrapper<AbridgedHydrographicNoteLocalService> {

	public AbridgedHydrographicNoteLocalServiceWrapper() {
		this(null);
	}

	public AbridgedHydrographicNoteLocalServiceWrapper(
		AbridgedHydrographicNoteLocalService
			abridgedHydrographicNoteLocalService) {

		_abridgedHydrographicNoteLocalService =
			abridgedHydrographicNoteLocalService;
	}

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
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
		addAbridgedHydrographicNote(
			com.nho.service.model.AbridgedHydrographicNote
				abridgedHydrographicNote) {

		return _abridgedHydrographicNoteLocalService.
			addAbridgedHydrographicNote(abridgedHydrographicNote);
	}

	/**
	 * Creates a new abridged hydrographic note with the primary key. Does not add the abridged hydrographic note to the database.
	 *
	 * @param abridgedHydrographicNoteId the primary key for the new abridged hydrographic note
	 * @return the new abridged hydrographic note
	 */
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
		createAbridgedHydrographicNote(long abridgedHydrographicNoteId) {

		return _abridgedHydrographicNoteLocalService.
			createAbridgedHydrographicNote(abridgedHydrographicNoteId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _abridgedHydrographicNoteLocalService.createPersistedModel(
			primaryKeyObj);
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
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
		deleteAbridgedHydrographicNote(
			com.nho.service.model.AbridgedHydrographicNote
				abridgedHydrographicNote) {

		return _abridgedHydrographicNoteLocalService.
			deleteAbridgedHydrographicNote(abridgedHydrographicNote);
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
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
			deleteAbridgedHydrographicNote(long abridgedHydrographicNoteId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _abridgedHydrographicNoteLocalService.
			deleteAbridgedHydrographicNote(abridgedHydrographicNoteId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _abridgedHydrographicNoteLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _abridgedHydrographicNoteLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _abridgedHydrographicNoteLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _abridgedHydrographicNoteLocalService.dynamicQuery();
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

		return _abridgedHydrographicNoteLocalService.dynamicQuery(dynamicQuery);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _abridgedHydrographicNoteLocalService.dynamicQuery(
			dynamicQuery, start, end);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _abridgedHydrographicNoteLocalService.dynamicQuery(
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

		return _abridgedHydrographicNoteLocalService.dynamicQueryCount(
			dynamicQuery);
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

		return _abridgedHydrographicNoteLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.AbridgedHydrographicNote
		fetchAbridgedHydrographicNote(long abridgedHydrographicNoteId) {

		return _abridgedHydrographicNoteLocalService.
			fetchAbridgedHydrographicNote(abridgedHydrographicNoteId);
	}

	/**
	 * Returns the abridged hydrographic note with the primary key.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note
	 * @throws PortalException if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
			getAbridgedHydrographicNote(long abridgedHydrographicNoteId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _abridgedHydrographicNoteLocalService.
			getAbridgedHydrographicNote(abridgedHydrographicNoteId);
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
	@Override
	public java.util.List<com.nho.service.model.AbridgedHydrographicNote>
		getAbridgedHydrographicNotes(int start, int end) {

		return _abridgedHydrographicNoteLocalService.
			getAbridgedHydrographicNotes(start, end);
	}

	/**
	 * Returns the number of abridged hydrographic notes.
	 *
	 * @return the number of abridged hydrographic notes
	 */
	@Override
	public int getAbridgedHydrographicNotesCount() {
		return _abridgedHydrographicNoteLocalService.
			getAbridgedHydrographicNotesCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _abridgedHydrographicNoteLocalService.
			getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _abridgedHydrographicNoteLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _abridgedHydrographicNoteLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _abridgedHydrographicNoteLocalService.getPersistedModel(
			primaryKeyObj);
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
	@Override
	public com.nho.service.model.AbridgedHydrographicNote
		updateAbridgedHydrographicNote(
			com.nho.service.model.AbridgedHydrographicNote
				abridgedHydrographicNote) {

		return _abridgedHydrographicNoteLocalService.
			updateAbridgedHydrographicNote(abridgedHydrographicNote);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _abridgedHydrographicNoteLocalService.getBasePersistence();
	}

	@Override
	public AbridgedHydrographicNoteLocalService getWrappedService() {
		return _abridgedHydrographicNoteLocalService;
	}

	@Override
	public void setWrappedService(
		AbridgedHydrographicNoteLocalService
			abridgedHydrographicNoteLocalService) {

		_abridgedHydrographicNoteLocalService =
			abridgedHydrographicNoteLocalService;
	}

	private AbridgedHydrographicNoteLocalService
		_abridgedHydrographicNoteLocalService;

}