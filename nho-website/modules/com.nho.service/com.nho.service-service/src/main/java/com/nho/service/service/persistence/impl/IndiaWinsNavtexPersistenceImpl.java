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

import com.nho.service.exception.NoSuchIndiaWinsNavtexException;
import com.nho.service.model.IndiaWinsNavtex;
import com.nho.service.model.IndiaWinsNavtexTable;
import com.nho.service.model.impl.IndiaWinsNavtexImpl;
import com.nho.service.model.impl.IndiaWinsNavtexModelImpl;
import com.nho.service.service.persistence.IndiaWinsNavtexPersistence;
import com.nho.service.service.persistence.IndiaWinsNavtexUtil;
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
 * The persistence implementation for the india wins navtex service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = IndiaWinsNavtexPersistence.class)
public class IndiaWinsNavtexPersistenceImpl
	extends BasePersistenceImpl<IndiaWinsNavtex>
	implements IndiaWinsNavtexPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>IndiaWinsNavtexUtil</code> to access the india wins navtex persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		IndiaWinsNavtexImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public IndiaWinsNavtexPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("type", "type_");
		dbColumnNames.put("date", "date_");

		setDBColumnNames(dbColumnNames);

		setModelClass(IndiaWinsNavtex.class);

		setModelImplClass(IndiaWinsNavtexImpl.class);
		setModelPKClass(long.class);

		setTable(IndiaWinsNavtexTable.INSTANCE);
	}

	/**
	 * Caches the india wins navtex in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtex the india wins navtex
	 */
	@Override
	public void cacheResult(IndiaWinsNavtex indiaWinsNavtex) {
		entityCache.putResult(
			IndiaWinsNavtexImpl.class, indiaWinsNavtex.getPrimaryKey(),
			indiaWinsNavtex);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the india wins navtexes in the entity cache if it is enabled.
	 *
	 * @param indiaWinsNavtexes the india wins navtexes
	 */
	@Override
	public void cacheResult(List<IndiaWinsNavtex> indiaWinsNavtexes) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (indiaWinsNavtexes.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (IndiaWinsNavtex indiaWinsNavtex : indiaWinsNavtexes) {
			if (entityCache.getResult(
					IndiaWinsNavtexImpl.class,
					indiaWinsNavtex.getPrimaryKey()) == null) {

				cacheResult(indiaWinsNavtex);
			}
		}
	}

	/**
	 * Clears the cache for all india wins navtexes.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(IndiaWinsNavtexImpl.class);

		finderCache.clearCache(IndiaWinsNavtexImpl.class);
	}

	/**
	 * Clears the cache for the india wins navtex.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(IndiaWinsNavtex indiaWinsNavtex) {
		entityCache.removeResult(IndiaWinsNavtexImpl.class, indiaWinsNavtex);
	}

	@Override
	public void clearCache(List<IndiaWinsNavtex> indiaWinsNavtexes) {
		for (IndiaWinsNavtex indiaWinsNavtex : indiaWinsNavtexes) {
			entityCache.removeResult(
				IndiaWinsNavtexImpl.class, indiaWinsNavtex);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(IndiaWinsNavtexImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(IndiaWinsNavtexImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new india wins navtex with the primary key. Does not add the india wins navtex to the database.
	 *
	 * @param indiaWinsNavtexId the primary key for the new india wins navtex
	 * @return the new india wins navtex
	 */
	@Override
	public IndiaWinsNavtex create(long indiaWinsNavtexId) {
		IndiaWinsNavtex indiaWinsNavtex = new IndiaWinsNavtexImpl();

		indiaWinsNavtex.setNew(true);
		indiaWinsNavtex.setPrimaryKey(indiaWinsNavtexId);

		indiaWinsNavtex.setCompanyId(CompanyThreadLocal.getCompanyId());

		return indiaWinsNavtex;
	}

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex remove(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		return remove((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Removes the india wins navtex with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the india wins navtex
	 * @return the india wins navtex that was removed
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex remove(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexException {

		Session session = null;

		try {
			session = openSession();

			IndiaWinsNavtex indiaWinsNavtex = (IndiaWinsNavtex)session.get(
				IndiaWinsNavtexImpl.class, primaryKey);

			if (indiaWinsNavtex == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchIndiaWinsNavtexException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(indiaWinsNavtex);
		}
		catch (NoSuchIndiaWinsNavtexException noSuchEntityException) {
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
	protected IndiaWinsNavtex removeImpl(IndiaWinsNavtex indiaWinsNavtex) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(indiaWinsNavtex)) {
				indiaWinsNavtex = (IndiaWinsNavtex)session.get(
					IndiaWinsNavtexImpl.class,
					indiaWinsNavtex.getPrimaryKeyObj());
			}

			if (indiaWinsNavtex != null) {
				session.delete(indiaWinsNavtex);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (indiaWinsNavtex != null) {
			clearCache(indiaWinsNavtex);
		}

		return indiaWinsNavtex;
	}

	@Override
	public IndiaWinsNavtex updateImpl(IndiaWinsNavtex indiaWinsNavtex) {
		boolean isNew = indiaWinsNavtex.isNew();

		if (!(indiaWinsNavtex instanceof IndiaWinsNavtexModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(indiaWinsNavtex.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					indiaWinsNavtex);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in indiaWinsNavtex proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom IndiaWinsNavtex implementation " +
					indiaWinsNavtex.getClass());
		}

		IndiaWinsNavtexModelImpl indiaWinsNavtexModelImpl =
			(IndiaWinsNavtexModelImpl)indiaWinsNavtex;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (indiaWinsNavtex.getCreateDate() == null)) {
			if (serviceContext == null) {
				indiaWinsNavtex.setCreateDate(date);
			}
			else {
				indiaWinsNavtex.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!indiaWinsNavtexModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				indiaWinsNavtex.setModifiedDate(date);
			}
			else {
				indiaWinsNavtex.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(indiaWinsNavtex);
			}
			else {
				indiaWinsNavtex = (IndiaWinsNavtex)session.merge(
					indiaWinsNavtex);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			IndiaWinsNavtexImpl.class, indiaWinsNavtex, false, true);

		if (isNew) {
			indiaWinsNavtex.setNew(false);
		}

		indiaWinsNavtex.resetOriginalValues();

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex findByPrimaryKey(Serializable primaryKey)
		throws NoSuchIndiaWinsNavtexException {

		IndiaWinsNavtex indiaWinsNavtex = fetchByPrimaryKey(primaryKey);

		if (indiaWinsNavtex == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchIndiaWinsNavtexException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return indiaWinsNavtex;
	}

	/**
	 * Returns the india wins navtex with the primary key or throws a <code>NoSuchIndiaWinsNavtexException</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex
	 * @throws NoSuchIndiaWinsNavtexException if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex findByPrimaryKey(long indiaWinsNavtexId)
		throws NoSuchIndiaWinsNavtexException {

		return findByPrimaryKey((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Returns the india wins navtex with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param indiaWinsNavtexId the primary key of the india wins navtex
	 * @return the india wins navtex, or <code>null</code> if a india wins navtex with the primary key could not be found
	 */
	@Override
	public IndiaWinsNavtex fetchByPrimaryKey(long indiaWinsNavtexId) {
		return fetchByPrimaryKey((Serializable)indiaWinsNavtexId);
	}

	/**
	 * Returns all the india wins navtexes.
	 *
	 * @return the india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @return the range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the india wins navtexes.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>IndiaWinsNavtexModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of india wins navtexes
	 * @param end the upper bound of the range of india wins navtexes (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of india wins navtexes
	 */
	@Override
	public List<IndiaWinsNavtex> findAll(
		int start, int end,
		OrderByComparator<IndiaWinsNavtex> orderByComparator,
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

		List<IndiaWinsNavtex> list = null;

		if (useFinderCache) {
			list = (List<IndiaWinsNavtex>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_INDIAWINSNAVTEX);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_INDIAWINSNAVTEX;

				sql = sql.concat(IndiaWinsNavtexModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<IndiaWinsNavtex>)QueryUtil.list(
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
	 * Removes all the india wins navtexes from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (IndiaWinsNavtex indiaWinsNavtex : findAll()) {
			remove(indiaWinsNavtex);
		}
	}

	/**
	 * Returns the number of india wins navtexes.
	 *
	 * @return the number of india wins navtexes
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_INDIAWINSNAVTEX);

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
		return "indiaWinsNavtexId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_INDIAWINSNAVTEX;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return IndiaWinsNavtexModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the india wins navtex persistence.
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

		IndiaWinsNavtexUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		IndiaWinsNavtexUtil.setPersistence(null);

		entityCache.removeCache(IndiaWinsNavtexImpl.class.getName());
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

	private static final String _SQL_SELECT_INDIAWINSNAVTEX =
		"SELECT indiaWinsNavtex FROM IndiaWinsNavtex indiaWinsNavtex";

	private static final String _SQL_COUNT_INDIAWINSNAVTEX =
		"SELECT COUNT(indiaWinsNavtex) FROM IndiaWinsNavtex indiaWinsNavtex";

	private static final String _ORDER_BY_ENTITY_ALIAS = "indiaWinsNavtex.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No IndiaWinsNavtex exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		IndiaWinsNavtexPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"type", "date"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}