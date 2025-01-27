/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiaWinsNavtexAddException;
import com.nho.service.model.IndiaWinsNavtexAdd;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the india wins navtex add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAddUtil
 * @generated
 */
@ProviderType
public interface IndiaWinsNavtexAddPersistence
	extends BasePersistence<IndiaWinsNavtexAdd> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiaWinsNavtexAddUtil} to access the india wins navtex add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId);

	/**
	 * Returns a range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of matching india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findBygetlatitude_longitude(
		long indiaWinsNavtexId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd findBygetlatitude_longitude_First(
			long indiaWinsNavtexId,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Returns the first india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavtexId,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator);

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavtexId,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Returns the last india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavtexId,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator);

	/**
	 * Returns the india wins navtex adds before and after the current india wins navtex add in the ordered set where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the current india wins navtex add
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public IndiaWinsNavtexAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiaWinsNavtexAddId, long indiaWinsNavtexId,
			com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
				orderByComparator)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Removes all the india wins navtex adds where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 */
	public void removeBygetlatitude_longitude(long indiaWinsNavtexId);

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	public int countBygetlatitude_longitude(long indiaWinsNavtexId);

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd findByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId);

	/**
	 * Returns the india wins navtex add where indiaWinsNavtexId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navtex add, or <code>null</code> if a matching india wins navtex add could not be found
	 */
	public IndiaWinsNavtexAdd fetchByremoveLat_long_By_primary_key(
		long indiaWinsNavtexId, boolean useFinderCache);

	/**
	 * Removes the india wins navtex add where indiaWinsNavtexId = &#63; from the database.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the india wins navtex add that was removed
	 */
	public IndiaWinsNavtexAdd removeByremoveLat_long_By_primary_key(
			long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Returns the number of india wins navtex adds where indiaWinsNavtexId = &#63;.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID
	 * @return the number of matching india wins navtex adds
	 */
	public int countByremoveLat_long_By_primary_key(long indiaWinsNavtexId);

	/**
	 * Caches the india wins navtex add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdd the india wins navtex add
	 */
	public void cacheResult(IndiaWinsNavtexAdd indiaWinsNavtexAdd);

	/**
	 * Caches the india wins navtex adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexAdds the india wins navtex adds
	 */
	public void cacheResult(
		java.util.List<IndiaWinsNavtexAdd> indiaWinsNavtexAdds);

	/**
	 * Creates a new india wins navtex add with the primary key. Does not add the india wins navtex add to the database.
	 *
	 * @param indiaWinsNavtexAddId the primary key for the new india wins navtex add
	 * @return the new india wins navtex add
	 */
	public IndiaWinsNavtexAdd create(long indiaWinsNavtexAddId);

	/**
	 * Removes the india wins navtex add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add that was removed
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public IndiaWinsNavtexAdd remove(long indiaWinsNavtexAddId)
		throws NoSuchIndiaWinsNavtexAddException;

	public IndiaWinsNavtexAdd updateImpl(IndiaWinsNavtexAdd indiaWinsNavtexAdd);

	/**
	 * Returns the india wins navtex add with the primary key or throws a <code>NoSuchIndiaWinsNavtexAddException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add
	 * @throws NoSuchIndiaWinsNavtexAddException if a india wins navtex add with the primary key could not be found
	 */
	public IndiaWinsNavtexAdd findByPrimaryKey(long indiaWinsNavtexAddId)
		throws NoSuchIndiaWinsNavtexAddException;

	/**
	 * Returns the india wins navtex add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexAddId the primary key of the india wins navtex add
	 * @return the india wins navtex add, or <code>null</code> if a india wins navtex add with the primary key could not be found
	 */
	public IndiaWinsNavtexAdd fetchByPrimaryKey(long indiaWinsNavtexAddId);

	/**
	 * Returns all the india wins navtex adds.
	 *
	 * @return the india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findAll();

	/**
	 * Returns a range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @return the range of india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator);

	/**
	 * Returns an ordered range of all the india wins navtex adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtex adds
	 * @param end the upper bound of the range of india wins navtex adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtex adds
	 */
	public java.util.List<IndiaWinsNavtexAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiaWinsNavtexAdd>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the india wins navtex adds from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of india wins navtex adds.
	 *
	 * @return the number of india wins navtex adds
	 */
	public int countAll();

}