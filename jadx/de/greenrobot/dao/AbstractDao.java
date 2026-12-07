package de.greenrobot.dao;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.support.v4.media.c;
import androidx.media3.datasource.cache.j;
import de.greenrobot.dao.identityscope.IdentityScope;
import de.greenrobot.dao.identityscope.IdentityScopeLong;
import de.greenrobot.dao.internal.DaoConfig;
import de.greenrobot.dao.internal.FastCursor;
import de.greenrobot.dao.internal.TableStatements;
import de.greenrobot.dao.query.Query;
import de.greenrobot.dao.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDao<T, K> {
    protected final DaoConfig config;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    protected final SQLiteDatabase f96511db;
    protected IdentityScope<K, T> identityScope;
    protected IdentityScopeLong<T> identityScopeLong;
    protected final int pkOrdinal;
    protected final AbstractDaoSession session;
    protected TableStatements statements;

    public AbstractDao(DaoConfig daoConfig) {
        this(daoConfig, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteByKeyInsideSynchronized(K k10, SQLiteStatement sQLiteStatement) {
        if (k10 instanceof Long) {
            sQLiteStatement.bindLong(1, ((Long) k10).longValue());
        } else {
            if (k10 == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            sQLiteStatement.bindString(1, k10.toString());
        }
        sQLiteStatement.execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:51:0x0021, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[Catch: all -> 0x001c, TryCatch #2 {, blocks: (B:4:0x000f, B:6:0x0013, B:32:0x005f, B:34:0x0063, B:35:0x0066, B:28:0x0057, B:30:0x005b, B:31:0x005e, B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:53:0x000f, outer: #0, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void deleteInTxInternal(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        IdentityScope<K, T> identityScope;
        IdentityScope<K, T> identityScope2;
        assertSinglePk();
        SQLiteStatement deleteStatement = this.statements.getDeleteStatement();
        this.f96511db.beginTransaction();
        try {
            synchronized (deleteStatement) {
                IdentityScope<K, T> identityScope3 = this.identityScope;
                if (identityScope3 != null) {
                    identityScope3.lock();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            K keyVerified = getKeyVerified(it.next());
                            deleteByKeyInsideSynchronized(keyVerified, deleteStatement);
                            if (arrayList != null) {
                                arrayList.add(keyVerified);
                            }
                        }
                        if (iterable2 != null) {
                            for (K k10 : iterable2) {
                                deleteByKeyInsideSynchronized(k10, deleteStatement);
                                if (arrayList != null) {
                                    arrayList.add(k10);
                                }
                            }
                        }
                        identityScope = this.identityScope;
                        if (identityScope != null) {
                            identityScope.unlock();
                        }
                    } catch (Throwable th) {
                        IdentityScope<K, T> identityScope4 = this.identityScope;
                        if (identityScope4 != null) {
                            identityScope4.unlock();
                        }
                        throw th;
                    }
                } else {
                    if (iterable2 != null) {
                    }
                    identityScope = this.identityScope;
                    if (identityScope != null) {
                    }
                }
            }
            this.f96511db.setTransactionSuccessful();
            if (arrayList != null && (identityScope2 = this.identityScope) != null) {
                identityScope2.remove((Iterable) arrayList);
            }
        } finally {
            this.f96511db.endTransaction();
        }
    }

    private long executeInsert(T t10, SQLiteStatement sQLiteStatement) {
        long jExecuteInsert;
        if (this.f96511db.isDbLockedByCurrentThread()) {
            synchronized (sQLiteStatement) {
                bindValues(sQLiteStatement, t10);
                jExecuteInsert = sQLiteStatement.executeInsert();
            }
        } else {
            this.f96511db.beginTransaction();
            try {
                synchronized (sQLiteStatement) {
                    bindValues(sQLiteStatement, t10);
                    jExecuteInsert = sQLiteStatement.executeInsert();
                }
                this.f96511db.setTransactionSuccessful();
            } finally {
                this.f96511db.endTransaction();
            }
        }
        updateKeyAfterInsertAndAttach(t10, jExecuteInsert, true);
        return jExecuteInsert;
    }

    private void executeInsertInTx(SQLiteStatement sQLiteStatement, Iterable<T> iterable, boolean z10) {
        this.f96511db.beginTransaction();
        try {
            synchronized (sQLiteStatement) {
                IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    for (T t10 : iterable) {
                        bindValues(sQLiteStatement, t10);
                        if (z10) {
                            updateKeyAfterInsertAndAttach(t10, sQLiteStatement.executeInsert(), false);
                        } else {
                            sQLiteStatement.execute();
                        }
                    }
                    IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                } catch (Throwable th) {
                    IdentityScope<K, T> identityScope3 = this.identityScope;
                    if (identityScope3 != null) {
                        identityScope3.unlock();
                    }
                    throw th;
                }
            }
            this.f96511db.setTransactionSuccessful();
        } finally {
            this.f96511db.endTransaction();
        }
    }

    protected void assertSinglePk() {
        if (this.config.pkColumns.length == 1) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" (");
        throw new DaoException(c.a(sb2, this.config.tablename, ") does not have a single-column primary key"));
    }

    protected void attachEntity(T t10) {
    }

    protected abstract void bindValues(SQLiteStatement sQLiteStatement, T t10);

    public long count() {
        return DatabaseUtils.queryNumEntries(this.f96511db, "'" + this.config.tablename + '\'');
    }

    public void delete(T t10) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t10));
    }

    public void deleteAll() {
        j.a(new StringBuilder("DELETE FROM '"), this.config.tablename, "'", this.f96511db);
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public void deleteByKey(K k10) {
        assertSinglePk();
        SQLiteStatement deleteStatement = this.statements.getDeleteStatement();
        if (this.f96511db.isDbLockedByCurrentThread()) {
            synchronized (deleteStatement) {
                deleteByKeyInsideSynchronized(k10, deleteStatement);
            }
        } else {
            this.f96511db.beginTransaction();
            try {
                synchronized (deleteStatement) {
                    deleteByKeyInsideSynchronized(k10, deleteStatement);
                }
                this.f96511db.setTransactionSuccessful();
            } finally {
                this.f96511db.endTransaction();
            }
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.remove(k10);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t10) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.detach(getKeyVerified(t10), t10);
    }

    public String[] getAllColumns() {
        return this.config.allColumns;
    }

    public SQLiteDatabase getDatabase() {
        return this.f96511db;
    }

    protected abstract K getKey(T t10);

    protected K getKeyVerified(T t10) {
        K key = getKey(t10);
        if (key != null) {
            return key;
        }
        if (t10 == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.nonPkColumns;
    }

    public String[] getPkColumns() {
        return this.config.pkColumns;
    }

    public Property getPkProperty() {
        return this.config.pkProperty;
    }

    public Property[] getProperties() {
        return this.config.properties;
    }

    public AbstractDaoSession getSession() {
        return this.session;
    }

    TableStatements getStatements() {
        return this.config.statements;
    }

    public String getTablename() {
        return this.config.tablename;
    }

    public long insert(T t10) {
        return executeInsert(t10, this.statements.getInsertStatement());
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t10) {
        return executeInsert(t10, this.statements.getInsertOrReplaceStatement());
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z10) {
        executeInsertInTx(this.statements.getInsertOrReplaceStatement(), iterable, z10);
    }

    public long insertWithoutSettingPk(T t10) {
        long jExecuteInsert;
        long jExecuteInsert2;
        SQLiteStatement insertStatement = this.statements.getInsertStatement();
        if (this.f96511db.isDbLockedByCurrentThread()) {
            synchronized (insertStatement) {
                bindValues(insertStatement, t10);
                jExecuteInsert2 = insertStatement.executeInsert();
            }
            return jExecuteInsert2;
        }
        this.f96511db.beginTransaction();
        try {
            synchronized (insertStatement) {
                bindValues(insertStatement, t10);
                jExecuteInsert = insertStatement.executeInsert();
            }
            this.f96511db.setTransactionSuccessful();
            return jExecuteInsert;
        } finally {
            this.f96511db.endTransaction();
        }
    }

    protected abstract boolean isEntityUpdateable();

    public T load(K k10) {
        T t10;
        assertSinglePk();
        if (k10 == null) {
            return null;
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        return (identityScope == null || (t10 = identityScope.get(k10)) == null) ? loadUniqueAndCloseCursor(this.f96511db.rawQuery(this.statements.getSelectByKey(), new String[]{k10.toString()})) : t10;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.f96511db.rawQuery(this.statements.getSelectAll(), null));
    }

    protected List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    protected List<T> loadAllFromCursor(Cursor cursor) {
        IdentityScope<K, T> identityScope;
        CursorWindow window;
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList(count);
        if ((cursor instanceof CrossProcessCursor) && (window = ((CrossProcessCursor) cursor).getWindow()) != null) {
            if (window.getNumRows() == count) {
                cursor = new FastCursor(window);
            } else {
                DaoLog.d("Window vs. result size: " + window.getNumRows() + "/" + count);
            }
        }
        if (cursor.moveToFirst()) {
            IdentityScope<K, T> identityScope2 = this.identityScope;
            if (identityScope2 != null) {
                identityScope2.lock();
                this.identityScope.reserveRoom(count);
            }
            do {
                try {
                    arrayList.add(loadCurrent(cursor, 0, false));
                } finally {
                    identityScope = this.identityScope;
                    if (identityScope != null) {
                        identityScope.unlock();
                    }
                }
            } while (cursor.moveToNext());
            if (identityScope != null) {
                return arrayList;
            }
        }
        return arrayList;
    }

    public T loadByRowId(long j10) {
        return loadUniqueAndCloseCursor(this.f96511db.rawQuery(this.statements.getSelectByRowId(), new String[]{Long.toString(j10)}));
    }

    protected final T loadCurrent(Cursor cursor, int i10, boolean z10) {
        if (this.identityScopeLong != null) {
            if (i10 != 0 && cursor.isNull(this.pkOrdinal + i10)) {
                return null;
            }
            long j10 = cursor.getLong(this.pkOrdinal + i10);
            IdentityScopeLong<T> identityScopeLong = this.identityScopeLong;
            T t10 = z10 ? identityScopeLong.get2(j10) : identityScopeLong.get2NoLock(j10);
            if (t10 != null) {
                return t10;
            }
            T entity = readEntity(cursor, i10);
            attachEntity(entity);
            if (z10) {
                this.identityScopeLong.put2(j10, entity);
                return entity;
            }
            this.identityScopeLong.put2NoLock(j10, entity);
            return entity;
        }
        if (this.identityScope == null) {
            if (i10 != 0 && readKey(cursor, i10) == null) {
                return null;
            }
            T entity2 = readEntity(cursor, i10);
            attachEntity(entity2);
            return entity2;
        }
        K key = readKey(cursor, i10);
        if (i10 != 0 && key == null) {
            return null;
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        T noLock = z10 ? identityScope.get(key) : identityScope.getNoLock(key);
        if (noLock != null) {
            return noLock;
        }
        T entity3 = readEntity(cursor, i10);
        attachEntity(key, entity3, z10);
        return entity3;
    }

    protected final <O> O loadCurrentOther(AbstractDao<O, ?> abstractDao, Cursor cursor, int i10) {
        return abstractDao.loadCurrent(cursor, i10, true);
    }

    protected T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    protected T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public QueryBuilder<T> queryBuilder() {
        return QueryBuilder.internalCreate(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        return loadAllAndCloseCursor(this.f96511db.rawQuery(this.statements.getSelectAll() + str, strArr));
    }

    public Query<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public Query<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        return Query.internalCreate(this, this.statements.getSelectAll() + str, collection.toArray());
    }

    protected abstract T readEntity(Cursor cursor, int i10);

    protected abstract void readEntity(Cursor cursor, T t10, int i10);

    protected abstract K readKey(Cursor cursor, int i10);

    public void refresh(T t10) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t10);
        Cursor cursorRawQuery = this.f96511db.rawQuery(this.statements.getSelectByKey(), new String[]{keyVerified.toString()});
        try {
            if (!cursorRawQuery.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t10.getClass() + " with key " + keyVerified);
            }
            if (cursorRawQuery.isLast()) {
                readEntity(cursorRawQuery, t10, 0);
                attachEntity(keyVerified, t10, true);
            } else {
                throw new DaoException("Expected unique result, but count was " + cursorRawQuery.getCount());
            }
        } finally {
            cursorRawQuery.close();
        }
    }

    public void update(T t10) {
        assertSinglePk();
        SQLiteStatement updateStatement = this.statements.getUpdateStatement();
        if (this.f96511db.isDbLockedByCurrentThread()) {
            synchronized (updateStatement) {
                updateInsideSynchronized(t10, updateStatement, true);
            }
            return;
        }
        this.f96511db.beginTransaction();
        try {
            synchronized (updateStatement) {
                updateInsideSynchronized(t10, updateStatement, true);
            }
            this.f96511db.setTransactionSuccessful();
        } finally {
            this.f96511db.endTransaction();
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        SQLiteStatement updateStatement = this.statements.getUpdateStatement();
        this.f96511db.beginTransaction();
        try {
            synchronized (updateStatement) {
                IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    Iterator<T> it = iterable.iterator();
                    while (it.hasNext()) {
                        updateInsideSynchronized(it.next(), updateStatement, false);
                    }
                } finally {
                    IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                }
            }
            this.f96511db.setTransactionSuccessful();
        } finally {
            this.f96511db.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateInsideSynchronized(T t10, SQLiteStatement sQLiteStatement, boolean z10) {
        bindValues(sQLiteStatement, t10);
        int length = this.config.allColumns.length + 1;
        Object key = getKey(t10);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            sQLiteStatement.bindString(length, key.toString());
        }
        sQLiteStatement.execute();
        attachEntity(key, t10, z10);
    }

    protected abstract K updateKeyAfterInsert(T t10, long j10);

    protected void updateKeyAfterInsertAndAttach(T t10, long j10, boolean z10) {
        if (j10 != -1) {
            attachEntity(updateKeyAfterInsert(t10, j10), t10, z10);
        } else {
            DaoLog.w("Could not insert row (executeInsert returned -1)");
        }
    }

    public AbstractDao(DaoConfig daoConfig, AbstractDaoSession abstractDaoSession) {
        this.config = daoConfig;
        this.session = abstractDaoSession;
        this.f96511db = daoConfig.f96514db;
        IdentityScopeLong<T> identityScopeLong = (IdentityScope<K, T>) daoConfig.getIdentityScope();
        this.identityScope = identityScopeLong;
        if (identityScopeLong instanceof IdentityScopeLong) {
            this.identityScopeLong = identityScopeLong;
        }
        this.statements = daoConfig.statements;
        Property property = daoConfig.pkProperty;
        this.pkOrdinal = property != null ? property.ordinal : -1;
    }

    protected final void attachEntity(K k10, T t10, boolean z10) {
        attachEntity(t10);
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope == null || k10 == null) {
            return;
        }
        if (z10) {
            identityScope.put(k10, t10);
        } else {
            identityScope.putNoLock(k10, t10);
        }
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, Arrays.asList(kArr));
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), null);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public void insertInTx(Iterable<T> iterable, boolean z10) {
        executeInsertInTx(this.statements.getInsertStatement(), iterable, z10);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }
}