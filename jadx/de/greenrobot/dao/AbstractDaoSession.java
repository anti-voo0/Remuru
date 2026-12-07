package de.greenrobot.dao;

import android.database.sqlite.SQLiteDatabase;
import androidx.datastore.preferences.protobuf.o1;
import de.greenrobot.dao.async.AsyncSession;
import de.greenrobot.dao.query.QueryBuilder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractDaoSession {

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    private final SQLiteDatabase f96513db;
    private final Map<Class<?>, AbstractDao<?, ?>> entityToDao = new HashMap();

    public AbstractDaoSession(SQLiteDatabase sQLiteDatabase) {
        this.f96513db = sQLiteDatabase;
    }

    public <V> V callInTx(Callable<V> callable) throws Exception {
        this.f96513db.beginTransaction();
        try {
            V vCall = callable.call();
            this.f96513db.setTransactionSuccessful();
            return vCall;
        } finally {
            this.f96513db.endTransaction();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.f96513db.beginTransaction();
        try {
            try {
                V vCall = callable.call();
                this.f96513db.setTransactionSuccessful();
                return vCall;
            } catch (Exception e10) {
                throw new DaoException("Callable failed", e10);
            }
        } finally {
            this.f96513db.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t10) {
        getDao(t10.getClass()).delete(t10);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    public AbstractDao<?, ?> getDao(Class<? extends Object> cls) {
        AbstractDao<?, ?> abstractDao = this.entityToDao.get(cls);
        if (abstractDao != null) {
            return abstractDao;
        }
        throw new DaoException(o1.a("No DAO registered for ", cls));
    }

    public SQLiteDatabase getDatabase() {
        return this.f96513db;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t10) {
        return getDao(t10.getClass()).insert(t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t10) {
        return getDao(t10.getClass()).insertOrReplace(t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T, K> T load(Class<T> cls, K k10) {
        return (T) getDao(cls).load(k10);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return (List<T>) getDao(cls).loadAll();
    }

    public <T> QueryBuilder<T> queryBuilder(Class<T> cls) {
        return (QueryBuilder<T>) getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return (List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t10) {
        getDao(t10.getClass()).refresh(t10);
    }

    protected <T> void registerDao(Class<T> cls, AbstractDao<T, ?> abstractDao) {
        this.entityToDao.put(cls, abstractDao);
    }

    public void runInTx(Runnable runnable) {
        this.f96513db.beginTransaction();
        try {
            runnable.run();
            this.f96513db.setTransactionSuccessful();
        } finally {
            this.f96513db.endTransaction();
        }
    }

    public AsyncSession startAsyncSession() {
        return new AsyncSession(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t10) {
        getDao(t10.getClass()).update(t10);
    }
}