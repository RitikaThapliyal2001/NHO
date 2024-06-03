/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import com.nho.service.exception.NoSuchIndiaWinsNavareaException;
import com.nho.service.model.IndiaWinsNavarea;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;

/**
 * Provides the local service interface for IndiaWinsNavarea. Methods of this
 * service will not have security checks based on the propagated JAAS
 * credentials because this service can only be accessed from within the same
 * VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavareaLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(
	isolation = Isolation.PORTAL,
	rollbackFor = {PortalException.class, SystemException.class}
)
public interface IndiaWinsNavareaLocalService
	extends BaseLocalService, PersistedModelLocalService {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsNavareaLocalServiceImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface. Consume the india wins navarea local service via injection or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link IndiaWinsNavareaLocalServiceUtil} if injection and service tracking are not available.
	 */

	/**
	 * Adds the india wins navarea to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was added
	 */
	@Indexable(type = IndexableType.REINDEX)
	public IndiaWinsNavarea addIndiaWinsNavarea(
		IndiaWinsNavarea indiaWinsNavarea);

	/**
	 * Creates a new india wins navarea with the primary key. Does not add the india wins navarea to the database.
	 *
	 * @param indiaWinsNavareaId the primary key for the new india wins navarea
	 * @return the new india wins navarea
	 */
	@Transactional(enabled = false)
	public IndiaWinsNavarea createIndiaWinsNavarea(long indiaWinsNavareaId);

	/**
	 * @throws PortalException
	 */
	public PersistedModel createPersistedModel(Serializable primaryKeyObj)
		throws PortalException;

	/**
	 * Deletes the india wins navarea from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was removed
	 */
	@Indexable(type = IndexableType.DELETE)
	public IndiaWinsNavarea deleteIndiaWinsNavarea(
		IndiaWinsNavarea indiaWinsNavarea);

	/**
	 * Deletes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws PortalException if a india wins navarea with the primary key could not be found
	 */
	@Indexable(type = IndexableType.DELETE)
	public IndiaWinsNavarea deleteIndiaWinsNavarea(long indiaWinsNavareaId)
		throws PortalException;

	/**
	 * @throws PortalException
	 */
	@Override
	public PersistedModel deletePersistedModel(PersistedModel persistedModel)
		throws PortalException;

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public <T> T dslQuery(DSLQuery dslQuery);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public int dslQueryCount(DSLQuery dslQuery);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public DynamicQuery dynamicQuery();

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end);

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator);

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public long dynamicQueryCount(DynamicQuery dynamicQuery);

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public long dynamicQueryCount(
		DynamicQuery dynamicQuery, Projection projection);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndiaWinsNavarea fetchIndiaWinsNavarea(long indiaWinsNavareaId);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public ActionableDynamicQuery getActionableDynamicQuery();

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsNavarea> getIndiaWinNavarea(String status);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsNavarea> getIndiaWinNavareaData_byChartNum(
		String ChartNum);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsNavarea> getIndiaWinNavareaData_byStatus(
		String status);

	/**
	 * Returns the india wins navarea with the primary key.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws PortalException if a india wins navarea with the primary key could not be found
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndiaWinsNavarea getIndiaWinsNavarea(long indiaWinsNavareaId)
		throws PortalException;

	/**
	 * Returns a range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of india wins navareas
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsNavarea> getIndiaWinsNavareas(int start, int end);

	/**
	 * Returns the number of india wins navareas.
	 *
	 * @return the number of india wins navareas
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public int getIndiaWinsNavareasCount();

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndiaWinsNavarea getNavareaData_byChartNum(String ChartNum)
		throws NoSuchIndiaWinsNavareaException;

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndiaWinsNavarea getNavareaData_byChartNumAndId(
			String ChartNum, long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException;

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public String getOSGiServiceIdentifier();

	/**
	 * @throws PortalException
	 */
	@Override
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException;

	/**
	 * Updates the india wins navarea in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect IndiaWinsNavareaLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 * @return the india wins navarea that was updated
	 */
	@Indexable(type = IndexableType.REINDEX)
	public IndiaWinsNavarea updateIndiaWinsNavarea(
		IndiaWinsNavarea indiaWinsNavarea);

}