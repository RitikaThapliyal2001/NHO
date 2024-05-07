/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchOcEncException;
import com.nho.service.model.OcEnc;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the oc enc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcEncUtil
 * @generated
 */
@ProviderType
public interface OcEncPersistence extends BasePersistence<OcEnc> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link OcEncUtil} to access the oc enc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the oc enc in the entity cache if it is enabled.
	 *
	 * @param ocEnc the oc enc
	 */
	public void cacheResult(OcEnc ocEnc);

	/**
	 * Caches the oc encs in the entity cache if it is enabled.
	 *
	 * @param ocEncs the oc encs
	 */
	public void cacheResult(java.util.List<OcEnc> ocEncs);

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	public OcEnc create(long ocEncId);

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc remove(long ocEncId) throws NoSuchOcEncException;

	public OcEnc updateImpl(OcEnc ocEnc);

	/**
	 * Returns the oc enc with the primary key or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	public OcEnc findByPrimaryKey(long ocEncId) throws NoSuchOcEncException;

	/**
	 * Returns the oc enc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc, or <code>null</code> if a oc enc with the primary key could not be found
	 */
	public OcEnc fetchByPrimaryKey(long ocEncId);

	/**
	 * Returns all the oc encs.
	 *
	 * @return the oc encs
	 */
	public java.util.List<OcEnc> findAll();

	/**
	 * Returns a range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of oc encs
	 */
	public java.util.List<OcEnc> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc encs
	 */
	public java.util.List<OcEnc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator);

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc encs
	 */
	public java.util.List<OcEnc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OcEnc>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the oc encs from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	public int countAll();

}