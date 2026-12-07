package de.greenrobot.dao.identityscope;

/* JADX INFO: loaded from: classes7.dex */
public interface IdentityScope<K, T> {
    void clear();

    boolean detach(K k10, T t10);

    T get(K k10);

    T getNoLock(K k10);

    void lock();

    void put(K k10, T t10);

    void putNoLock(K k10, T t10);

    void remove(Iterable<K> iterable);

    void remove(K k10);

    void reserveRoom(int i10);

    void unlock();
}