/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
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

import com.nho.service.exception.NoSuchIndiawinsNavareaAddException;
import com.nho.service.model.IndiaWinsTAndPNoticeAdd;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;

/**
 * Provides the local service interface for IndiaWinsTAndPNoticeAdd. Methods of this
 * service will not have security checks based on the propagated JAAS
 * credentials because this service can only be accessed from within the same
 * VM.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(
	isolation = Isolation.PORTAL,
	rollbackFor = {PortalException.class, SystemException.class}
)
public interface IndiaWinsTAndPNoticeAddLocalService
	extends BaseLocalService, PersistedModelLocalService {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add custom service methods to <code>com.nho.service.service.impl.IndiaWinsTAndPNoticeAddLocalServiceImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface. Consume the india wins t and p notice add local service via injection or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link IndiaWinsTAndPNoticeAddLocalServiceUtil} if injection and service tracking are not available.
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
	@Indexable(type = IndexableType.REINDEX)
	public IndiaWinsTAndPNoticeAdd addIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd);

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	@Transactional(enabled = false)
	public IndiaWinsTAndPNoticeAdd createIndiaWinsTAndPNoticeAdd(
		long indiaWinsTAndPNoticeAddId);

	/**
	 * @throws PortalException
	 */
	public PersistedModel createPersistedModel(Serializable primaryKeyObj)
		throws PortalException;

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
	@Indexable(type = IndexableType.DELETE)
	public IndiaWinsTAndPNoticeAdd deleteIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd);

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
	@Indexable(type = IndexableType.DELETE)
	public IndiaWinsTAndPNoticeAdd deleteIndiaWinsTAndPNoticeAdd(
			long indiaWinsTAndPNoticeAddId)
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddModelImpl</code>.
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
	public IndiaWinsTAndPNoticeAdd fetchIndiaWinsTAndPNoticeAdd(
		long indiaWinsTAndPNoticeAddId);

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public ActionableDynamicQuery getActionableDynamicQuery();

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();

	/**
	 * Returns the india wins t and p notice add with the primary key.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws PortalException if a india wins t and p notice add with the primary key could not be found
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public IndiaWinsTAndPNoticeAdd getIndiaWinsTAndPNoticeAdd(
			long indiaWinsTAndPNoticeAddId)
		throws PortalException;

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
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsTAndPNoticeAdd> getIndiaWinsTAndPNoticeAdds(
		int start, int end);

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
	 */
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public int getIndiaWinsTAndPNoticeAddsCount();

	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<IndiaWinsTAndPNoticeAdd> getlatitude_longitude(
		long indiaWinsTAndPNoticesId);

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

	public void removeAllByIndiaWinsTAndPNoticeAddId(
			long indiaWinsTAndPNoticesId)
		throws NoSuchIndiawinsNavareaAddException;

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
	@Indexable(type = IndexableType.REINDEX)
	public IndiaWinsTAndPNoticeAdd updateIndiaWinsTAndPNoticeAdd(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd);

}