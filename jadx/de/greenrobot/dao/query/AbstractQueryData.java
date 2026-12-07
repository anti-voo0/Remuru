package de.greenrobot.dao.query;

import android.os.Process;
import android.util.SparseArray;
import de.greenrobot.dao.AbstractDao;
import de.greenrobot.dao.query.AbstractQuery;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractQueryData<T, Q extends AbstractQuery<T>> {
    final AbstractDao<T, ?> dao;
    final String[] initialValues;
    final SparseArray<WeakReference<Q>> queriesForThreads = new SparseArray<>();
    final String sql;

    AbstractQueryData(AbstractDao<T, ?> abstractDao, String str, String[] strArr) {
        this.dao = abstractDao;
        this.sql = str;
        this.initialValues = strArr;
    }

    protected abstract Q createQuery();

    Q forCurrentThread(Q q10) {
        if (Thread.currentThread() != q10.ownerThread) {
            return (Q) forCurrentThread();
        }
        String[] strArr = this.initialValues;
        System.arraycopy(strArr, 0, q10.parameters, 0, strArr.length);
        return q10;
    }

    void gc() {
        synchronized (this.queriesForThreads) {
            try {
                for (int size = this.queriesForThreads.size() - 1; size >= 0; size--) {
                    if (this.queriesForThreads.valueAt(size).get() == null) {
                        SparseArray<WeakReference<Q>> sparseArray = this.queriesForThreads;
                        sparseArray.remove(sparseArray.keyAt(size));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Q forCurrentThread() {
        Q q10;
        int iMyTid = Process.myTid();
        synchronized (this.queriesForThreads) {
            try {
                WeakReference<Q> weakReference = this.queriesForThreads.get(iMyTid);
                q10 = weakReference != null ? weakReference.get() : null;
                if (q10 == null) {
                    gc();
                    q10 = (Q) createQuery();
                    this.queriesForThreads.put(iMyTid, new WeakReference<>(q10));
                } else {
                    String[] strArr = this.initialValues;
                    System.arraycopy(strArr, 0, q10.parameters, 0, strArr.length);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q10;
    }
}