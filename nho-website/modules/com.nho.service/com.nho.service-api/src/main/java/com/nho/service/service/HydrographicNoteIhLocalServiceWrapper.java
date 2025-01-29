/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link HydrographicNoteIhLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIhLocalService
 * @generated
 */
public class HydrographicNoteIhLocalServiceWrapper
	implements HydrographicNoteIhLocalService,
			   ServiceWrapper<HydrographicNoteIhLocalService> {

	public HydrographicNoteIhLocalServiceWrapper() {
		this(null);
	}

	public HydrographicNoteIhLocalServiceWrapper(
		HydrographicNoteIhLocalService hydrographicNoteIhLocalService) {

		_hydrographicNoteIhLocalService = hydrographicNoteIhLocalService;
	}

	/**
	 * Adds the hydrographic note ih to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteIhLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 * @return the hydrographic note ih that was added
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh addHydrographicNoteIh(
		com.nho.service.model.HydrographicNoteIh hydrographicNoteIh) {

		return _hydrographicNoteIhLocalService.addHydrographicNoteIh(
			hydrographicNoteIh);
	}

	/**
	 * Creates a new hydrographic note ih with the primary key. Does not add the hydrographic note ih to the database.
	 *
	 * @param hydrographicNoteIhId the primary key for the new hydrographic note ih
	 * @return the new hydrographic note ih
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh createHydrographicNoteIh(
		long hydrographicNoteIhId) {

		return _hydrographicNoteIhLocalService.createHydrographicNoteIh(
			hydrographicNoteIhId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteIhLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the hydrographic note ih from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteIhLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh deleteHydrographicNoteIh(
		com.nho.service.model.HydrographicNoteIh hydrographicNoteIh) {

		return _hydrographicNoteIhLocalService.deleteHydrographicNoteIh(
			hydrographicNoteIh);
	}

	/**
	 * Deletes the hydrographic note ih with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteIhLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 * @throws PortalException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh deleteHydrographicNoteIh(
			long hydrographicNoteIhId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteIhLocalService.deleteHydrographicNoteIh(
			hydrographicNoteIhId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteIhLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _hydrographicNoteIhLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _hydrographicNoteIhLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _hydrographicNoteIhLocalService.dynamicQuery();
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

		return _hydrographicNoteIhLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteIhModelImpl</code>.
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

		return _hydrographicNoteIhLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteIhModelImpl</code>.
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

		return _hydrographicNoteIhLocalService.dynamicQuery(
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

		return _hydrographicNoteIhLocalService.dynamicQueryCount(dynamicQuery);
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

		return _hydrographicNoteIhLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.HydrographicNoteIh fetchHydrographicNoteIh(
		long hydrographicNoteIhId) {

		return _hydrographicNoteIhLocalService.fetchHydrographicNoteIh(
			hydrographicNoteIhId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _hydrographicNoteIhLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the hydrographic note ih with the primary key.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih
	 * @throws PortalException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh getHydrographicNoteIh(
			long hydrographicNoteIhId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteIhLocalService.getHydrographicNoteIh(
			hydrographicNoteIhId);
	}

	/**
	 * Returns a range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @return the range of hydrographic note ihs
	 */
	@Override
	public java.util.List<com.nho.service.model.HydrographicNoteIh>
		getHydrographicNoteIhs(int start, int end) {

		return _hydrographicNoteIhLocalService.getHydrographicNoteIhs(
			start, end);
	}

	/**
	 * Returns the number of hydrographic note ihs.
	 *
	 * @return the number of hydrographic note ihs
	 */
	@Override
	public int getHydrographicNoteIhsCount() {
		return _hydrographicNoteIhLocalService.getHydrographicNoteIhsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _hydrographicNoteIhLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _hydrographicNoteIhLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteIhLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the hydrographic note ih in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HydrographicNoteIhLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 * @return the hydrographic note ih that was updated
	 */
	@Override
	public com.nho.service.model.HydrographicNoteIh updateHydrographicNoteIh(
		com.nho.service.model.HydrographicNoteIh hydrographicNoteIh) {

		return _hydrographicNoteIhLocalService.updateHydrographicNoteIh(
			hydrographicNoteIh);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _hydrographicNoteIhLocalService.getBasePersistence();
	}

	@Override
	public HydrographicNoteIhLocalService getWrappedService() {
		return _hydrographicNoteIhLocalService;
	}

	@Override
	public void setWrappedService(
		HydrographicNoteIhLocalService hydrographicNoteIhLocalService) {

		_hydrographicNoteIhLocalService = hydrographicNoteIhLocalService;
	}

	private HydrographicNoteIhLocalService _hydrographicNoteIhLocalService;

}