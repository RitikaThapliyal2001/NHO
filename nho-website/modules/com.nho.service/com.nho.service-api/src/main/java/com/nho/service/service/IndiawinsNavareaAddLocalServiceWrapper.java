/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link IndiawinsNavareaAddLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddLocalService
 * @generated
 */
public class IndiawinsNavareaAddLocalServiceWrapper
	implements IndiawinsNavareaAddLocalService,
			   ServiceWrapper<IndiawinsNavareaAddLocalService> {

	public IndiawinsNavareaAddLocalServiceWrapper() {
		this(null);
	}

	public IndiawinsNavareaAddLocalServiceWrapper(
		IndiawinsNavareaAddLocalService indiawinsNavareaAddLocalService) {

		_indiawinsNavareaAddLocalService = indiawinsNavareaAddLocalService;
	}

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
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd addIndiawinsNavareaAdd(
		com.nho.service.model.IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return _indiawinsNavareaAddLocalService.addIndiawinsNavareaAdd(
			indiawinsNavareaAdd);
	}

	/**
	 * Creates a new indiawins navarea add with the primary key. Does not add the indiawins navarea add to the database.
	 *
	 * @param indiawinsNavareaAddId the primary key for the new indiawins navarea add
	 * @return the new indiawins navarea add
	 */
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd createIndiawinsNavareaAdd(
		long indiawinsNavareaAddId) {

		return _indiawinsNavareaAddLocalService.createIndiawinsNavareaAdd(
			indiawinsNavareaAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiawinsNavareaAddLocalService.createPersistedModel(
			primaryKeyObj);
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
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd deleteIndiawinsNavareaAdd(
		com.nho.service.model.IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return _indiawinsNavareaAddLocalService.deleteIndiawinsNavareaAdd(
			indiawinsNavareaAdd);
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
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd deleteIndiawinsNavareaAdd(
			long indiawinsNavareaAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiawinsNavareaAddLocalService.deleteIndiawinsNavareaAdd(
			indiawinsNavareaAddId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiawinsNavareaAddLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _indiawinsNavareaAddLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _indiawinsNavareaAddLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _indiawinsNavareaAddLocalService.dynamicQuery();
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

		return _indiawinsNavareaAddLocalService.dynamicQuery(dynamicQuery);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _indiawinsNavareaAddLocalService.dynamicQuery(
			dynamicQuery, start, end);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _indiawinsNavareaAddLocalService.dynamicQuery(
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

		return _indiawinsNavareaAddLocalService.dynamicQueryCount(dynamicQuery);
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

		return _indiawinsNavareaAddLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.IndiawinsNavareaAdd fetchIndiawinsNavareaAdd(
		long indiawinsNavareaAddId) {

		return _indiawinsNavareaAddLocalService.fetchIndiawinsNavareaAdd(
			indiawinsNavareaAddId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _indiawinsNavareaAddLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _indiawinsNavareaAddLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the indiawins navarea add with the primary key.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws PortalException if a indiawins navarea add with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd getIndiawinsNavareaAdd(
			long indiawinsNavareaAddId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiawinsNavareaAddLocalService.getIndiawinsNavareaAdd(
			indiawinsNavareaAddId);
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
	@Override
	public java.util.List<com.nho.service.model.IndiawinsNavareaAdd>
		getIndiawinsNavareaAdds(int start, int end) {

		return _indiawinsNavareaAddLocalService.getIndiawinsNavareaAdds(
			start, end);
	}

	/**
	 * Returns the number of indiawins navarea adds.
	 *
	 * @return the number of indiawins navarea adds
	 */
	@Override
	public int getIndiawinsNavareaAddsCount() {
		return _indiawinsNavareaAddLocalService.getIndiawinsNavareaAddsCount();
	}

	@Override
	public java.util.List<com.nho.service.model.IndiawinsNavareaAdd>
		getlatitude_longitude(long indiaWinsNavareaId) {

		return _indiawinsNavareaAddLocalService.getlatitude_longitude(
			indiaWinsNavareaId);
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _indiawinsNavareaAddLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _indiawinsNavareaAddLocalService.getPersistedModel(
			primaryKeyObj);
	}

	@Override
	public void removeAllByIndiaWinsNavareaId(long indiaWinsNavareaId)
		throws com.nho.service.exception.NoSuchIndiawinsNavareaAddException {

		_indiawinsNavareaAddLocalService.removeAllByIndiaWinsNavareaId(
			indiaWinsNavareaId);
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
	@Override
	public com.nho.service.model.IndiawinsNavareaAdd updateIndiawinsNavareaAdd(
		com.nho.service.model.IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return _indiawinsNavareaAddLocalService.updateIndiawinsNavareaAdd(
			indiawinsNavareaAdd);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _indiawinsNavareaAddLocalService.getBasePersistence();
	}

	@Override
	public IndiawinsNavareaAddLocalService getWrappedService() {
		return _indiawinsNavareaAddLocalService;
	}

	@Override
	public void setWrappedService(
		IndiawinsNavareaAddLocalService indiawinsNavareaAddLocalService) {

		_indiawinsNavareaAddLocalService = indiawinsNavareaAddLocalService;
	}

	private IndiawinsNavareaAddLocalService _indiawinsNavareaAddLocalService;

}