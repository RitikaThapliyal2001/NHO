/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import com.nho.service.exception.NoSuchIndiaWinsTAndPNoticeAddException;
import com.nho.service.model.IndiaWinsTAndPNoticeAdd;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the india wins t and p notice add service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddUtil
 * @generated
 */
@ProviderType
public interface IndiaWinsTAndPNoticeAddPersistence
	extends BasePersistence<IndiaWinsTAndPNoticeAdd> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link IndiaWinsTAndPNoticeAddUtil} to access the india wins t and p notice add persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the matching india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId);

	/**
	 * Returns a range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of matching india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end);

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator);

	/**
	 * Returns an ordered range of all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findBygetlatitude_longitude(
		long indiaWinsTAndPNoticesId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	public IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_First(
			long indiaWinsTAndPNoticesId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException;

	/**
	 * Returns the first india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	public IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_First(
		long indiaWinsTAndPNoticesId,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator);

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a matching india wins t and p notice add could not be found
	 */
	public IndiaWinsTAndPNoticeAdd findBygetlatitude_longitude_Last(
			long indiaWinsTAndPNoticesId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException;

	/**
	 * Returns the last india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins t and p notice add, or <code>null</code> if a matching india wins t and p notice add could not be found
	 */
	public IndiaWinsTAndPNoticeAdd fetchBygetlatitude_longitude_Last(
		long indiaWinsTAndPNoticesId,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator);

	/**
	 * Returns the india wins t and p notice adds before and after the current india wins t and p notice add in the ordered set where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the current india wins t and p notice add
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public IndiaWinsTAndPNoticeAdd[] findBygetlatitude_longitude_PrevAndNext(
			long indiaWinsTAndPNoticeAddId, long indiaWinsTAndPNoticesId,
			com.liferay.portal.kernel.util.OrderByComparator
				<IndiaWinsTAndPNoticeAdd> orderByComparator)
		throws NoSuchIndiaWinsTAndPNoticeAddException;

	/**
	 * Removes all the india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63; from the database.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 */
	public void removeBygetlatitude_longitude(long indiaWinsTAndPNoticesId);

	/**
	 * Returns the number of india wins t and p notice adds where indiaWinsTAndPNoticesId = &#63;.
	 *
	 * @param indiaWinsTAndPNoticesId the india wins t and p notices ID
	 * @return the number of matching india wins t and p notice adds
	 */
	public int countBygetlatitude_longitude(long indiaWinsTAndPNoticesId);

	/**
	 * Caches the india wins t and p notice add in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdd the india wins t and p notice add
	 */
	public void cacheResult(IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd);

	/**
	 * Caches the india wins t and p notice adds in the entity cache if it is enabled.
	 *
	 * @param indiaWinsTAndPNoticeAdds the india wins t and p notice adds
	 */
	public void cacheResult(
		java.util.List<IndiaWinsTAndPNoticeAdd> indiaWinsTAndPNoticeAdds);

	/**
	 * Creates a new india wins t and p notice add with the primary key. Does not add the india wins t and p notice add to the database.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key for the new india wins t and p notice add
	 * @return the new india wins t and p notice add
	 */
	public IndiaWinsTAndPNoticeAdd create(long indiaWinsTAndPNoticeAddId);

	/**
	 * Removes the india wins t and p notice add with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add that was removed
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public IndiaWinsTAndPNoticeAdd remove(long indiaWinsTAndPNoticeAddId)
		throws NoSuchIndiaWinsTAndPNoticeAddException;

	public IndiaWinsTAndPNoticeAdd updateImpl(
		IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd);

	/**
	 * Returns the india wins t and p notice add with the primary key or throws a <code>NoSuchIndiaWinsTAndPNoticeAddException</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add
	 * @throws NoSuchIndiaWinsTAndPNoticeAddException if a india wins t and p notice add with the primary key could not be found
	 */
	public IndiaWinsTAndPNoticeAdd findByPrimaryKey(
			long indiaWinsTAndPNoticeAddId)
		throws NoSuchIndiaWinsTAndPNoticeAddException;

	/**
	 * Returns the india wins t and p notice add with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsTAndPNoticeAddId the primary key of the india wins t and p notice add
	 * @return the india wins t and p notice add, or <code>null</code> if a india wins t and p notice add with the primary key could not be found
	 */
	public IndiaWinsTAndPNoticeAdd fetchByPrimaryKey(
		long indiaWinsTAndPNoticeAddId);

	/**
	 * Returns all the india wins t and p notice adds.
	 *
	 * @return the india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findAll();

	/**
	 * Returns a range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @return the range of india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator);

	/**
	 * Returns an ordered range of all the india wins t and p notice adds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsTAndPNoticeAddModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins t and p notice adds
	 * @param end the upper bound of the range of india wins t and p notice adds (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins t and p notice adds
	 */
	public java.util.List<IndiaWinsTAndPNoticeAdd> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator
			<IndiaWinsTAndPNoticeAdd> orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the india wins t and p notice adds from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of india wins t and p notice adds.
	 *
	 * @return the number of india wins t and p notice adds
	 */
	public int countAll();

}