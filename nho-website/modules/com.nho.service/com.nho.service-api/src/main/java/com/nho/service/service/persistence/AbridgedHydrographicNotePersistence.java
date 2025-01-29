/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchAbridgedHydrographicNoteException;
import com.nho.service.model.AbridgedHydrographicNote;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the abridged hydrographic note service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNoteUtil
 * @generated
 */
@ProviderType
public interface AbridgedHydrographicNotePersistence
	extends BasePersistence<AbridgedHydrographicNote> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link AbridgedHydrographicNoteUtil} to access the abridged hydrographic note persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the abridged hydrographic note in the entity cache if it is enabled.
	 *
	 * @param abridgedHydrographicNote the abridged hydrographic note
	 */
	public void cacheResult(AbridgedHydrographicNote abridgedHydrographicNote);

	/**
	 * Caches the abridged hydrographic notes in the entity cache if it is enabled.
	 *
	 * @param abridgedHydrographicNotes the abridged hydrographic notes
	 */
	public void cacheResult(
		java.util.List<AbridgedHydrographicNote> abridgedHydrographicNotes);

	/**
	 * Creates a new abridged hydrographic note with the primary key. Does not add the abridged hydrographic note to the database.
	 *
	 * @param abridgedHydrographicNoteId the primary key for the new abridged hydrographic note
	 * @return the new abridged hydrographic note
	 */
	public AbridgedHydrographicNote create(long abridgedHydrographicNoteId);

	/**
	 * Removes the abridged hydrographic note with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note that was removed
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	public AbridgedHydrographicNote remove(long abridgedHydrographicNoteId)
		throws NoSuchAbridgedHydrographicNoteException;

	public AbridgedHydrographicNote updateImpl(
		AbridgedHydrographicNote abridgedHydrographicNote);

	/**
	 * Returns the abridged hydrographic note with the primary key or throws a <code>NoSuchAbridgedHydrographicNoteException</code> if it could not be found.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	public AbridgedHydrographicNote findByPrimaryKey(
			long abridgedHydrographicNoteId)
		throws NoSuchAbridgedHydrographicNoteException;

	/**
	 * Returns the abridged hydrographic note with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note, or <code>null</code> if a abridged hydrographic note with the primary key could not be found
	 */
	public AbridgedHydrographicNote fetchByPrimaryKey(
		long abridgedHydrographicNoteId);

	/**
	 * Returns all the abridged hydrographic notes.
	 *
	 * @return the abridged hydrographic notes
	 */
	public java.util.List<AbridgedHydrographicNote> findAll();

	/**
	 * Returns a range of all the abridged hydrographic notes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AbridgedHydrographicNoteModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of abridged hydrographic notes
	 * @param end the upper bound of the range of abridged hydrographic notes (not inclusive)
	 * @return the range of abridged hydrographic notes
	 */
	public java.util.List<AbridgedHydrographicNote> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the abridged hydrographic notes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AbridgedHydrographicNoteModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of abridged hydrographic notes
	 * @param end the upper bound of the range of abridged hydrographic notes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of abridged hydrographic notes
	 */
	public java.util.List<AbridgedHydrographicNote> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<AbridgedHydrographicNote> orderByComparator);

	/**
	 * Returns an ordered range of all the abridged hydrographic notes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AbridgedHydrographicNoteModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of abridged hydrographic notes
	 * @param end the upper bound of the range of abridged hydrographic notes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of abridged hydrographic notes
	 */
	public java.util.List<AbridgedHydrographicNote> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<AbridgedHydrographicNote> orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the abridged hydrographic notes from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of abridged hydrographic notes.
	 *
	 * @return the number of abridged hydrographic notes
	 */
	public int countAll();

}