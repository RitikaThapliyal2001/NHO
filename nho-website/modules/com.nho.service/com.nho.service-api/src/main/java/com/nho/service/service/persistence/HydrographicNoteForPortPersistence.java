/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchHydrographicNoteForPortException;
import com.nho.service.model.HydrographicNoteForPort;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the hydrographic note for port service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortUtil
 * @generated
 */
@ProviderType
public interface HydrographicNoteForPortPersistence
	extends BasePersistence<HydrographicNoteForPort> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link HydrographicNoteForPortUtil} to access the hydrographic note for port persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the hydrographic note for port in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 */
	public void cacheResult(HydrographicNoteForPort hydrographicNoteForPort);

	/**
	 * Caches the hydrographic note for ports in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPorts the hydrographic note for ports
	 */
	public void cacheResult(
		java.util.List<HydrographicNoteForPort> hydrographicNoteForPorts);

	/**
	 * Creates a new hydrographic note for port with the primary key. Does not add the hydrographic note for port to the database.
	 *
	 * @param hydrographicNoteForPortId the primary key for the new hydrographic note for port
	 * @return the new hydrographic note for port
	 */
	public HydrographicNoteForPort create(long hydrographicNoteForPortId);

	/**
	 * Removes the hydrographic note for port with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	public HydrographicNoteForPort remove(long hydrographicNoteForPortId)
		throws NoSuchHydrographicNoteForPortException;

	public HydrographicNoteForPort updateImpl(
		HydrographicNoteForPort hydrographicNoteForPort);

	/**
	 * Returns the hydrographic note for port with the primary key or throws a <code>NoSuchHydrographicNoteForPortException</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	public HydrographicNoteForPort findByPrimaryKey(
			long hydrographicNoteForPortId)
		throws NoSuchHydrographicNoteForPortException;

	/**
	 * Returns the hydrographic note for port with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port, or <code>null</code> if a hydrographic note for port with the primary key could not be found
	 */
	public HydrographicNoteForPort fetchByPrimaryKey(
		long hydrographicNoteForPortId);

	/**
	 * Returns all the hydrographic note for ports.
	 *
	 * @return the hydrographic note for ports
	 */
	public java.util.List<HydrographicNoteForPort> findAll();

	/**
	 * Returns a range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @return the range of hydrographic note for ports
	 */
	public java.util.List<HydrographicNoteForPort> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of hydrographic note for ports
	 */
	public java.util.List<HydrographicNoteForPort> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<HydrographicNoteForPort> orderByComparator);

	/**
	 * Returns an ordered range of all the hydrographic note for ports.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteForPortModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note for ports
	 * @param end the upper bound of the range of hydrographic note for ports (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of hydrographic note for ports
	 */
	public java.util.List<HydrographicNoteForPort> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<HydrographicNoteForPort> orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the hydrographic note for ports from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of hydrographic note for ports.
	 *
	 * @return the number of hydrographic note for ports
	 */
	public int countAll();

}