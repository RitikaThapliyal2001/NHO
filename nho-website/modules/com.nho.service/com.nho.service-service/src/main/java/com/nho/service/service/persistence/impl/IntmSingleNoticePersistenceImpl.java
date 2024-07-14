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

import com.nho.service.exception.NoSuchIntmSingleNoticeException;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.model.IntmSingleNoticeTable;
import com.nho.service.model.impl.IntmSingleNoticeImpl;
import com.nho.service.model.impl.IntmSingleNoticeModelImpl;
import com.nho.service.service.persistence.IntmSingleNoticePersistence;
import com.nho.service.service.persistence.IntmSingleNoticeUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the intm single notice service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IntmSingleNoticePersistence.class)
public class IntmSingleNoticePersistenceImpl
	extends BasePersistenceImpl<IntmSingleNotice>
	implements IntmSingleNoticePersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IntmSingleNoticeUtil</code> to access the intm single notice persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IntmSingleNoticeImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath
		_finderPathWithPaginationFindBygetIntSingleNoticeData_byStatus;
	private FinderPath
		_finderPathWithoutPaginationFindBygetIntSingleNoticeData_byStatus;
	private FinderPath _finderPathCountBygetIntSingleNoticeData_byStatus;

	/**
	 * Returns all the intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status) {

		return findBygetIntSingleNoticeData_byStatus(
			status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end) {

		return findBygetIntSingleNoticeData_byStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return findBygetIntSingleNoticeData_byStatus(
			status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm single notices where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntSingleNoticeData_byStatus(
		String status, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIntSingleNoticeData_byStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath =
				_finderPathWithPaginationFindBygetIntSingleNoticeData_byStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<IntmSingleNotice> list = null;

		if (useFinderCache) {
			list = (List<IntmSingleNotice>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IntmSingleNotice intmSingleNotice : list) {
					if (!status.equals(intmSingleNotice.getStatus())) {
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

			sb.append(_SQL_SELECT_INTMSINGLENOTICE_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IntmSingleNoticeModelImpl.ORDER_BY_JPQL);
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

				list = (List<IntmSingleNotice>)QueryUtil.list(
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
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice findBygetIntSingleNoticeData_byStatus_First(
			String status,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		IntmSingleNotice intmSingleNotice =
			fetchBygetIntSingleNoticeData_byStatus_First(
				status, orderByComparator);

		if (intmSingleNotice != null) {
			return intmSingleNotice;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmSingleNoticeException(sb.toString());
	}

	/**
	 * Returns the first intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_First(
		String status, OrderByComparator<IntmSingleNotice> orderByComparator) {

		List<IntmSingleNotice> list = findBygetIntSingleNoticeData_byStatus(
			status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice findBygetIntSingleNoticeData_byStatus_Last(
			String status,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		IntmSingleNotice intmSingleNotice =
			fetchBygetIntSingleNoticeData_byStatus_Last(
				status, orderByComparator);

		if (intmSingleNotice != null) {
			return intmSingleNotice;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchIntmSingleNoticeException(sb.toString());
	}

	/**
	 * Returns the last intm single notice in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice fetchBygetIntSingleNoticeData_byStatus_Last(
		String status, OrderByComparator<IntmSingleNotice> orderByComparator) {

		int count = countBygetIntSingleNoticeData_byStatus(status);

		if (count == 0) {
			return null;
		}

		List<IntmSingleNotice> list = findBygetIntSingleNoticeData_byStatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where status = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice[] findBygetIntSingleNoticeData_byStatus_PrevAndNext(
			long intmSingleNoticeId, String status,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		status = Objects.toString(status, "");

		IntmSingleNotice intmSingleNotice = findByPrimaryKey(
			intmSingleNoticeId);

		Session session = null;

		try {
			session = openSession();

			IntmSingleNotice[] array = new IntmSingleNoticeImpl[3];

			array[0] = getBygetIntSingleNoticeData_byStatus_PrevAndNext(
				session, intmSingleNotice, status, orderByComparator, true);

			array[1] = intmSingleNotice;

			array[2] = getBygetIntSingleNoticeData_byStatus_PrevAndNext(
				session, intmSingleNotice, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IntmSingleNotice getBygetIntSingleNoticeData_byStatus_PrevAndNext(
		Session session, IntmSingleNotice intmSingleNotice, String status,
		OrderByComparator<IntmSingleNotice> orderByComparator,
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

		sb.append(_SQL_SELECT_INTMSINGLENOTICE_WHERE);

		boolean bindStatus = false;

		if (status.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_3);
		}
		else {
			bindStatus = true;

			sb.append(_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_2);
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
			sb.append(IntmSingleNoticeModelImpl.ORDER_BY_JPQL);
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
						intmSingleNotice)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IntmSingleNotice> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm single notices where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBygetIntSingleNoticeData_byStatus(String status) {
		for (IntmSingleNotice intmSingleNotice :
				findBygetIntSingleNoticeData_byStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(intmSingleNotice);
		}
	}

	/**
	 * Returns the number of intm single notices where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching intm single notices
	 */
	@Override
	public int countBygetIntSingleNoticeData_byStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath =
			_finderPathCountBygetIntSingleNoticeData_byStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMSINGLENOTICE_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(
					_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(
					_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_2);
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
		_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_2 =
			"intmSingleNotice.status = ?";

	private static final String
		_FINDER_COLUMN_GETINTSINGLENOTICEDATA_BYSTATUS_STATUS_3 =
			"(intmSingleNotice.status IS NULL OR intmSingleNotice.status = '')";

	private FinderPath _finderPathWithPaginationFindBygetIntmData_byChartNum;
	private FinderPath _finderPathWithoutPaginationFindBygetIntmData_byChartNum;
	private FinderPath _finderPathCountBygetIntmData_byChartNum;

	/**
	 * Returns all the intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum) {

		return findBygetIntmData_byChartNum(
			noticeNum, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end) {

		return findBygetIntmData_byChartNum(noticeNum, start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return findBygetIntmData_byChartNum(
			noticeNum, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm single notices where noticeNum = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param noticeNum the notice num
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findBygetIntmData_byChartNum(
		String noticeNum, int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
		boolean useFinderCache) {

		noticeNum = Objects.toString(noticeNum, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath =
					_finderPathWithoutPaginationFindBygetIntmData_byChartNum;
				finderArgs = new Object[] {noticeNum};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBygetIntmData_byChartNum;
			finderArgs = new Object[] {
				noticeNum, start, end, orderByComparator
			};
		}

		List<IntmSingleNotice> list = null;

		if (useFinderCache) {
			list = (List<IntmSingleNotice>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (IntmSingleNotice intmSingleNotice : list) {
					if (!noticeNum.equals(intmSingleNotice.getNoticeNum())) {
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

			sb.append(_SQL_SELECT_INTMSINGLENOTICE_WHERE);

			boolean bindNoticeNum = false;

			if (noticeNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_3);
			}
			else {
				bindNoticeNum = true;

				sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(IntmSingleNoticeModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindNoticeNum) {
					queryPos.add(noticeNum);
				}

				list = (List<IntmSingleNotice>)QueryUtil.list(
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
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice findBygetIntmData_byChartNum_First(
			String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		IntmSingleNotice intmSingleNotice = fetchBygetIntmData_byChartNum_First(
			noticeNum, orderByComparator);

		if (intmSingleNotice != null) {
			return intmSingleNotice;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("noticeNum=");
		sb.append(noticeNum);

		sb.append("}");

		throw new NoSuchIntmSingleNoticeException(sb.toString());
	}

	/**
	 * Returns the first intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice fetchBygetIntmData_byChartNum_First(
		String noticeNum,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		List<IntmSingleNotice> list = findBygetIntmData_byChartNum(
			noticeNum, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice findBygetIntmData_byChartNum_Last(
			String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		IntmSingleNotice intmSingleNotice = fetchBygetIntmData_byChartNum_Last(
			noticeNum, orderByComparator);

		if (intmSingleNotice != null) {
			return intmSingleNotice;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("noticeNum=");
		sb.append(noticeNum);

		sb.append("}");

		throw new NoSuchIntmSingleNoticeException(sb.toString());
	}

	/**
	 * Returns the last intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching intm single notice, or <code>null</code> if a matching intm single notice could not be found
	 */
	@Override
	public IntmSingleNotice fetchBygetIntmData_byChartNum_Last(
		String noticeNum,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		int count = countBygetIntmData_byChartNum(noticeNum);

		if (count == 0) {
			return null;
		}

		List<IntmSingleNotice> list = findBygetIntmData_byChartNum(
			noticeNum, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the intm single notices before and after the current intm single notice in the ordered set where noticeNum = &#63;.
	 *
	 * @param intmSingleNoticeId the primary key of the current intm single notice
	 * @param noticeNum the notice num
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice[] findBygetIntmData_byChartNum_PrevAndNext(
			long intmSingleNoticeId, String noticeNum,
			OrderByComparator<IntmSingleNotice> orderByComparator)
		throws NoSuchIntmSingleNoticeException {

		noticeNum = Objects.toString(noticeNum, "");

		IntmSingleNotice intmSingleNotice = findByPrimaryKey(
			intmSingleNoticeId);

		Session session = null;

		try {
			session = openSession();

			IntmSingleNotice[] array = new IntmSingleNoticeImpl[3];

			array[0] = getBygetIntmData_byChartNum_PrevAndNext(
				session, intmSingleNotice, noticeNum, orderByComparator, true);

			array[1] = intmSingleNotice;

			array[2] = getBygetIntmData_byChartNum_PrevAndNext(
				session, intmSingleNotice, noticeNum, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected IntmSingleNotice getBygetIntmData_byChartNum_PrevAndNext(
		Session session, IntmSingleNotice intmSingleNotice, String noticeNum,
		OrderByComparator<IntmSingleNotice> orderByComparator,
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

		sb.append(_SQL_SELECT_INTMSINGLENOTICE_WHERE);

		boolean bindNoticeNum = false;

		if (noticeNum.isEmpty()) {
			sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_3);
		}
		else {
			bindNoticeNum = true;

			sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_2);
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
			sb.append(IntmSingleNoticeModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindNoticeNum) {
			queryPos.add(noticeNum);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						intmSingleNotice)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<IntmSingleNotice> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the intm single notices where noticeNum = &#63; from the database.
	 *
	 * @param noticeNum the notice num
	 */
	@Override
	public void removeBygetIntmData_byChartNum(String noticeNum) {
		for (IntmSingleNotice intmSingleNotice :
				findBygetIntmData_byChartNum(
					noticeNum, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(intmSingleNotice);
		}
	}

	/**
	 * Returns the number of intm single notices where noticeNum = &#63;.
	 *
	 * @param noticeNum the notice num
	 * @return the number of matching intm single notices
	 */
	@Override
	public int countBygetIntmData_byChartNum(String noticeNum) {
		noticeNum = Objects.toString(noticeNum, "");

		FinderPath finderPath = _finderPathCountBygetIntmData_byChartNum;

		Object[] finderArgs = new Object[] {noticeNum};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_INTMSINGLENOTICE_WHERE);

			boolean bindNoticeNum = false;

			if (noticeNum.isEmpty()) {
				sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_3);
			}
			else {
				bindNoticeNum = true;

				sb.append(_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindNoticeNum) {
					queryPos.add(noticeNum);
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
		_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_2 =
			"intmSingleNotice.noticeNum = ?";

	private static final String
		_FINDER_COLUMN_GETINTMDATA_BYCHARTNUM_NOTICENUM_3 =
			"(intmSingleNotice.noticeNum IS NULL OR intmSingleNotice.noticeNum = '')";

	public IntmSingleNoticePersistenceImpl() {
		setModelClass(IntmSingleNotice.class);

		setModelImplClass(IntmSingleNoticeImpl.class);
		setModelPKClass(long.class);

		setTable(IntmSingleNoticeTable.INSTANCE);
	}

	/**
	 * Caches the intm single notice in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotice the intm single notice
	 */
	@Override
	public void cacheResult(IntmSingleNotice intmSingleNotice) {
		entityCache.putResult(
			IntmSingleNoticeImpl.class, intmSingleNotice.getPrimaryKey(),
			intmSingleNotice);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the intm single notices in the entity cache if it is enabled.
	 *
	 * @param intmSingleNotices the intm single notices
	 */
	@Override
	public void cacheResult(List<IntmSingleNotice> intmSingleNotices) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (intmSingleNotices.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IntmSingleNotice intmSingleNotice : intmSingleNotices) {
			if (entityCache.getResult(
					IntmSingleNoticeImpl.class,
					intmSingleNotice.getPrimaryKey()) == null) {

				cacheResult(intmSingleNotice);
			}
		}
	}

	/**
	 * Clears the cache for all intm single notices.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IntmSingleNoticeImpl.class);

		finderCache.clearCache(IntmSingleNoticeImpl.class);
	}

	/**
	 * Clears the cache for the intm single notice.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IntmSingleNotice intmSingleNotice) {
		entityCache.removeResult(IntmSingleNoticeImpl.class, intmSingleNotice);
	}

	@Override
	public void clearCache(List<IntmSingleNotice> intmSingleNotices) {
		for (IntmSingleNotice intmSingleNotice : intmSingleNotices) {
			entityCache.removeResult(
				IntmSingleNoticeImpl.class, intmSingleNotice);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IntmSingleNoticeImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IntmSingleNoticeImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new intm single notice with the primary key. Does not add the intm single notice to the database.
	 *
	 * @param intmSingleNoticeId the primary key for the new intm single notice
	 * @return the new intm single notice
	 */
	@Override
	public IntmSingleNotice create(long intmSingleNoticeId) {
		IntmSingleNotice intmSingleNotice = new IntmSingleNoticeImpl();

		intmSingleNotice.setNew(true);
		intmSingleNotice.setPrimaryKey(intmSingleNoticeId);

		intmSingleNotice.setCompanyId(CompanyThreadLocal.getCompanyId());

		return intmSingleNotice;
	}

	/**
	 * Removes the intm single notice with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice that was removed
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice remove(long intmSingleNoticeId)
		throws NoSuchIntmSingleNoticeException {

		return remove((Serializable)intmSingleNoticeId);
	}

	/**
	 * Removes the intm single notice with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the intm single notice
	 * @return the intm single notice that was removed
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice remove(Serializable primaryKey)
		throws NoSuchIntmSingleNoticeException {

		Session session = null;

		try {
			session = openSession();

			IntmSingleNotice intmSingleNotice = (IntmSingleNotice)session.get(
				IntmSingleNoticeImpl.class, primaryKey);

			if (intmSingleNotice == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIntmSingleNoticeException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(intmSingleNotice);
		}
		catch (NoSuchIntmSingleNoticeException noSuchEntityException) {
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
	protected IntmSingleNotice removeImpl(IntmSingleNotice intmSingleNotice) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(intmSingleNotice)) {
				intmSingleNotice = (IntmSingleNotice)session.get(
					IntmSingleNoticeImpl.class,
					intmSingleNotice.getPrimaryKeyObj());
			}

			if (intmSingleNotice != null) {
				session.delete(intmSingleNotice);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (intmSingleNotice != null) {
			clearCache(intmSingleNotice);
		}

		return intmSingleNotice;
	}

	@Override
	public IntmSingleNotice updateImpl(IntmSingleNotice intmSingleNotice) {
		boolean isNew = intmSingleNotice.isNew();

		if (!(intmSingleNotice instanceof IntmSingleNoticeModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(intmSingleNotice.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					intmSingleNotice);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in intmSingleNotice proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IntmSingleNotice implementation " +
					intmSingleNotice.getClass());
		}

		IntmSingleNoticeModelImpl intmSingleNoticeModelImpl =
			(IntmSingleNoticeModelImpl)intmSingleNotice;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (intmSingleNotice.getCreateDate() == null)) {
			if (serviceContext == null) {
				intmSingleNotice.setCreateDate(date);
			}
			else {
				intmSingleNotice.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!intmSingleNoticeModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				intmSingleNotice.setModifiedDate(date);
			}
			else {
				intmSingleNotice.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(intmSingleNotice);
			}
			else {
				intmSingleNotice = (IntmSingleNotice)session.merge(
					intmSingleNotice);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IntmSingleNoticeImpl.class, intmSingleNoticeModelImpl, false, true);

		if (isNew) {
			intmSingleNotice.setNew(false);
		}

		intmSingleNotice.resetOriginalValues();

		return intmSingleNotice;
	}

	/**
	 * Returns the intm single notice with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the intm single notice
	 * @return the intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIntmSingleNoticeException {

		IntmSingleNotice intmSingleNotice = fetchByPrimaryKey(primaryKey);

		if (intmSingleNotice == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIntmSingleNoticeException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return intmSingleNotice;
	}

	/**
	 * Returns the intm single notice with the primary key or throws a <code>NoSuchIntmSingleNoticeException</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice
	 * @throws NoSuchIntmSingleNoticeException if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice findByPrimaryKey(long intmSingleNoticeId)
		throws NoSuchIntmSingleNoticeException {

		return findByPrimaryKey((Serializable)intmSingleNoticeId);
	}

	/**
	 * Returns the intm single notice with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param intmSingleNoticeId the primary key of the intm single notice
	 * @return the intm single notice, or <code>null</code> if a intm single notice with the primary key could not be found
	 */
	@Override
	public IntmSingleNotice fetchByPrimaryKey(long intmSingleNoticeId) {
		return fetchByPrimaryKey((Serializable)intmSingleNoticeId);
	}

	/**
	 * Returns all the intm single notices.
	 *
	 * @return the intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @return the range of intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findAll(
		int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the intm single notices.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IntmSingleNoticeModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of intm single notices
	 * @param end the upper bound of the range of intm single notices (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of intm single notices
	 */
	@Override
	public List<IntmSingleNotice> findAll(
		int start, int end,
		OrderByComparator<IntmSingleNotice> orderByComparator,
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

		List<IntmSingleNotice> list = null;

		if (useFinderCache) {
			list = (List<IntmSingleNotice>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INTMSINGLENOTICE);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INTMSINGLENOTICE;

				sql = sql.concat(IntmSingleNoticeModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IntmSingleNotice>)QueryUtil.list(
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
	 * Removes all the intm single notices from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IntmSingleNotice intmSingleNotice : findAll()) {
			remove(intmSingleNotice);
		}
	}

	/**
	 * Returns the number of intm single notices.
	 *
	 * @return the number of intm single notices
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INTMSINGLENOTICE);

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
		return "intmSingleNoticeId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INTMSINGLENOTICE;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IntmSingleNoticeModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the intm single notice persistence.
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

		_finderPathWithPaginationFindBygetIntSingleNoticeData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
				"findBygetIntSingleNoticeData_byStatus",
				new String[] {
					String.class.getName(), Integer.class.getName(),
					Integer.class.getName(), OrderByComparator.class.getName()
				},
				new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBygetIntSingleNoticeData_byStatus =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIntSingleNoticeData_byStatus",
				new String[] {String.class.getName()}, new String[] {"status"},
				true);

		_finderPathCountBygetIntSingleNoticeData_byStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntSingleNoticeData_byStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		_finderPathWithPaginationFindBygetIntmData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBygetIntmData_byChartNum",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"noticeNum"}, true);

		_finderPathWithoutPaginationFindBygetIntmData_byChartNum =
			new FinderPath(
				FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
				"findBygetIntmData_byChartNum",
				new String[] {String.class.getName()},
				new String[] {"noticeNum"}, true);

		_finderPathCountBygetIntmData_byChartNum = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBygetIntmData_byChartNum",
			new String[] {String.class.getName()}, new String[] {"noticeNum"},
			false);

		IntmSingleNoticeUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IntmSingleNoticeUtil.setPersistence(null);

		entityCache.removeCache(IntmSingleNoticeImpl.class.getName());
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

	private static final String _SQL_SELECT_INTMSINGLENOTICE =
		"SELECT intmSingleNotice FROM IntmSingleNotice intmSingleNotice";

	private static final String _SQL_SELECT_INTMSINGLENOTICE_WHERE =
		"SELECT intmSingleNotice FROM IntmSingleNotice intmSingleNotice WHERE ";

	private static final String _SQL_COUNT_INTMSINGLENOTICE =
		"SELECT COUNT(intmSingleNotice) FROM IntmSingleNotice intmSingleNotice";

	private static final String _SQL_COUNT_INTMSINGLENOTICE_WHERE =
		"SELECT COUNT(intmSingleNotice) FROM IntmSingleNotice intmSingleNotice WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "intmSingleNotice.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IntmSingleNotice exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No IntmSingleNotice exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		IntmSingleNoticePersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}