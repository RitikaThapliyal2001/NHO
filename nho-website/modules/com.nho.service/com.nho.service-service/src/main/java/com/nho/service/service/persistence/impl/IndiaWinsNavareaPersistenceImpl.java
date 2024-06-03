/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.StringUtil;

import com.nho.service.exception.NoSuchIndiaWinsNavareaException;
import com.nho.service.model.IndiaWinsNavarea;
import com.nho.service.model.IndiaWinsNavareaTable;
import com.nho.service.model.impl.IndiaWinsNavareaImpl;
import com.nho.service.model.impl.IndiaWinsNavareaModelImpl;
import com.nho.service.service.persistence.IndiaWinsNavareaPersistence;
import com.nho.service.service.persistence.IndiaWinsNavareaUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the india wins navarea service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsNavareaPersistence.class)
public class IndiaWinsNavareaPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsNavarea>
	implements IndiaWinsNavareaPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsNavareaUtil</code> to access the india wins navarea persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsNavareaImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetIndiaWinNavareaData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byStatus;
	private FinderPath _finderPathCountBygetIndiaWinNavareaData_byStatus;

	/**
	 * Returns all the india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status) {

		return findBygetIndiaWinNavareaData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end) {

		return findBygetIndiaWinNavareaData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return findBygetIndiaWinNavareaData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byStatus(
		String status, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIndiaWinNavareaData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IndiaWinsNavarea> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavarea>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavarea indiaWinsNavarea : list) {
					if (!status.equals(indiaWinsNavarea.getStatus())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
				}

				list = (List<IndiaWinsNavarea>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_First(
			String status,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			fetchBygetIndiaWinNavareaData_byStatus_First(
				status, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the first india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_First(
		String status, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		List<IndiaWinsNavarea> list = findBygetIndiaWinNavareaData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byStatus_Last(
			String status,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			fetchBygetIndiaWinNavareaData_byStatus_Last(
				status, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the last india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byStatus_Last(
		String status, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		int count = countBygetIndiaWinNavareaData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavarea> list = findBygetIndiaWinNavareaData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where status = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea[] findBygetIndiaWinNavareaData_byStatus_PrevAndNext(
			long indiaWinsNavareaId, String status,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		status = Objects.toString(status, "");

		IndiaWinsNavarea indiaWinsNavarea = findByPrimaryKey(
			indiaWinsNavareaId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavarea[] array = new IndiaWinsNavareaImpl[3];

			array[0] = getBygetIndiaWinNavareaData_byStatus_PrevAndNext(
				session, indiaWinsNavarea, status, orderByComparator, true);

			array[1] = indiaWinsNavarea;

			array[2] = getBygetIndiaWinNavareaData_byStatus_PrevAndNext(
				session, indiaWinsNavarea, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavarea getBygetIndiaWinNavareaData_byStatus_PrevAndNext(
		Session session, IndiaWinsNavarea indiaWinsNavarea, String status,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindStatus) {
			queryPos.add(status);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavarea)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavarea> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navareas where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetIndiaWinNavareaData_byStatus(String status) {
		for (IndiaWinsNavarea indiaWinsNavarea :
				findBygetIndiaWinNavareaData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsNavarea);
		}
	}

	/**
	 * Returns the number of india wins navareas where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching india wins navareas
	 */
	@Override
	public int countBygetIndiaWinNavareaData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath =
			_finderPathCountBygetIndiaWinNavareaData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREA_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_2 =
			"indiaWinsNavarea.status = ?";

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYSTATUS_STATUS_3 =
			"(indiaWinsNavarea.status IS NULL OR indiaWinsNavarea.status = '')";

	private FinderPath _finderPathWithPaginationFindBystatusOfNavarea;
	private FinderPath _finderPathWithoutPaginationFindBystatusOfNavarea;
	private FinderPath _finderPathCountBystatusOfNavarea;

	/**
	 * Returns all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea) {

		return findBystatusOfNavarea(
			statusOfNavarea, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end) {

		return findBystatusOfNavarea(statusOfNavarea, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return findBystatusOfNavarea(
			statusOfNavarea, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where statusOfNavarea = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBystatusOfNavarea(
		String statusOfNavarea, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		statusOfNavarea = Objects.toString(statusOfNavarea, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBystatusOfNavarea;
				finderArgs = new Object[] {statusOfNavarea};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBystatusOfNavarea;
			finderArgs = new Object[] {
				statusOfNavarea, start, end, orderByComparator
			};
		}

		List<IndiaWinsNavarea> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavarea>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavarea indiaWinsNavarea : list) {
					if (!statusOfNavarea.equals(
							indiaWinsNavarea.getStatusOfNavarea())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

			boolean bindStatusOfNavarea = false;

			if (statusOfNavarea.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_3);
			}
			else {
				bindStatusOfNavarea = true;

				sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusOfNavarea) {
					queryPos.add(statusOfNavarea);
				}

				list = (List<IndiaWinsNavarea>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBystatusOfNavarea_First(
			String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea = fetchBystatusOfNavarea_First(
			statusOfNavarea, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusOfNavarea=");
		sb.append(statusOfNavarea);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the first india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBystatusOfNavarea_First(
		String statusOfNavarea,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		List<IndiaWinsNavarea> list = findBystatusOfNavarea(
			statusOfNavarea, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBystatusOfNavarea_Last(
			String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea = fetchBystatusOfNavarea_Last(
			statusOfNavarea, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("statusOfNavarea=");
		sb.append(statusOfNavarea);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the last india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBystatusOfNavarea_Last(
		String statusOfNavarea,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		int count = countBystatusOfNavarea(statusOfNavarea);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavarea> list = findBystatusOfNavarea(
			statusOfNavarea, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where statusOfNavarea = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param statusOfNavarea the status of navarea
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea[] findBystatusOfNavarea_PrevAndNext(
			long indiaWinsNavareaId, String statusOfNavarea,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		statusOfNavarea = Objects.toString(statusOfNavarea, "");

		IndiaWinsNavarea indiaWinsNavarea = findByPrimaryKey(
			indiaWinsNavareaId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavarea[] array = new IndiaWinsNavareaImpl[3];

			array[0] = getBystatusOfNavarea_PrevAndNext(
				session, indiaWinsNavarea, statusOfNavarea, orderByComparator,
				true);

			array[1] = indiaWinsNavarea;

			array[2] = getBystatusOfNavarea_PrevAndNext(
				session, indiaWinsNavarea, statusOfNavarea, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavarea getBystatusOfNavarea_PrevAndNext(
		Session session, IndiaWinsNavarea indiaWinsNavarea,
		String statusOfNavarea,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

		boolean bindStatusOfNavarea = false;

		if (statusOfNavarea.isEmpty()) {
			sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_3);
		}
		else {
			bindStatusOfNavarea = true;

			sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindStatusOfNavarea) {
			queryPos.add(statusOfNavarea);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavarea)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavarea> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navareas where statusOfNavarea = &#63; from the database.
	 *
	 * @param statusOfNavarea the status of navarea
	 */
	@Override
	public void removeBystatusOfNavarea(String statusOfNavarea) {
		for (IndiaWinsNavarea indiaWinsNavarea :
				findBystatusOfNavarea(
					statusOfNavarea, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(indiaWinsNavarea);
		}
	}

	/**
	 * Returns the number of india wins navareas where statusOfNavarea = &#63;.
	 *
	 * @param statusOfNavarea the status of navarea
	 * @return the number of matching india wins navareas
	 */
	@Override
	public int countBystatusOfNavarea(String statusOfNavarea) {
		statusOfNavarea = Objects.toString(statusOfNavarea, "");

		FinderPath finderPath = _finderPathCountBystatusOfNavarea;

		Object[] finderArgs = new Object[] {statusOfNavarea};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREA_WHERE);

			boolean bindStatusOfNavarea = false;

			if (statusOfNavarea.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_3);
			}
			else {
				bindStatusOfNavarea = true;

				sb.append(_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatusOfNavarea) {
					queryPos.add(statusOfNavarea);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_2 =
			"indiaWinsNavarea.statusOfNavarea = ?";

	private static final String
		_FINDER_COLUMN_STATUSOFNAVAREA_STATUSOFNAVAREA_3 =
			"(indiaWinsNavarea.statusOfNavarea IS NULL OR indiaWinsNavarea.statusOfNavarea = '')";

	private FinderPath
		_finderPathWithPaginationFindBygetIndiaWinNavareaData_byChartNum;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byChartNum;
	private FinderPath _finderPathCountBygetIndiaWinNavareaData_byChartNum;

	/**
	 * Returns all the india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byChartNum(
		String charts) {

		return findBygetIndiaWinNavareaData_byChartNum(
			charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byChartNum(
		String charts, int start, int end) {

		return findBygetIndiaWinNavareaData_byChartNum(
			charts, start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return findBygetIndiaWinNavareaData_byChartNum(
			charts, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navareas where charts = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param charts the charts
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findBygetIndiaWinNavareaData_byChartNum(
		String charts, int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byChartNum;
				finderArgs = new Object[] {charts};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIndiaWinNavareaData_byChartNum;
			finderArgs = new Object[] {charts, start, end, orderByComparator};
		}

		List<IndiaWinsNavarea> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavarea>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IndiaWinsNavarea indiaWinsNavarea : list) {
					if (!charts.equals(indiaWinsNavarea.getCharts())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				list = (List<IndiaWinsNavarea>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byChartNum_First(
			String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			fetchBygetIndiaWinNavareaData_byChartNum_First(
				charts, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the first india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byChartNum_First(
		String charts, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		List<IndiaWinsNavarea> list = findBygetIndiaWinNavareaData_byChartNum(
			charts, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetIndiaWinNavareaData_byChartNum_Last(
			String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			fetchBygetIndiaWinNavareaData_byChartNum_Last(
				charts, orderByComparator);

		if (indiaWinsNavarea != null) {
			return indiaWinsNavarea;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("charts=");
		sb.append(charts);

		sb.append("}");

		throw new NoSuchIndiaWinsNavareaException(sb.toString());
	}

	/**
	 * Returns the last india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetIndiaWinNavareaData_byChartNum_Last(
		String charts, OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		int count = countBygetIndiaWinNavareaData_byChartNum(charts);

		if (count == 0) {
			return null;
		}

		List<IndiaWinsNavarea> list = findBygetIndiaWinNavareaData_byChartNum(
			charts, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the india wins navareas before and after the current india wins navarea in the ordered set where charts = &#63;.
	 *
	 * @param indiaWinsNavareaId the primary key of the current india wins navarea
	 * @param charts the charts
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea[]
			findBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				long indiaWinsNavareaId, String charts,
				OrderByComparator<IndiaWinsNavarea> orderByComparator)
		throws NoSuchIndiaWinsNavareaException {

		charts = Objects.toString(charts, "");

		IndiaWinsNavarea indiaWinsNavarea = findByPrimaryKey(
			indiaWinsNavareaId);

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavarea[] array = new IndiaWinsNavareaImpl[3];

			array[0] = getBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				session, indiaWinsNavarea, charts, orderByComparator, true);

			array[1] = indiaWinsNavarea;

			array[2] = getBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
				session, indiaWinsNavarea, charts, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IndiaWinsNavarea
		getBygetIndiaWinNavareaData_byChartNum_PrevAndNext(
			Session session, IndiaWinsNavarea indiaWinsNavarea, String charts,
			OrderByComparator<IndiaWinsNavarea> orderByComparator,
			boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

		boolean bindCharts = false;

		if (charts.isEmpty()) {
			sb.append(
				_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_3);
		}
		else {
			bindCharts = true;

			sb.append(
				_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindCharts) {
			queryPos.add(charts);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						indiaWinsNavarea)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IndiaWinsNavarea> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the india wins navareas where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 */
	@Override
	public void removeBygetIndiaWinNavareaData_byChartNum(String charts) {
		for (IndiaWinsNavarea indiaWinsNavarea :
				findBygetIndiaWinNavareaData_byChartNum(
					charts, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(indiaWinsNavarea);
		}
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	@Override
	public int countBygetIndiaWinNavareaData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath =
			_finderPathCountBygetIndiaWinNavareaData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsNavarea.charts = ?";

	private static final String
		_FINDER_COLUMN_GETINDIAWINNAVAREADATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsNavarea.charts IS NULL OR indiaWinsNavarea.charts = '')";

	private FinderPath _finderPathFetchBygetNavareaData_byChartNum;
	private FinderPath _finderPathCountBygetNavareaData_byChartNum;

	/**
	 * Returns the india wins navarea where charts = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetNavareaData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea = fetchBygetNavareaData_byChartNum(
			charts);

		if (indiaWinsNavarea == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsNavareaException(sb.toString());
		}

		return indiaWinsNavarea;
	}

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNum(String charts) {
		return fetchBygetNavareaData_byChartNum(charts, true);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNum(
		String charts, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetNavareaData_byChartNum, finderArgs, this);
		}

		if (result instanceof IndiaWinsNavarea) {
			IndiaWinsNavarea indiaWinsNavarea = (IndiaWinsNavarea)result;

			if (!Objects.equals(charts, indiaWinsNavarea.getCharts())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				List<IndiaWinsNavarea> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetNavareaData_byChartNum,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {charts};
							}

							_log.warn(
								"IndiaWinsNavareaPersistenceImpl.fetchBygetNavareaData_byChartNum(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsNavarea indiaWinsNavarea = list.get(0);

					result = indiaWinsNavarea;

					cacheResult(indiaWinsNavarea);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (IndiaWinsNavarea)result;
		}
	}

	/**
	 * Removes the india wins navarea where charts = &#63; from the database.
	 *
	 * @param charts the charts
	 * @return the india wins navarea that was removed
	 */
	@Override
	public IndiaWinsNavarea removeBygetNavareaData_byChartNum(String charts)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea = findBygetNavareaData_byChartNum(
			charts);

		return remove(indiaWinsNavarea);
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63;.
	 *
	 * @param charts the charts
	 * @return the number of matching india wins navareas
	 */
	@Override
	public int countBygetNavareaData_byChartNum(String charts) {
		charts = Objects.toString(charts, "");

		FinderPath finderPath = _finderPathCountBygetNavareaData_byChartNum;

		Object[] finderArgs = new Object[] {charts};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_2 =
			"indiaWinsNavarea.charts = ?";

	private static final String
		_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUM_CHARTS_3 =
			"(indiaWinsNavarea.charts IS NULL OR indiaWinsNavarea.charts = '')";

	private FinderPath _finderPathFetchBygetNavareaData_byChartNumAndId;
	private FinderPath _finderPathCountBygetNavareaData_byChartNumAndId;

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea findBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			fetchBygetNavareaData_byChartNumAndId(charts, indiaWinsNavareaId);

		if (indiaWinsNavarea == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("charts=");
			sb.append(charts);

			sb.append(", indiaWinsNavareaId=");
			sb.append(indiaWinsNavareaId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchIndiaWinsNavareaException(sb.toString());
		}

		return indiaWinsNavarea;
	}

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId) {

		return fetchBygetNavareaData_byChartNumAndId(
			charts, indiaWinsNavareaId, true);
	}

	/**
	 * Returns the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching india wins navarea, or <code>null</code> if a matching india wins navarea could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId, boolean useFinderCache) {

		charts = Objects.toString(charts, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {charts, indiaWinsNavareaId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBygetNavareaData_byChartNumAndId, finderArgs,
				this);
		}

		if (result instanceof IndiaWinsNavarea) {
			IndiaWinsNavarea indiaWinsNavarea = (IndiaWinsNavarea)result;

			if (!Objects.equals(charts, indiaWinsNavarea.getCharts()) ||
				(indiaWinsNavareaId !=
					indiaWinsNavarea.getIndiaWinsNavareaId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_INDIAWINSNAVAREAID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsNavareaId);

				List<IndiaWinsNavarea> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBygetNavareaData_byChartNumAndId,
							finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {
									charts, indiaWinsNavareaId
								};
							}

							_log.warn(
								"IndiaWinsNavareaPersistenceImpl.fetchBygetNavareaData_byChartNumAndId(String, long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					IndiaWinsNavarea indiaWinsNavarea = list.get(0);

					result = indiaWinsNavarea;

					cacheResult(indiaWinsNavarea);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (IndiaWinsNavarea)result;
		}
	}

	/**
	 * Removes the india wins navarea where charts = &#63; and indiaWinsNavareaId = &#63; from the database.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the india wins navarea that was removed
	 */
	@Override
	public IndiaWinsNavarea removeBygetNavareaData_byChartNumAndId(
			String charts, long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea =
			findBygetNavareaData_byChartNumAndId(charts, indiaWinsNavareaId);

		return remove(indiaWinsNavarea);
	}

	/**
	 * Returns the number of india wins navareas where charts = &#63; and indiaWinsNavareaId = &#63;.
	 *
	 * @param charts the charts
	 * @param indiaWinsNavareaId the india wins navarea ID
	 * @return the number of matching india wins navareas
	 */
	@Override
	public int countBygetNavareaData_byChartNumAndId(
		String charts, long indiaWinsNavareaId) {

		charts = Objects.toString(charts, "");

		FinderPath finderPath =
			_finderPathCountBygetNavareaData_byChartNumAndId;

		Object[] finderArgs = new Object[] {charts, indiaWinsNavareaId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_INDIAWINSNAVAREA_WHERE);

			boolean bindCharts = false;

			if (charts.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_3);
			}
			else {
				bindCharts = true;

				sb.append(
					_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_2);
			}

			sb.append(
				_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_INDIAWINSNAVAREAID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindCharts) {
					queryPos.add(charts);
				}

				queryPos.add(indiaWinsNavareaId);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String
		_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_2 =
			"indiaWinsNavarea.charts = ? AND ";

	private static final String
		_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_CHARTS_3 =
			"(indiaWinsNavarea.charts IS NULL OR indiaWinsNavarea.charts = '') AND ";

	private static final String
		_FINDER_COLUMN_GETNAVAREADATA_BYCHARTNUMANDID_INDIAWINSNAVAREAID_2 =
			"indiaWinsNavarea.indiaWinsNavareaId = ?";

	public IndiaWinsNavareaPersistenceImpl() {
		setModelClass(IndiaWinsNavarea.class);

		setModelImplClass(IndiaWinsNavareaImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsNavareaTable.INSTANCE);
	}

	/**
	 * Caches the india wins navarea in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavarea the india wins navarea
	 */
	@Override
	public void cacheResult(IndiaWinsNavarea indiaWinsNavarea) {
		entityCache.putResult(
			IndiaWinsNavareaImpl.class, indiaWinsNavarea.getPrimaryKey(),
			indiaWinsNavarea);

		finderCache.putResult(
			_finderPathFetchBygetNavareaData_byChartNum,
			new Object[] {indiaWinsNavarea.getCharts()}, indiaWinsNavarea);

		finderCache.putResult(
			_finderPathFetchBygetNavareaData_byChartNumAndId,
			new Object[] {
				indiaWinsNavarea.getCharts(),
				indiaWinsNavarea.getIndiaWinsNavareaId()
			},
			indiaWinsNavarea);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins navareas in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavareas the india wins navareas
	 */
	@Override
	public void cacheResult(List<IndiaWinsNavarea> indiaWinsNavareas) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsNavareas.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsNavarea indiaWinsNavarea : indiaWinsNavareas) {
			if (entityCache.getResult(
					IndiaWinsNavareaImpl.class,
					indiaWinsNavarea.getPrimaryKey()) == null) {

				cacheResult(indiaWinsNavarea);
			}
		}
	}

	/**
	 * Clears the cache for all india wins navareas.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsNavareaImpl.class);

		finderCache.clearCache(IndiaWinsNavareaImpl.class);
	}

	/**
	 * Clears the cache for the india wins navarea.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsNavarea indiaWinsNavarea) {
		entityCache.removeResult(IndiaWinsNavareaImpl.class, indiaWinsNavarea);
	}

	@Override
	public void clearCache(List<IndiaWinsNavarea> indiaWinsNavareas) {
		for (IndiaWinsNavarea indiaWinsNavarea : indiaWinsNavareas) {
			entityCache.removeResult(
				IndiaWinsNavareaImpl.class, indiaWinsNavarea);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsNavareaImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IndiaWinsNavareaImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		IndiaWinsNavareaModelImpl indiaWinsNavareaModelImpl) {

		Object[] args = new Object[] {indiaWinsNavareaModelImpl.getCharts()};

		finderCache.putResult(
			_finderPathCountBygetNavareaData_byChartNum, args, Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetNavareaData_byChartNum, args,
			indiaWinsNavareaModelImpl);

		args = new Object[] {
			indiaWinsNavareaModelImpl.getCharts(),
			indiaWinsNavareaModelImpl.getIndiaWinsNavareaId()
		};

		finderCache.putResult(
			_finderPathCountBygetNavareaData_byChartNumAndId, args,
			Long.valueOf(1));
		finderCache.putResult(
			_finderPathFetchBygetNavareaData_byChartNumAndId, args,
			indiaWinsNavareaModelImpl);
	}

	/**
	 * Creates a new india wins navarea with the primary key. Does not add the india wins navarea to the database.
	 *
	 * @param indiaWinsNavareaId the primary key for the new india wins navarea
	 * @return the new india wins navarea
	 */
	@Override
	public IndiaWinsNavarea create(long indiaWinsNavareaId) {
		IndiaWinsNavarea indiaWinsNavarea = new IndiaWinsNavareaImpl();

		indiaWinsNavarea.setNew(true);
		indiaWinsNavarea.setPrimaryKey(indiaWinsNavareaId);

		indiaWinsNavarea.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsNavarea;
	}

	/**
	 * Removes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea remove(long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException {

		return remove((Serializable)indiaWinsNavareaId);
	}

	/**
	 * Removes the india wins navarea with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins navarea
	 * @return the india wins navarea that was removed
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea remove(Serializable primaryKey)
		throws NoSuchIndiaWinsNavareaException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavarea indiaWinsNavarea = (IndiaWinsNavarea)session.get(
				IndiaWinsNavareaImpl.class, primaryKey);

			if (indiaWinsNavarea == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsNavareaException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsNavarea);
		}
		catch (NoSuchIndiaWinsNavareaException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected IndiaWinsNavarea removeImpl(IndiaWinsNavarea indiaWinsNavarea) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsNavarea)) {
				indiaWinsNavarea = (IndiaWinsNavarea)session.get(
					IndiaWinsNavareaImpl.class,
					indiaWinsNavarea.getPrimaryKeyObj());
			}

			if (indiaWinsNavarea != null) {
				session.delete(indiaWinsNavarea);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsNavarea != null) {
			clearCache(indiaWinsNavarea);
		}

		return indiaWinsNavarea;
	}

	@Override
	public IndiaWinsNavarea updateImpl(IndiaWinsNavarea indiaWinsNavarea) {
		boolean isNew = indiaWinsNavarea.isNew();

		if (!(indiaWinsNavarea instanceof IndiaWinsNavareaModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsNavarea.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsNavarea);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsNavarea proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsNavarea implementation " +
					indiaWinsNavarea.getClass());
		}

		IndiaWinsNavareaModelImpl indiaWinsNavareaModelImpl =
			(IndiaWinsNavareaModelImpl)indiaWinsNavarea;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsNavarea.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsNavarea.setCreateDate(date);
			}
			else {
				indiaWinsNavarea.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsNavareaModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsNavarea.setModifiedDate(date);
			}
			else {
				indiaWinsNavarea.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsNavarea);
			}
			else {
				indiaWinsNavarea = (IndiaWinsNavarea)session.merge(
					indiaWinsNavarea);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsNavareaImpl.class, indiaWinsNavareaModelImpl, false, true);

		cacheUniqueFindersCache(indiaWinsNavareaModelImpl);

		if (isNew) {
			indiaWinsNavarea.setNew(false);
		}

		indiaWinsNavarea.resetOriginalValues();

		return indiaWinsNavarea;
	}

	/**
	 * Returns the india wins navarea with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsNavareaException {

		IndiaWinsNavarea indiaWinsNavarea = fetchByPrimaryKey(primaryKey);

		if (indiaWinsNavarea == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsNavareaException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsNavarea;
	}

	/**
	 * Returns the india wins navarea with the primary key or throws a <code>NoSuchIndiaWinsNavareaException</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea
	 * @throws NoSuchIndiaWinsNavareaException if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea findByPrimaryKey(long indiaWinsNavareaId)
		throws NoSuchIndiaWinsNavareaException {

		return findByPrimaryKey((Serializable)indiaWinsNavareaId);
	}

	/**
	 * Returns the india wins navarea with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavareaId the primary key of the india wins navarea
	 * @return the india wins navarea, or <code>null</code> if a india wins navarea with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavarea fetchByPrimaryKey(long indiaWinsNavareaId) {
		return fetchByPrimaryKey((Serializable)indiaWinsNavareaId);
	}

	/**
	 * Returns all the india wins navareas.
	 *
	 * @return the india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @return the range of india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navareas.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavareaModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navareas
	 * @param end the upper bound of the range of india wins navareas (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navareas
	 */
	@Override
	public List<IndiaWinsNavarea> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavarea> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<IndiaWinsNavarea> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavarea>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSNAVAREA);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSNAVAREA;

				sql = sql.concat(IndiaWinsNavareaModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsNavarea>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the india wins navareas from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsNavarea indiaWinsNavarea : findAll()) {
			remove(indiaWinsNavarea);
		}
	}

	/**
	 * Returns the number of india wins navareas.
	 *
	 * @return the number of india wins navareas
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INDIAWINSNAVAREA);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "indiaWinsNavareaId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSNAVAREA;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsNavareaModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins navarea persistence.
	 */
	@Activate
	public void activate() {
		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindBygetIndiaWinNavareaData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIndiaWinNavareaData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIndiaWinNavareaData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetIndiaWinNavareaData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIndiaWinNavareaData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathWithPaginationFindBystatusOfNavarea = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBystatusOfNavarea",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"statusOfNavarea"}, true);

		_finderPathWithoutPaginationFindBystatusOfNavarea = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBystatusOfNavarea",
			new String[] {String.class.getName()},
			new String[] {"statusOfNavarea"}, true);

		_finderPathCountBystatusOfNavarea = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBystatusOfNavarea",
			new String[] {String.class.getName()},
			new String[] {"statusOfNavarea"}, false);

		_finderPathWithPaginationFindBygetIndiaWinNavareaData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIndiaWinNavareaData_byChartNum",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"charts"}, true);

		_finderPathWithoutPaginationFindBygetIndiaWinNavareaData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIndiaWinNavareaData_byChartNum",
				new String[] {String.class.getName()}, new String[] {"charts"},
				true);

		_finderPathCountBygetIndiaWinNavareaData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIndiaWinNavareaData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetNavareaData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetNavareaData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			true);

		_finderPathCountBygetNavareaData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetNavareaData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"charts"},
			false);

		_finderPathFetchBygetNavareaData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBygetNavareaData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsNavareaId"}, true);

		_finderPathCountBygetNavareaData_byChartNumAndId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetNavareaData_byChartNumAndId",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"charts", "indiaWinsNavareaId"}, false);

		IndiaWinsNavareaUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsNavareaUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsNavareaImpl.class.getName());
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = NHOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_INDIAWINSNAVAREA =
		"SELECT indiaWinsNavarea FROM IndiaWinsNavarea indiaWinsNavarea";

	private static final String _SQL_SELECT_INDIAWINSNAVAREA_WHERE =
		"SELECT indiaWinsNavarea FROM IndiaWinsNavarea indiaWinsNavarea WHERE ";

	private static final String _SQL_COUNT_INDIAWINSNAVAREA =
		"SELECT COUNT(indiaWinsNavarea) FROM IndiaWinsNavarea indiaWinsNavarea";

	private static final String _SQL_COUNT_INDIAWINSNAVAREA_WHERE =
		"SELECT COUNT(indiaWinsNavarea) FROM IndiaWinsNavarea indiaWinsNavarea WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "indiaWinsNavarea.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsNavarea exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IndiaWinsNavarea exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsNavareaPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}