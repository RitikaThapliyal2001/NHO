/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchHydrographicNoteIhException;
import com.nho.service.model.HydrographicNoteIh;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the hydrographic note ih service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIhUtil
 * @generated
 */
@ProviderType
public interface HydrographicNoteIhPersistence
	extends BasePersistence<HydrographicNoteIh> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link HydrographicNoteIhUtil} to access the hydrographic note ih persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the hydrographic note ih in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 */
	public void cacheResult(HydrographicNoteIh hydrographicNoteIh);

	/**
	 * Caches the hydrographic note ihs in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIhs the hydrographic note ihs
	 */
	public void cacheResult(
		java.util.List<HydrographicNoteIh> hydrographicNoteIhs);

	/**
	 * Creates a new hydrographic note ih with the primary key. Does not add the hydrographic note ih to the database.
	 *
	 * @param hydrographicNoteIhId the primary key for the new hydrographic note ih
	 * @return the new hydrographic note ih
	 */
	public HydrographicNoteIh create(long hydrographicNoteIhId);

	/**
	 * Removes the hydrographic note ih with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	public HydrographicNoteIh remove(long hydrographicNoteIhId)
		throws NoSuchHydrographicNoteIhException;

	public HydrographicNoteIh updateImpl(HydrographicNoteIh hydrographicNoteIh);

	/**
	 * Returns the hydrographic note ih with the primary key or throws a <code>NoSuchHydrographicNoteIhException</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	public HydrographicNoteIh findByPrimaryKey(long hydrographicNoteIhId)
		throws NoSuchHydrographicNoteIhException;

	/**
	 * Returns the hydrographic note ih with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih, or <code>null</code> if a hydrographic note ih with the primary key could not be found
	 */
	public HydrographicNoteIh fetchByPrimaryKey(long hydrographicNoteIhId);

	/**
	 * Returns all the hydrographic note ihs.
	 *
	 * @return the hydrographic note ihs
	 */
	public java.util.List<HydrographicNoteIh> findAll();

	/**
	 * Returns a range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @return the range of hydrographic note ihs
	 */
	public java.util.List<HydrographicNoteIh> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of hydrographic note ihs
	 */
	public java.util.List<HydrographicNoteIh> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HydrographicNoteIh>
			orderByComparator);

	/**
	 * Returns an ordered range of all the hydrographic note ihs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HydrographicNoteIhModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of hydrographic note ihs
	 * @param end the upper bound of the range of hydrographic note ihs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of hydrographic note ihs
	 */
	public java.util.List<HydrographicNoteIh> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HydrographicNoteIh>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the hydrographic note ihs from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of hydrographic note ihs.
	 *
	 * @return the number of hydrographic note ihs
	 */
	public int countAll();

}