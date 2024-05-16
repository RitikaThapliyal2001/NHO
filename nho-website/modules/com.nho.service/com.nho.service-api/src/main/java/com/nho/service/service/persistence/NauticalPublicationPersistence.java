/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchNauticalPublicationException;
import com.nho.service.model.NauticalPublication;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the nautical publication service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublicationUtil
 * @generated
 */
@ProviderType
public interface NauticalPublicationPersistence
	extends BasePersistence<NauticalPublication> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link NauticalPublicationUtil} to access the nautical publication persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching nautical publications
	 */
	public java.util.List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(String status);

	/**
	 * Returns a range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of matching nautical publications
	 */
	public java.util.List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end);

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching nautical publications
	 */
	public java.util.List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<NauticalPublication> orderByComparator);

	/**
	 * Returns an ordered range of all the nautical publications where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching nautical publications
	 */
	public java.util.List<NauticalPublication>
		findBygetNaticalPublicationData_byStatus(
			String status, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<NauticalPublication> orderByComparator,
			boolean useFinderCache);

	/**
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	public NauticalPublication findBygetNaticalPublicationData_byStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator
				<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException;

	/**
	 * Returns the first nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	public NauticalPublication fetchBygetNaticalPublicationData_byStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<NauticalPublication>
			orderByComparator);

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication
	 * @throws NoSuchNauticalPublicationException if a matching nautical publication could not be found
	 */
	public NauticalPublication findBygetNaticalPublicationData_byStatus_Last(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator
				<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException;

	/**
	 * Returns the last nautical publication in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching nautical publication, or <code>null</code> if a matching nautical publication could not be found
	 */
	public NauticalPublication fetchBygetNaticalPublicationData_byStatus_Last(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<NauticalPublication>
			orderByComparator);

	/**
	 * Returns the nautical publications before and after the current nautical publication in the ordered set where status = &#63;.
	 *
	 * @param nauticalPublicationId the primary key of the current nautical publication
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public NauticalPublication[]
			findBygetNaticalPublicationData_byStatus_PrevAndNext(
				long nauticalPublicationId, String status,
				com.liferay.portal.kernel.util.OrderByComparator
					<NauticalPublication> orderByComparator)
		throws NoSuchNauticalPublicationException;

	/**
	 * Removes all the nautical publications where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBygetNaticalPublicationData_byStatus(String status);

	/**
	 * Returns the number of nautical publications where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching nautical publications
	 */
	public int countBygetNaticalPublicationData_byStatus(String status);

	/**
	 * Caches the nautical publication in the entity cache if it is enabled.
	 *
	 * @param nauticalPublication the nautical publication
	 */
	public void cacheResult(NauticalPublication nauticalPublication);

	/**
	 * Caches the nautical publications in the entity cache if it is enabled.
	 *
	 * @param nauticalPublications the nautical publications
	 */
	public void cacheResult(
		java.util.List<NauticalPublication> nauticalPublications);

	/**
	 * Creates a new nautical publication with the primary key. Does not add the nautical publication to the database.
	 *
	 * @param nauticalPublicationId the primary key for the new nautical publication
	 * @return the new nautical publication
	 */
	public NauticalPublication create(long nauticalPublicationId);

	/**
	 * Removes the nautical publication with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication that was removed
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public NauticalPublication remove(long nauticalPublicationId)
		throws NoSuchNauticalPublicationException;

	public NauticalPublication updateImpl(
		NauticalPublication nauticalPublication);

	/**
	 * Returns the nautical publication with the primary key or throws a <code>NoSuchNauticalPublicationException</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication
	 * @throws NoSuchNauticalPublicationException if a nautical publication with the primary key could not be found
	 */
	public NauticalPublication findByPrimaryKey(long nauticalPublicationId)
		throws NoSuchNauticalPublicationException;

	/**
	 * Returns the nautical publication with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param nauticalPublicationId the primary key of the nautical publication
	 * @return the nautical publication, or <code>null</code> if a nautical publication with the primary key could not be found
	 */
	public NauticalPublication fetchByPrimaryKey(long nauticalPublicationId);

	/**
	 * Returns all the nautical publications.
	 *
	 * @return the nautical publications
	 */
	public java.util.List<NauticalPublication> findAll();

	/**
	 * Returns a range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @return the range of nautical publications
	 */
	public java.util.List<NauticalPublication> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of nautical publications
	 */
	public java.util.List<NauticalPublication> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<NauticalPublication>
			orderByComparator);

	/**
	 * Returns an ordered range of all the nautical publications.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>NauticalPublicationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of nautical publications
	 * @param end the upper bound of the range of nautical publications (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of nautical publications
	 */
	public java.util.List<NauticalPublication> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<NauticalPublication>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the nautical publications from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of nautical publications.
	 *
	 * @return the number of nautical publications
	 */
	public int countAll();

}