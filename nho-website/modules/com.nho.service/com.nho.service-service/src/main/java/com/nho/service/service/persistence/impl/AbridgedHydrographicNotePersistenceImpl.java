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

import com.nho.service.exception.NoSuchAbridgedHydrographicNoteException;
import com.nho.service.model.AbridgedHydrographicNote;
import com.nho.service.model.AbridgedHydrographicNoteTable;
import com.nho.service.model.impl.AbridgedHydrographicNoteImpl;
import com.nho.service.model.impl.AbridgedHydrographicNoteModelImpl;
import com.nho.service.service.persistence.AbridgedHydrographicNotePersistence;
import com.nho.service.service.persistence.AbridgedHydrographicNoteUtil;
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
 * The persistence implementation for the abridged hydrographic note service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = AbridgedHydrographicNotePersistence.class)
public class AbridgedHydrographicNotePersistenceImpl
	extends BasePersistenceImpl<AbridgedHydrographicNote>
	implements AbridgedHydrographicNotePersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>AbridgedHydrographicNoteUtil</code> to access the abridged hydrographic note persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		AbridgedHydrographicNoteImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public AbridgedHydrographicNotePersistenceImpl() {
		setModelClass(AbridgedHydrographicNote.class);

		setModelImplClass(AbridgedHydrographicNoteImpl.class);
		setModelPKClass(long.class);

		setTable(AbridgedHydrographicNoteTable.INSTANCE);
	}

	/**
	 * Caches the abridged hydrographic note in the entity cache if it is enabled.
	 *
	 * @param abridgedHydrographicNote the abridged hydrographic note
	 */
	@Override
	public void cacheResult(AbridgedHydrographicNote abridgedHydrographicNote) {
		entityCache.putResult(
			AbridgedHydrographicNoteImpl.class,
			abridgedHydrographicNote.getPrimaryKey(), abridgedHydrographicNote);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the abridged hydrographic notes in the entity cache if it is enabled.
	 *
	 * @param abridgedHydrographicNotes the abridged hydrographic notes
	 */
	@Override
	public void cacheResult(
		List<AbridgedHydrographicNote> abridgedHydrographicNotes) {

		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (abridgedHydrographicNotes.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (AbridgedHydrographicNote abridgedHydrographicNote :
				abridgedHydrographicNotes) {

			if (entityCache.getResult(
					AbridgedHydrographicNoteImpl.class,
					abridgedHydrographicNote.getPrimaryKey()) == null) {

				cacheResult(abridgedHydrographicNote);
			}
		}
	}

	/**
	 * Clears the cache for all abridged hydrographic notes.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(AbridgedHydrographicNoteImpl.class);

		finderCache.clearCache(AbridgedHydrographicNoteImpl.class);
	}

	/**
	 * Clears the cache for the abridged hydrographic note.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(AbridgedHydrographicNote abridgedHydrographicNote) {
		entityCache.removeResult(
			AbridgedHydrographicNoteImpl.class, abridgedHydrographicNote);
	}

	@Override
	public void clearCache(
		List<AbridgedHydrographicNote> abridgedHydrographicNotes) {

		for (AbridgedHydrographicNote abridgedHydrographicNote :
				abridgedHydrographicNotes) {

			entityCache.removeResult(
				AbridgedHydrographicNoteImpl.class, abridgedHydrographicNote);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(AbridgedHydrographicNoteImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(
				AbridgedHydrographicNoteImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new abridged hydrographic note with the primary key. Does not add the abridged hydrographic note to the database.
	 *
	 * @param abridgedHydrographicNoteId the primary key for the new abridged hydrographic note
	 * @return the new abridged hydrographic note
	 */
	@Override
	public AbridgedHydrographicNote create(long abridgedHydrographicNoteId) {
		AbridgedHydrographicNote abridgedHydrographicNote =
			new AbridgedHydrographicNoteImpl();

		abridgedHydrographicNote.setNew(true);
		abridgedHydrographicNote.setPrimaryKey(abridgedHydrographicNoteId);

		abridgedHydrographicNote.setCompanyId(
			CompanyThreadLocal.getCompanyId());

		return abridgedHydrographicNote;
	}

	/**
	 * Removes the abridged hydrographic note with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note that was removed
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public AbridgedHydrographicNote remove(long abridgedHydrographicNoteId)
		throws NoSuchAbridgedHydrographicNoteException {

		return remove((Serializable)abridgedHydrographicNoteId);
	}

	/**
	 * Removes the abridged hydrographic note with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note that was removed
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public AbridgedHydrographicNote remove(Serializable primaryKey)
		throws NoSuchAbridgedHydrographicNoteException {

		Session session = null;

		try {
			session = openSession();

			AbridgedHydrographicNote abridgedHydrographicNote =
				(AbridgedHydrographicNote)session.get(
					AbridgedHydrographicNoteImpl.class, primaryKey);

			if (abridgedHydrographicNote == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchAbridgedHydrographicNoteException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(abridgedHydrographicNote);
		}
		catch (NoSuchAbridgedHydrographicNoteException noSuchEntityException) {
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
	protected AbridgedHydrographicNote removeImpl(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(abridgedHydrographicNote)) {
				abridgedHydrographicNote =
					(AbridgedHydrographicNote)session.get(
						AbridgedHydrographicNoteImpl.class,
						abridgedHydrographicNote.getPrimaryKeyObj());
			}

			if (abridgedHydrographicNote != null) {
				session.delete(abridgedHydrographicNote);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (abridgedHydrographicNote != null) {
			clearCache(abridgedHydrographicNote);
		}

		return abridgedHydrographicNote;
	}

	@Override
	public AbridgedHydrographicNote updateImpl(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		boolean isNew = abridgedHydrographicNote.isNew();

		if (!(abridgedHydrographicNote instanceof
				AbridgedHydrographicNoteModelImpl)) {

			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(abridgedHydrographicNote.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					abridgedHydrographicNote);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in abridgedHydrographicNote proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom AbridgedHydrographicNote implementation " +
					abridgedHydrographicNote.getClass());
		}

		AbridgedHydrographicNoteModelImpl abridgedHydrographicNoteModelImpl =
			(AbridgedHydrographicNoteModelImpl)abridgedHydrographicNote;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (abridgedHydrographicNote.getCreateDate() == null)) {
			if (serviceContext == null) {
				abridgedHydrographicNote.setCreateDate(date);
			}
			else {
				abridgedHydrographicNote.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!abridgedHydrographicNoteModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				abridgedHydrographicNote.setModifiedDate(date);
			}
			else {
				abridgedHydrographicNote.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(abridgedHydrographicNote);
			}
			else {
				abridgedHydrographicNote =
					(AbridgedHydrographicNote)session.merge(
						abridgedHydrographicNote);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			AbridgedHydrographicNoteImpl.class, abridgedHydrographicNote, false,
			true);

		if (isNew) {
			abridgedHydrographicNote.setNew(false);
		}

		abridgedHydrographicNote.resetOriginalValues();

		return abridgedHydrographicNote;
	}

	/**
	 * Returns the abridged hydrographic note with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public AbridgedHydrographicNote findByPrimaryKey(Serializable primaryKey)
		throws NoSuchAbridgedHydrographicNoteException {

		AbridgedHydrographicNote abridgedHydrographicNote = fetchByPrimaryKey(
			primaryKey);

		if (abridgedHydrographicNote == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchAbridgedHydrographicNoteException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return abridgedHydrographicNote;
	}

	/**
	 * Returns the abridged hydrographic note with the primary key or throws a <code>NoSuchAbridgedHydrographicNoteException</code> if it could not be found.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note
	 * @throws NoSuchAbridgedHydrographicNoteException if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public AbridgedHydrographicNote findByPrimaryKey(
			long abridgedHydrographicNoteId)
		throws NoSuchAbridgedHydrographicNoteException {

		return findByPrimaryKey((Serializable)abridgedHydrographicNoteId);
	}

	/**
	 * Returns the abridged hydrographic note with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param abridgedHydrographicNoteId the primary key of the abridged hydrographic note
	 * @return the abridged hydrographic note, or <code>null</code> if a abridged hydrographic note with the primary key could not be found
	 */
	@Override
	public AbridgedHydrographicNote fetchByPrimaryKey(
		long abridgedHydrographicNoteId) {

		return fetchByPrimaryKey((Serializable)abridgedHydrographicNoteId);
	}

	/**
	 * Returns all the abridged hydrographic notes.
	 *
	 * @return the abridged hydrographic notes
	 */
	@Override
	public List<AbridgedHydrographicNote> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<AbridgedHydrographicNote> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<AbridgedHydrographicNote> findAll(
		int start, int end,
		OrderByComparator<AbridgedHydrographicNote> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<AbridgedHydrographicNote> findAll(
		int start, int end,
		OrderByComparator<AbridgedHydrographicNote> orderByComparator,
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

		List<AbridgedHydrographicNote> list = null;

		if (useFinderCache) {
			list = (List<AbridgedHydrographicNote>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_ABRIDGEDHYDROGRAPHICNOTE);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_ABRIDGEDHYDROGRAPHICNOTE;

				sql = sql.concat(
					AbridgedHydrographicNoteModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<AbridgedHydrographicNote>)QueryUtil.list(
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
	 * Removes all the abridged hydrographic notes from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (AbridgedHydrographicNote abridgedHydrographicNote : findAll()) {
			remove(abridgedHydrographicNote);
		}
	}

	/**
	 * Returns the number of abridged hydrographic notes.
	 *
	 * @return the number of abridged hydrographic notes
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
					_SQL_COUNT_ABRIDGEDHYDROGRAPHICNOTE);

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
		return "abridgedHydrographicNoteId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_ABRIDGEDHYDROGRAPHICNOTE;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return AbridgedHydrographicNoteModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the abridged hydrographic note persistence.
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

		AbridgedHydrographicNoteUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		AbridgedHydrographicNoteUtil.setPersistence(null);

		entityCache.removeCache(AbridgedHydrographicNoteImpl.class.getName());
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

	private static final String _SQL_SELECT_ABRIDGEDHYDROGRAPHICNOTE =
		"SELECT abridgedHydrographicNote FROM AbridgedHydrographicNote abridgedHydrographicNote";

	private static final String _SQL_COUNT_ABRIDGEDHYDROGRAPHICNOTE =
		"SELECT COUNT(abridgedHydrographicNote) FROM AbridgedHydrographicNote abridgedHydrographicNote";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"abridgedHydrographicNote.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No AbridgedHydrographicNote exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		AbridgedHydrographicNotePersistenceImpl.class);

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}