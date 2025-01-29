/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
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
import com.liferay.portal.kernel.util.SetUtil;

import com.nho.service.exception.NoSuchHydrographicNoteIhException;
import com.nho.service.model.HydrographicNoteIh;
import com.nho.service.model.HydrographicNoteIhTable;
import com.nho.service.model.impl.HydrographicNoteIhImpl;
import com.nho.service.model.impl.HydrographicNoteIhModelImpl;
import com.nho.service.service.persistence.HydrographicNoteIhPersistence;
import com.nho.service.service.persistence.HydrographicNoteIhUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the hydrographic note ih service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = HydrographicNoteIhPersistence.class)
public class HydrographicNoteIhPersistenceImpl
	extends BasePersistenceImpl<HydrographicNoteIh>
	implements HydrographicNoteIhPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>HydrographicNoteIhUtil</code> to access the hydrographic note ih persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		HydrographicNoteIhImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public HydrographicNoteIhPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("date", "date_");

		setDBColumnNames(dbColumnNames);

		setModelClass(HydrographicNoteIh.class);

		setModelImplClass(HydrographicNoteIhImpl.class);
		setModelPKClass(long.class);

		setTable(HydrographicNoteIhTable.INSTANCE);
	}

	/**
	 * Caches the hydrographic note ih in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIh the hydrographic note ih
	 */
	@Override
	public void cacheResult(HydrographicNoteIh hydrographicNoteIh) {
		entityCache.putResult(
			HydrographicNoteIhImpl.class, hydrographicNoteIh.getPrimaryKey(),
			hydrographicNoteIh);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the hydrographic note ihs in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteIhs the hydrographic note ihs
	 */
	@Override
	public void cacheResult(List<HydrographicNoteIh> hydrographicNoteIhs) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (hydrographicNoteIhs.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (HydrographicNoteIh hydrographicNoteIh : hydrographicNoteIhs) {
			if (entityCache.getResult(
					HydrographicNoteIhImpl.class,
					hydrographicNoteIh.getPrimaryKey()) == null) {

				cacheResult(hydrographicNoteIh);
			}
		}
	}

	/**
	 * Clears the cache for all hydrographic note ihs.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(HydrographicNoteIhImpl.class);

		finderCache.clearCache(HydrographicNoteIhImpl.class);
	}

	/**
	 * Clears the cache for the hydrographic note ih.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(HydrographicNoteIh hydrographicNoteIh) {
		entityCache.removeResult(
			HydrographicNoteIhImpl.class, hydrographicNoteIh);
	}

	@Override
	public void clearCache(List<HydrographicNoteIh> hydrographicNoteIhs) {
		for (HydrographicNoteIh hydrographicNoteIh : hydrographicNoteIhs) {
			entityCache.removeResult(
				HydrographicNoteIhImpl.class, hydrographicNoteIh);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(HydrographicNoteIhImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(HydrographicNoteIhImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new hydrographic note ih with the primary key. Does not add the hydrographic note ih to the database.
	 *
	 * @param hydrographicNoteIhId the primary key for the new hydrographic note ih
	 * @return the new hydrographic note ih
	 */
	@Override
	public HydrographicNoteIh create(long hydrographicNoteIhId) {
		HydrographicNoteIh hydrographicNoteIh = new HydrographicNoteIhImpl();

		hydrographicNoteIh.setNew(true);
		hydrographicNoteIh.setPrimaryKey(hydrographicNoteIhId);

		hydrographicNoteIh.setCompanyId(CompanyThreadLocal.getCompanyId());

		return hydrographicNoteIh;
	}

	/**
	 * Removes the hydrographic note ih with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public HydrographicNoteIh remove(long hydrographicNoteIhId)
		throws NoSuchHydrographicNoteIhException {

		return remove((Serializable)hydrographicNoteIhId);
	}

	/**
	 * Removes the hydrographic note ih with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the hydrographic note ih
	 * @return the hydrographic note ih that was removed
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public HydrographicNoteIh remove(Serializable primaryKey)
		throws NoSuchHydrographicNoteIhException {

		Session session = null;

		try {
			session = openSession();

			HydrographicNoteIh hydrographicNoteIh =
				(HydrographicNoteIh)session.get(
					HydrographicNoteIhImpl.class, primaryKey);

			if (hydrographicNoteIh == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchHydrographicNoteIhException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(hydrographicNoteIh);
		}
		catch (NoSuchHydrographicNoteIhException noSuchEntityException) {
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
	protected HydrographicNoteIh removeImpl(
		HydrographicNoteIh hydrographicNoteIh) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(hydrographicNoteIh)) {
				hydrographicNoteIh = (HydrographicNoteIh)session.get(
					HydrographicNoteIhImpl.class,
					hydrographicNoteIh.getPrimaryKeyObj());
			}

			if (hydrographicNoteIh != null) {
				session.delete(hydrographicNoteIh);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (hydrographicNoteIh != null) {
			clearCache(hydrographicNoteIh);
		}

		return hydrographicNoteIh;
	}

	@Override
	public HydrographicNoteIh updateImpl(
		HydrographicNoteIh hydrographicNoteIh) {

		boolean isNew = hydrographicNoteIh.isNew();

		if (!(hydrographicNoteIh instanceof HydrographicNoteIhModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(hydrographicNoteIh.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					hydrographicNoteIh);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in hydrographicNoteIh proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom HydrographicNoteIh implementation " +
					hydrographicNoteIh.getClass());
		}

		HydrographicNoteIhModelImpl hydrographicNoteIhModelImpl =
			(HydrographicNoteIhModelImpl)hydrographicNoteIh;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (hydrographicNoteIh.getCreateDate() == null)) {
			if (serviceContext == null) {
				hydrographicNoteIh.setCreateDate(date);
			}
			else {
				hydrographicNoteIh.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!hydrographicNoteIhModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				hydrographicNoteIh.setModifiedDate(date);
			}
			else {
				hydrographicNoteIh.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(hydrographicNoteIh);
			}
			else {
				hydrographicNoteIh = (HydrographicNoteIh)session.merge(
					hydrographicNoteIh);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			HydrographicNoteIhImpl.class, hydrographicNoteIh, false, true);

		if (isNew) {
			hydrographicNoteIh.setNew(false);
		}

		hydrographicNoteIh.resetOriginalValues();

		return hydrographicNoteIh;
	}

	/**
	 * Returns the hydrographic note ih with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the hydrographic note ih
	 * @return the hydrographic note ih
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public HydrographicNoteIh findByPrimaryKey(Serializable primaryKey)
		throws NoSuchHydrographicNoteIhException {

		HydrographicNoteIh hydrographicNoteIh = fetchByPrimaryKey(primaryKey);

		if (hydrographicNoteIh == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchHydrographicNoteIhException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return hydrographicNoteIh;
	}

	/**
	 * Returns the hydrographic note ih with the primary key or throws a <code>NoSuchHydrographicNoteIhException</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih
	 * @throws NoSuchHydrographicNoteIhException if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public HydrographicNoteIh findByPrimaryKey(long hydrographicNoteIhId)
		throws NoSuchHydrographicNoteIhException {

		return findByPrimaryKey((Serializable)hydrographicNoteIhId);
	}

	/**
	 * Returns the hydrographic note ih with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteIhId the primary key of the hydrographic note ih
	 * @return the hydrographic note ih, or <code>null</code> if a hydrographic note ih with the primary key could not be found
	 */
	@Override
	public HydrographicNoteIh fetchByPrimaryKey(long hydrographicNoteIhId) {
		return fetchByPrimaryKey((Serializable)hydrographicNoteIhId);
	}

	/**
	 * Returns all the hydrographic note ihs.
	 *
	 * @return the hydrographic note ihs
	 */
	@Override
	public List<HydrographicNoteIh> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<HydrographicNoteIh> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<HydrographicNoteIh> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteIh> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<HydrographicNoteIh> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteIh> orderByComparator,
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

		List<HydrographicNoteIh> list = null;

		if (useFinderCache) {
			list = (List<HydrographicNoteIh>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_HYDROGRAPHICNOTEIH);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_HYDROGRAPHICNOTEIH;

				sql = sql.concat(HydrographicNoteIhModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<HydrographicNoteIh>)QueryUtil.list(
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
	 * Removes all the hydrographic note ihs from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (HydrographicNoteIh hydrographicNoteIh : findAll()) {
			remove(hydrographicNoteIh);
		}
	}

	/**
	 * Returns the number of hydrographic note ihs.
	 *
	 * @return the number of hydrographic note ihs
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(
					_SQL_COUNT_HYDROGRAPHICNOTEIH);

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
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "hydrographicNoteIhId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_HYDROGRAPHICNOTEIH;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return HydrographicNoteIhModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the hydrographic note ih persistence.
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

		HydrographicNoteIhUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		HydrographicNoteIhUtil.setPersistence(null);

		entityCache.removeCache(HydrographicNoteIhImpl.class.getName());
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

	private static final String _SQL_SELECT_HYDROGRAPHICNOTEIH =
		"SELECT hydrographicNoteIh FROM HydrographicNoteIh hydrographicNoteIh";

	private static final String _SQL_COUNT_HYDROGRAPHICNOTEIH =
		"SELECT COUNT(hydrographicNoteIh) FROM HydrographicNoteIh hydrographicNoteIh";

	private static final String _ORDER_BY_ENTITY_ALIAS = "hydrographicNoteIh.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No HydrographicNoteIh exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		HydrographicNoteIhPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"date"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}