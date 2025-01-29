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

import com.nho.service.exception.NoSuchHydrographicNoteForPortException;
import com.nho.service.model.HydrographicNoteForPort;
import com.nho.service.model.HydrographicNoteForPortTable;
import com.nho.service.model.impl.HydrographicNoteForPortImpl;
import com.nho.service.model.impl.HydrographicNoteForPortModelImpl;
import com.nho.service.service.persistence.HydrographicNoteForPortPersistence;
import com.nho.service.service.persistence.HydrographicNoteForPortUtil;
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
 * The persistence implementation for the hydrographic note for port service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = HydrographicNoteForPortPersistence.class)
public class HydrographicNoteForPortPersistenceImpl
	extends BasePersistenceImpl<HydrographicNoteForPort>
	implements HydrographicNoteForPortPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>HydrographicNoteForPortUtil</code> to access the hydrographic note for port persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		HydrographicNoteForPortImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public HydrographicNoteForPortPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("date", "date_");

		setDBColumnNames(dbColumnNames);

		setModelClass(HydrographicNoteForPort.class);

		setModelImplClass(HydrographicNoteForPortImpl.class);
		setModelPKClass(long.class);

		setTable(HydrographicNoteForPortTable.INSTANCE);
	}

	/**
	 * Caches the hydrographic note for port in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPort the hydrographic note for port
	 */
	@Override
	public void cacheResult(HydrographicNoteForPort hydrographicNoteForPort) {
		entityCache.putResult(
			HydrographicNoteForPortImpl.class,
			hydrographicNoteForPort.getPrimaryKey(), hydrographicNoteForPort);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the hydrographic note for ports in the entity cache if it is enabled.
	 *
	 * @param hydrographicNoteForPorts the hydrographic note for ports
	 */
	@Override
	public void cacheResult(
		List<HydrographicNoteForPort> hydrographicNoteForPorts) {

		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (hydrographicNoteForPorts.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (HydrographicNoteForPort hydrographicNoteForPort :
				hydrographicNoteForPorts) {

			if (entityCache.getResult(
					HydrographicNoteForPortImpl.class,
					hydrographicNoteForPort.getPrimaryKey()) == null) {

				cacheResult(hydrographicNoteForPort);
			}
		}
	}

	/**
	 * Clears the cache for all hydrographic note for ports.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(HydrographicNoteForPortImpl.class);

		finderCache.clearCache(HydrographicNoteForPortImpl.class);
	}

	/**
	 * Clears the cache for the hydrographic note for port.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(HydrographicNoteForPort hydrographicNoteForPort) {
		entityCache.removeResult(
			HydrographicNoteForPortImpl.class, hydrographicNoteForPort);
	}

	@Override
	public void clearCache(
		List<HydrographicNoteForPort> hydrographicNoteForPorts) {

		for (HydrographicNoteForPort hydrographicNoteForPort :
				hydrographicNoteForPorts) {

			entityCache.removeResult(
				HydrographicNoteForPortImpl.class, hydrographicNoteForPort);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(HydrographicNoteForPortImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(
				HydrographicNoteForPortImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new hydrographic note for port with the primary key. Does not add the hydrographic note for port to the database.
	 *
	 * @param hydrographicNoteForPortId the primary key for the new hydrographic note for port
	 * @return the new hydrographic note for port
	 */
	@Override
	public HydrographicNoteForPort create(long hydrographicNoteForPortId) {
		HydrographicNoteForPort hydrographicNoteForPort =
			new HydrographicNoteForPortImpl();

		hydrographicNoteForPort.setNew(true);
		hydrographicNoteForPort.setPrimaryKey(hydrographicNoteForPortId);

		hydrographicNoteForPort.setCompanyId(CompanyThreadLocal.getCompanyId());

		return hydrographicNoteForPort;
	}

	/**
	 * Removes the hydrographic note for port with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public HydrographicNoteForPort remove(long hydrographicNoteForPortId)
		throws NoSuchHydrographicNoteForPortException {

		return remove((Serializable)hydrographicNoteForPortId);
	}

	/**
	 * Removes the hydrographic note for port with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the hydrographic note for port
	 * @return the hydrographic note for port that was removed
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public HydrographicNoteForPort remove(Serializable primaryKey)
		throws NoSuchHydrographicNoteForPortException {

		Session session = null;

		try {
			session = openSession();

			HydrographicNoteForPort hydrographicNoteForPort =
				(HydrographicNoteForPort)session.get(
					HydrographicNoteForPortImpl.class, primaryKey);

			if (hydrographicNoteForPort == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchHydrographicNoteForPortException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(hydrographicNoteForPort);
		}
		catch (NoSuchHydrographicNoteForPortException noSuchEntityException) {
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
	protected HydrographicNoteForPort removeImpl(
		HydrographicNoteForPort hydrographicNoteForPort) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(hydrographicNoteForPort)) {
				hydrographicNoteForPort = (HydrographicNoteForPort)session.get(
					HydrographicNoteForPortImpl.class,
					hydrographicNoteForPort.getPrimaryKeyObj());
			}

			if (hydrographicNoteForPort != null) {
				session.delete(hydrographicNoteForPort);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (hydrographicNoteForPort != null) {
			clearCache(hydrographicNoteForPort);
		}

		return hydrographicNoteForPort;
	}

	@Override
	public HydrographicNoteForPort updateImpl(
		HydrographicNoteForPort hydrographicNoteForPort) {

		boolean isNew = hydrographicNoteForPort.isNew();

		if (!(hydrographicNoteForPort instanceof
				HydrographicNoteForPortModelImpl)) {

			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(hydrographicNoteForPort.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					hydrographicNoteForPort);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in hydrographicNoteForPort proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom HydrographicNoteForPort implementation " +
					hydrographicNoteForPort.getClass());
		}

		HydrographicNoteForPortModelImpl hydrographicNoteForPortModelImpl =
			(HydrographicNoteForPortModelImpl)hydrographicNoteForPort;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (hydrographicNoteForPort.getCreateDate() == null)) {
			if (serviceContext == null) {
				hydrographicNoteForPort.setCreateDate(date);
			}
			else {
				hydrographicNoteForPort.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!hydrographicNoteForPortModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				hydrographicNoteForPort.setModifiedDate(date);
			}
			else {
				hydrographicNoteForPort.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(hydrographicNoteForPort);
			}
			else {
				hydrographicNoteForPort =
					(HydrographicNoteForPort)session.merge(
						hydrographicNoteForPort);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			HydrographicNoteForPortImpl.class, hydrographicNoteForPort, false,
			true);

		if (isNew) {
			hydrographicNoteForPort.setNew(false);
		}

		hydrographicNoteForPort.resetOriginalValues();

		return hydrographicNoteForPort;
	}

	/**
	 * Returns the hydrographic note for port with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public HydrographicNoteForPort findByPrimaryKey(Serializable primaryKey)
		throws NoSuchHydrographicNoteForPortException {

		HydrographicNoteForPort hydrographicNoteForPort = fetchByPrimaryKey(
			primaryKey);

		if (hydrographicNoteForPort == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchHydrographicNoteForPortException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return hydrographicNoteForPort;
	}

	/**
	 * Returns the hydrographic note for port with the primary key or throws a <code>NoSuchHydrographicNoteForPortException</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port
	 * @throws NoSuchHydrographicNoteForPortException if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public HydrographicNoteForPort findByPrimaryKey(
			long hydrographicNoteForPortId)
		throws NoSuchHydrographicNoteForPortException {

		return findByPrimaryKey((Serializable)hydrographicNoteForPortId);
	}

	/**
	 * Returns the hydrographic note for port with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param hydrographicNoteForPortId the primary key of the hydrographic note for port
	 * @return the hydrographic note for port, or <code>null</code> if a hydrographic note for port with the primary key could not be found
	 */
	@Override
	public HydrographicNoteForPort fetchByPrimaryKey(
		long hydrographicNoteForPortId) {

		return fetchByPrimaryKey((Serializable)hydrographicNoteForPortId);
	}

	/**
	 * Returns all the hydrographic note for ports.
	 *
	 * @return the hydrographic note for ports
	 */
	@Override
	public List<HydrographicNoteForPort> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<HydrographicNoteForPort> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<HydrographicNoteForPort> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteForPort> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<HydrographicNoteForPort> findAll(
		int start, int end,
		OrderByComparator<HydrographicNoteForPort> orderByComparator,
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

		List<HydrographicNoteForPort> list = null;

		if (useFinderCache) {
			list = (List<HydrographicNoteForPort>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_HYDROGRAPHICNOTEFORPORT);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_HYDROGRAPHICNOTEFORPORT;

				sql = sql.concat(
					HydrographicNoteForPortModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<HydrographicNoteForPort>)QueryUtil.list(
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
	 * Removes all the hydrographic note for ports from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (HydrographicNoteForPort hydrographicNoteForPort : findAll()) {
			remove(hydrographicNoteForPort);
		}
	}

	/**
	 * Returns the number of hydrographic note for ports.
	 *
	 * @return the number of hydrographic note for ports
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
					_SQL_COUNT_HYDROGRAPHICNOTEFORPORT);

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
		return "hydrographicNoteForPortId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_HYDROGRAPHICNOTEFORPORT;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return HydrographicNoteForPortModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the hydrographic note for port persistence.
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

		HydrographicNoteForPortUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		HydrographicNoteForPortUtil.setPersistence(null);

		entityCache.removeCache(HydrographicNoteForPortImpl.class.getName());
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

	private static final String _SQL_SELECT_HYDROGRAPHICNOTEFORPORT =
		"SELECT hydrographicNoteForPort FROM HydrographicNoteForPort hydrographicNoteForPort";

	private static final String _SQL_COUNT_HYDROGRAPHICNOTEFORPORT =
		"SELECT COUNT(hydrographicNoteForPort) FROM HydrographicNoteForPort hydrographicNoteForPort";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"hydrographicNoteForPort.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No HydrographicNoteForPort exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		HydrographicNoteForPortPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"date"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}