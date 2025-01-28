/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiawinsNavareaAddException;
import com.nho.service.model.IndiawinsNavareaAdd;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the indiawins navarea add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddUtil
 * @generated
 */
@ProviderType
public interface IndiawinsNavareaAddPersistence
	extends BasePersistence<IndiawinsNavareaAdd> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiawinsNavareaAddUtil} to access the indiawins navarea add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId);

	/**
	 * Returns a range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of matching indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end);

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator);

	/**
	 * Returns an ordered range of all the indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findBygetlatitude_longitude(
		long indiaWinsNavareaId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	public IndiawinsNavareaAdd findBygetlatitude_longitude_First(
			long indiaWinsNavareaId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException;

	/**
	 * Returns the first indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	public IndiawinsNavareaAdd fetchBygetlatitude_longitude_First(
		long indiaWinsNavareaId,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator);

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a matching indiawins navarea add could not be found
	 */
	public IndiawinsNavareaAdd findBygetlatitude_longitude_Last(
			long indiaWinsNavareaId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException;

	/**
	 * Returns the last indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching indiawins navarea add, or <code>null</code> if a matching indiawins navarea add could not be found
	 */
	public IndiawinsNavareaAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsNavareaId,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator);

	/**
	 * Returns the indiawins navarea adds before and after the current indiawins navarea add in the ordered set where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiawinsNavareaAddId the primary key of the current indiawins navarea add
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public IndiawinsNavareaAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiawinsNavareaAddId, long indiaWinsNavareaId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiawinsNavareaAdd> orderByComparator)
		throws NoSuchIndiawinsNavareaAddException;

	/**
	 * Removes all the indiawins navarea adds where indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 */
	public void removeBygetlatitude_longitude(long indiaWinsNavareaId);

	/**
	 * Returns the number of indiawins navarea adds where indiaWinsNavareaId = &#63;.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching indiawins navarea adds
	 */
	public int countBygetlatitude_longitude(long indiaWinsNavareaId);

	/**
	 * Caches the indiawins navarea add in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdd the indiawins navarea add
	 */
	public void cacheResult(IndiawinsNavareaAdd indiawinsNavareaAdd);

	/**
	 * Caches the indiawins navarea adds in the entity cache if it is enabled.
	 *
	 * @param indiawinsNavareaAdds the indiawins navarea adds
	 */
	public void cacheResult(
		java.util.List<IndiawinsNavareaAdd> indiawinsNavareaAdds);

	/**
	 * Creates a new indiawins navarea add with the primary key. Does not add the indiawins navarea add to the database.
	 *
	 * @param indiawinsNavareaAddId the primary key for the new indiawins navarea add
	 * @return the new indiawins navarea add
	 */
	public IndiawinsNavareaAdd create(long indiawinsNavareaAddId);

	/**
	 * Removes the indiawins navarea add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add that was removed
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public IndiawinsNavareaAdd remove(long indiawinsNavareaAddId)
		throws NoSuchIndiawinsNavareaAddException;

	public IndiawinsNavareaAdd updateImpl(
		IndiawinsNavareaAdd indiawinsNavareaAdd);

	/**
	 * Returns the indiawins navarea add with the primary key or throws a <code>NoSuchIndiawinsNavareaAddException</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add
	 * @throws NoSuchIndiawinsNavareaAddException if a indiawins navarea add with the primary key could not be found
	 */
	public IndiawinsNavareaAdd findByPrimaryKey(long indiawinsNavareaAddId)
		throws NoSuchIndiawinsNavareaAddException;

	/**
	 * Returns the indiawins navarea add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiawinsNavareaAddId the primary key of the indiawins navarea add
	 * @return the indiawins navarea add, or <code>null</code> if a indiawins navarea add with the primary key could not be found
	 */
	public IndiawinsNavareaAdd fetchByPrimaryKey(long indiawinsNavareaAddId);

	/**
	 * Returns all the indiawins navarea adds.
	 *
	 * @return the indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findAll();

	/**
	 * Returns a range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @return the range of indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator);

	/**
	 * Returns an ordered range of all the indiawins navarea adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiawinsNavareaAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of indiawins navarea adds
	 * @param end the upper bound of the range of indiawins navarea adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of indiawins navarea adds
	 */
	public java.util.List<IndiawinsNavareaAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<IndiawinsNavareaAdd>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the indiawins navarea adds from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of indiawins navarea adds.
	 *
	 * @return the number of indiawins navarea adds
	 */
	public int countAll();

}