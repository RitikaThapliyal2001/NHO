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

import com.nho.service.exception.NoSuchOcEncException;
import com.nho.service.model.OcEnc;
import com.nho.service.model.OcEncTable;
import com.nho.service.model.impl.OcEncImpl;
import com.nho.service.model.impl.OcEncModelImpl;
import com.nho.service.service.persistence.OcEncPersistence;
import com.nho.service.service.persistence.OcEncUtil;
import com.nho.service.service.persistence.impl.constants.NHOPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the oc enc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = OcEncPersistence.class)
public class OcEncPersistenceImpl
	extends BasePersistenceImpl<OcEnc> implements OcEncPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>OcEncUtil</code> to access the oc enc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		OcEncImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public OcEncPersistenceImpl() {
		setModelClass(OcEnc.class);

		setModelImplClass(OcEncImpl.class);
		setModelPKClass(long.class);

		setTable(OcEncTable.INSTANCE);
	}

	/**
	 * Caches the oc enc in the entity cache if it is enabled.
	 *
	 * @param ocEnc the oc enc
	 */
	@Override
	public void cacheResult(OcEnc ocEnc) {
		entityCache.putResult(OcEncImpl.class, ocEnc.getPrimaryKey(), ocEnc);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the oc encs in the entity cache if it is enabled.
	 *
	 * @param ocEncs the oc encs
	 */
	@Override
	public void cacheResult(List<OcEnc> ocEncs) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (ocEncs.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (OcEnc ocEnc : ocEncs) {
			if (entityCache.getResult(OcEncImpl.class, ocEnc.getPrimaryKey()) ==
					null) {

				cacheResult(ocEnc);
			}
		}
	}

	/**
	 * Clears the cache for all oc encs.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(OcEncImpl.class);

		finderCache.clearCache(OcEncImpl.class);
	}

	/**
	 * Clears the cache for the oc enc.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(OcEnc ocEnc) {
		entityCache.removeResult(OcEncImpl.class, ocEnc);
	}

	@Override
	public void clearCache(List<OcEnc> ocEncs) {
		for (OcEnc ocEnc : ocEncs) {
			entityCache.removeResult(OcEncImpl.class, ocEnc);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(OcEncImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(OcEncImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new oc enc with the primary key. Does not add the oc enc to the database.
	 *
	 * @param ocEncId the primary key for the new oc enc
	 * @return the new oc enc
	 */
	@Override
	public OcEnc create(long ocEncId) {
		OcEnc ocEnc = new OcEncImpl();

		ocEnc.setNew(true);
		ocEnc.setPrimaryKey(ocEncId);

		ocEnc.setCompanyId(CompanyThreadLocal.getCompanyId());

		return ocEnc;
	}

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc remove(long ocEncId) throws NoSuchOcEncException {
		return remove((Serializable)ocEncId);
	}

	/**
	 * Removes the oc enc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the oc enc
	 * @return the oc enc that was removed
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc remove(Serializable primaryKey) throws NoSuchOcEncException {
		Session session = null;

		try {
			session = openSession();

			OcEnc ocEnc = (OcEnc)session.get(OcEncImpl.class, primaryKey);

			if (ocEnc == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchOcEncException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(ocEnc);
		}
		catch (NoSuchOcEncException noSuchEntityException) {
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
	protected OcEnc removeImpl(OcEnc ocEnc) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(ocEnc)) {
				ocEnc = (OcEnc)session.get(
					OcEncImpl.class, ocEnc.getPrimaryKeyObj());
			}

			if (ocEnc != null) {
				session.delete(ocEnc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (ocEnc != null) {
			clearCache(ocEnc);
		}

		return ocEnc;
	}

	@Override
	public OcEnc updateImpl(OcEnc ocEnc) {
		boolean isNew = ocEnc.isNew();

		if (!(ocEnc instanceof OcEncModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(ocEnc.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(ocEnc);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in ocEnc proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom OcEnc implementation " +
					ocEnc.getClass());
		}

		OcEncModelImpl ocEncModelImpl = (OcEncModelImpl)ocEnc;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (ocEnc.getCreateDate() == null)) {
			if (serviceContext == null) {
				ocEnc.setCreateDate(date);
			}
			else {
				ocEnc.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!ocEncModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				ocEnc.setModifiedDate(date);
			}
			else {
				ocEnc.setModifiedDate(serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(ocEnc);
			}
			else {
				ocEnc = (OcEnc)session.merge(ocEnc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(OcEncImpl.class, ocEnc, false, true);

		if (isNew) {
			ocEnc.setNew(false);
		}

		ocEnc.resetOriginalValues();

		return ocEnc;
	}

	/**
	 * Returns the oc enc with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc findByPrimaryKey(Serializable primaryKey)
		throws NoSuchOcEncException {

		OcEnc ocEnc = fetchByPrimaryKey(primaryKey);

		if (ocEnc == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchOcEncException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return ocEnc;
	}

	/**
	 * Returns the oc enc with the primary key or throws a <code>NoSuchOcEncException</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc
	 * @throws NoSuchOcEncException if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc findByPrimaryKey(long ocEncId) throws NoSuchOcEncException {
		return findByPrimaryKey((Serializable)ocEncId);
	}

	/**
	 * Returns the oc enc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param ocEncId the primary key of the oc enc
	 * @return the oc enc, or <code>null</code> if a oc enc with the primary key could not be found
	 */
	@Override
	public OcEnc fetchByPrimaryKey(long ocEncId) {
		return fetchByPrimaryKey((Serializable)ocEncId);
	}

	/**
	 * Returns all the oc encs.
	 *
	 * @return the oc encs
	 */
	@Override
	public List<OcEnc> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @return the range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the oc encs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OcEncModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of oc encs
	 * @param end the upper bound of the range of oc encs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of oc encs
	 */
	@Override
	public List<OcEnc> findAll(
		int start, int end, OrderByComparator<OcEnc> orderByComparator,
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

		List<OcEnc> list = null;

		if (useFinderCache) {
			list = (List<OcEnc>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_OCENC);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_OCENC;

				sql = sql.concat(OcEncModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<OcEnc>)QueryUtil.list(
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
	 * Removes all the oc encs from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (OcEnc ocEnc : findAll()) {
			remove(ocEnc);
		}
	}

	/**
	 * Returns the number of oc encs.
	 *
	 * @return the number of oc encs
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_OCENC);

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
		return "ocEncId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_OCENC;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return OcEncModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the oc enc persistence.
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

		OcEncUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		OcEncUtil.setPersistence(null);

		entityCache.removeCache(OcEncImpl.class.getName());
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

	private static final String _SQL_SELECT_OCENC =
		"SELECT ocEnc FROM OcEnc ocEnc";

	private static final String _SQL_COUNT_OCENC =
		"SELECT COUNT(ocEnc) FROM OcEnc ocEnc";

	private static final String _ORDER_BY_ENTITY_ALIAS = "ocEnc.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No OcEnc exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		OcEncPersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}