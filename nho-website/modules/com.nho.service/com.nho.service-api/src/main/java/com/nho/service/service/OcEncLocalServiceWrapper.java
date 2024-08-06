/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link OcEncLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OcEncLocalService
 * @generated
 */
public class OcEncLocalServiceWrapper
	implements OcEncLocalService, ServiceWrapper<OcEncLocalService> {

	public OcEncLocalServiceWrapper() {
		this(null);
	}

	public OcEncLocalServiceWrapper(OcEncLocalService ocEncLocalService) {
		_ocEncLocalService = ocEncLocalService;
	}

	/**
	 * Adds the oc enc to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcEncLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocEnc the oc enc
	 * @return the oc enc that was added
	 */
	@Override
	public com.nho.service.model.OcEnc addOcEnc(
		com.nho.service.model.OcEnc ocEnc) {

		return _ocEncLocalService.addOcEnc(ocEnc);
	}

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	@Override
	public com.nho.service.model.OcEnc createOcEnc(long ocEncId) {
		return _ocEncLocalService.createOcEnc(ocEncId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocEncLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcEncLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws PortalException if a oc enc with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.OcEnc deleteOcEnc(long ocEncId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocEncLocalService.deleteOcEnc(ocEncId);
	}

	/**
	 * Deletes the oc enc from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcEncLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocEnc the oc enc
	 * @return the oc enc that was removed
	 */
	@Override
	public com.nho.service.model.OcEnc deleteOcEnc(
		com.nho.service.model.OcEnc ocEnc) {

		return _ocEncLocalService.deleteOcEnc(ocEnc);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocEncLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _ocEncLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _ocEncLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _ocEncLocalService.dynamicQuery();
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

		return _ocEncLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcEncModelImpl</code>.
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

		return _ocEncLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcEncModelImpl</code>.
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

		return _ocEncLocalService.dynamicQuery(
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

		return _ocEncLocalService.dynamicQueryCount(dynamicQuery);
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

		return _ocEncLocalService.dynamicQueryCount(dynamicQuery, projection);
	}

	@Override
	public com.nho.service.model.OcEnc fetchOcEnc(long ocEncId) {
		return _ocEncLocalService.fetchOcEnc(ocEncId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _ocEncLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _ocEncLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the oc enc with the primary key.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws PortalException if a oc enc with the primary key could not be found
	 */
	@Override
	public com.nho.service.model.OcEnc getOcEnc(long ocEncId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocEncLocalService.getOcEnc(ocEncId);
	}

	@Override
	public java.util.List<com.nho.service.model.OcEnc> getOcEnc_byChartNum(
		String chartNum) {

		return _ocEncLocalService.getOcEnc_byChartNum(chartNum);
	}

	@Override
	public com.nho.service.model.OcEnc getOcEncData_byChartNum(String chartNum)
		throws com.nho.service.exception.NoSuchOcEncException {

		return _ocEncLocalService.getOcEncData_byChartNum(chartNum);
	}

	@Override
	public com.nho.service.model.OcEnc getOcEncData_byChartNumAndId(
			String chartNum, long ocEncId)
		throws com.nho.service.exception.NoSuchOcEncException {

		return _ocEncLocalService.getOcEncData_byChartNumAndId(
			chartNum, ocEncId);
	}

	@Override
	public java.util.List<com.nho.service.model.OcEnc> getOcEncData_byStatus(
		String status) {

		return _ocEncLocalService.getOcEncData_byStatus(status);
	}

	/**
	 * Returns a range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of oc encs
	 */
	@Override
	public java.util.List<com.nho.service.model.OcEnc> getOcEncs(
		int start, int end) {

		return _ocEncLocalService.getOcEncs(start, end);
	}

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	@Override
	public int getOcEncsCount() {
		return _ocEncLocalService.getOcEncsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _ocEncLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _ocEncLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the oc enc in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OcEncLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ocEnc the oc enc
	 * @return the oc enc that was updated
	 */
	@Override
	public com.nho.service.model.OcEnc updateOcEnc(
		com.nho.service.model.OcEnc ocEnc) {

		return _ocEncLocalService.updateOcEnc(ocEnc);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _ocEncLocalService.getBasePersistence();
	}

	@Override
	public OcEncLocalService getWrappedService() {
		return _ocEncLocalService;
	}

	@Override
	public void setWrappedService(OcEncLocalService ocEncLocalService) {
		_ocEncLocalService = ocEncLocalService;
	}

	private OcEncLocalService _ocEncLocalService;

}