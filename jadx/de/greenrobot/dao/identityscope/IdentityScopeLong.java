package de.greenrobot.dao.identityscope;

import de.greenrobot.dao.internal.LongHashMap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class IdentityScopeLong<T> implements IdentityScope<Long, T> {
    private final LongHashMap<Reference<T>> map = new LongHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        } finally {
            this.lock.unlock();
        }
    }

    public T get2(long j10) {
        this.lock.lock();
        try {
            Reference<T> reference = this.map.get(j10);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    public T get2NoLock(long j10) {
        Reference<T> reference = this.map.get(j10);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void lock() {
        this.lock.lock();
    }

    public void put2(long j10, T t10) {
        this.lock.lock();
        try {
            this.map.put(j10, new WeakReference(t10));
        } finally {
            this.lock.unlock();
        }
    }

    public void put2NoLock(long j10, T t10) {
        this.map.put(j10, new WeakReference(t10));
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void reserveRoom(int i10) {
        this.map.reserveRoom(i10);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void unlock() {
        this.lock.unlock();
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public boolean detach(Long l10, T t10) {
        this.lock.lock();
        try {
            if (get(l10) != t10 || t10 == null) {
                this.lock.unlock();
                return false;
            }
            remove(l10);
            this.lock.unlock();
            return true;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public T get(Long l10) {
        return get2(l10.longValue());
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public T getNoLock(Long l10) {
        return get2NoLock(l10.longValue());
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void put(Long l10, T t10) {
        put2(l10.longValue(), t10);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void putNoLock(Long l10, T t10) {
        put2NoLock(l10.longValue(), t10);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void remove(Long l10) {
        this.lock.lock();
        try {
            this.map.remove(l10.longValue());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void remove(Iterable<Long> iterable) {
        this.lock.lock();
        try {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                this.map.remove(it.next().longValue());
            }
        } finally {
            this.lock.unlock();
        }
    }
}