/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link HydrographicNoteForPortLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortLocalService
 * @generated
 */
public class HydrographicNoteForPortLocalServiceWrapper
	implements HydrographicNoteForPortLocalService,
			   ServiceWrapper<HydrographicNoteForPortLocalService> {

	public HydrographicNoteForPortLocalServiceWrapper() {
		this(null);
	}

	public HydrographicNoteForPortLocalServiceWrapper(
		HydrographicNoteForPortLocalService
			hydrographicNoteForPortLocalService) {

		_hydrographicNoteForPortLocalService =
			hydrographicNoteForPortLocalService;
	}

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
	@Override
	public com.nho.service.model.HydrographicNoteForPort
		addHydrographicNoteForPort(
			com.nho.service.model.HydrographicNoteForPort
				hydrographicNoteForPort) {

		return _hydrographicNoteForPortLocalService.addHydrographicNoteForPort(
			hydrographicNoteForPort);
	}

	/**
	 * Creates a new hydrographic note for port with the primary key. Does not add the hydrographic note for port to the database.
	 *
	 * @param hydrographicNoteForPortId the primary key for the new hydrographic note for port
	 * @return the new hydrographic note for port
	 */
	@Override
	public com.nho.service.model.HydrographicNoteForPort
		createHydrographicNoteForPort(long hydrographicNoteForPortId) {

		return _hydrographicNoteForPortLocalService.
			createHydrographicNoteForPort(hydrographicNoteForPortId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteForPortLocalService.createPersistedModel(
			primaryKeyObj);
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
	@Override
	public com.nho.service.model.HydrographicNoteForPort
		deleteHydrographicNoteForPort(
			com.nho.service.model.HydrographicNoteForPort
				hydrographicNoteForPort) {

		return _hydrographicNoteForPortLocalService.
			deleteHydrographicNoteForPort(hydrographicNoteForPort);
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
	@Override
	public com.nho.service.model.HydrographicNoteForPort
			deleteHydrographicNoteForPort(long hydrographicNoteForPortId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteForPortLocalService.
			deleteHydrographicNoteForPort(hydrographicNoteForPortId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteForPortLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _hydrographicNoteForPortLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _hydrographicNoteForPortLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _hydrographicNoteForPortLocalService.dynamicQuery();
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

		return _hydrographicNoteForPortLocalService.dynamicQuery(dynamicQuery);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _hydrographicNoteForPortLocalService.dynamicQuery(
			dynamicQuery, start, end);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _hydrographicNoteForPortLocalService.dynamicQuery(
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

		return _hydrographicNoteForPortLocalService.dynamicQueryCount(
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

		return _hydrographicNoteForPortLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.HydrographicNoteForPort
		fetchHydrographicNoteForPort(long hydrographicNoteForPortId) {

		return _hydrographicNoteForPortLocalService.
			fetchHydrographicNoteForPort(hydrographicNoteForPortId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _hydrographicNoteForPortLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the hydrographic note for port with the primary key.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws PortalException if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.HydrographicNoteForPort
			getHydrographicNoteForPort(long hydrographicNoteForPortId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteForPortLocalService.getHydrographicNoteForPort(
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
	@Override
	public java.util.List<com.nho.service.model.HydrographicNoteForPort>
		getHydrographicNoteForPorts(int start, int end) {

		return _hydrographicNoteForPortLocalService.getHydrographicNoteForPorts(
			start, end);
	}

	/**
	 * Returns the number of hydrographic note for ports.
	 *
	 * @return the number of hydrographic note for ports
	 */
	@Override
	public int getHydrographicNoteForPortsCount() {
		return _hydrographicNoteForPortLocalService.
			getHydrographicNoteForPortsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _hydrographicNoteForPortLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _hydrographicNoteForPortLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _hydrographicNoteForPortLocalService.getPersistedModel(
			primaryKeyObj);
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
	@Override
	public com.nho.service.model.HydrographicNoteForPort
		updateHydrographicNoteForPort(
			com.nho.service.model.HydrographicNoteForPort
				hydrographicNoteForPort) {

		return _hydrographicNoteForPortLocalService.
			updateHydrographicNoteForPort(hydrographicNoteForPort);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _hydrographicNoteForPortLocalService.getBasePersistence();
	}

	@Override
	public HydrographicNoteForPortLocalService getWrappedService() {
		return _hydrographicNoteForPortLocalService;
	}

	@Override
	public void setWrappedService(
		HydrographicNoteForPortLocalService
			hydrographicNoteForPortLocalService) {

		_hydrographicNoteForPortLocalService =
			hydrographicNoteForPortLocalService;
	}

	private HydrographicNoteForPortLocalService
		_hydrographicNoteForPortLocalService;

}