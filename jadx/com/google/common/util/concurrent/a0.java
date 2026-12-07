package com.google.common.util.concurrent;

import com.google.common.collect.a8;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: AtomicLongMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.d
@o0
@com.google.common.annotations.b
public final class a0<K> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<K, AtomicLong> f84790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Map<K, Long> f84791b;

    /* JADX INFO: compiled from: AtomicLongMap.java */
    class a implements com.google.common.base.t<AtomicLong, Long> {
        a() {
        }

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long apply(AtomicLong atomic) {
            return Long.valueOf(atomic.get());
        }
    }

    private a0(ConcurrentHashMap<K, AtomicLong> map) {
        map.getClass();
        this.f84790a = map;
    }

    public static <K> a0<K> e() {
        return new a0<>(new ConcurrentHashMap());
    }

    public static <K> a0<K> f(Map<? extends K, ? extends Long> m10) {
        a0<K> a0VarE = e();
        a0VarE.p(m10);
        return a0VarE;
    }

    private Map<K, Long> g() {
        return Collections.unmodifiableMap(a8.D0(this.f84790a, new a()));
    }

    @y5.a
    public long a(K key, long delta) {
        AtomicLong atomicLongPutIfAbsent;
        long j10;
        long j11;
        do {
            atomicLongPutIfAbsent = this.f84790a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.f84790a.putIfAbsent(key, new AtomicLong(delta))) == null) {
                break;
            }
            do {
                j10 = atomicLongPutIfAbsent.get();
                if (j10 != 0) {
                    j11 = j10 + delta;
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j10, j11));
            return j11;
        } while (!this.f84790a.replace(key, atomicLongPutIfAbsent, new AtomicLong(delta)));
        return delta;
    }

    public Map<K, Long> b() {
        Map<K, Long> map = this.f84791b;
        if (map != null) {
            return map;
        }
        Map<K, Long> mapG = g();
        this.f84791b = mapG;
        return mapG;
    }

    public void c() {
        this.f84790a.clear();
    }

    public boolean d(Object key) {
        return this.f84790a.containsKey(key);
    }

    @y5.a
    public long h(K key) {
        return a(key, -1L);
    }

    public long i(K key) {
        AtomicLong atomicLong = this.f84790a.get(key);
        if (atomicLong == null) {
            return 0L;
        }
        return atomicLong.get();
    }

    @y5.a
    public long j(K key, long delta) {
        AtomicLong atomicLongPutIfAbsent;
        long j10;
        do {
            atomicLongPutIfAbsent = this.f84790a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.f84790a.putIfAbsent(key, new AtomicLong(delta))) == null) {
                return 0L;
            }
            do {
                j10 = atomicLongPutIfAbsent.get();
                if (j10 == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j10, j10 + delta));
            return j10;
        } while (!this.f84790a.replace(key, atomicLongPutIfAbsent, new AtomicLong(delta)));
        return 0L;
    }

    @y5.a
    public long k(K key) {
        return j(key, -1L);
    }

    @y5.a
    public long l(K key) {
        return j(key, 1L);
    }

    @y5.a
    public long m(K key) {
        return a(key, 1L);
    }

    public boolean n() {
        return this.f84790a.isEmpty();
    }

    @y5.a
    public long o(K key, long newValue) {
        AtomicLong atomicLongPutIfAbsent;
        long j10;
        do {
            atomicLongPutIfAbsent = this.f84790a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.f84790a.putIfAbsent(key, new AtomicLong(newValue))) == null) {
                return 0L;
            }
            do {
                j10 = atomicLongPutIfAbsent.get();
                if (j10 == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j10, newValue));
            return j10;
        } while (!this.f84790a.replace(key, atomicLongPutIfAbsent, new AtomicLong(newValue)));
        return 0L;
    }

    public void p(Map<? extends K, ? extends Long> m10) {
        for (Map.Entry<? extends K, ? extends Long> entry : m10.entrySet()) {
            o(entry.getKey(), entry.getValue().longValue());
        }
    }

    long q(K key, long newValue) {
        AtomicLong atomicLongPutIfAbsent;
        do {
            atomicLongPutIfAbsent = this.f84790a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.f84790a.putIfAbsent(key, new AtomicLong(newValue))) == null) {
                return 0L;
            }
            long j10 = atomicLongPutIfAbsent.get();
            if (j10 != 0) {
                return j10;
            }
        } while (!this.f84790a.replace(key, atomicLongPutIfAbsent, new AtomicLong(newValue)));
        return 0L;
    }

    @y5.a
    public long r(K key) {
        long j10;
        AtomicLong atomicLong = this.f84790a.get(key);
        if (atomicLong == null) {
            return 0L;
        }
        do {
            j10 = atomicLong.get();
            if (j10 == 0) {
                break;
            }
        } while (!atomicLong.compareAndSet(j10, 0L));
        this.f84790a.remove(key, atomicLong);
        return j10;
    }

    boolean s(K key, long value) {
        AtomicLong atomicLong = this.f84790a.get(key);
        if (atomicLong == null) {
            return false;
        }
        long j10 = atomicLong.get();
        if (j10 != value) {
            return false;
        }
        if (j10 != 0 && !atomicLong.compareAndSet(j10, 0L)) {
            return false;
        }
        this.f84790a.remove(key, atomicLong);
        return true;
    }

    public void t() {
        Iterator<Map.Entry<K, AtomicLong>> it = this.f84790a.entrySet().iterator();
        while (it.hasNext()) {
            AtomicLong value = it.next().getValue();
            if (value != null && value.get() == 0) {
                it.remove();
            }
        }
    }

    public String toString() {
        return this.f84790a.toString();
    }

    @y5.a
    public boolean u(K key) {
        return s(key, 0L);
    }

    boolean v(K key, long expectedOldValue, long newValue) {
        if (expectedOldValue == 0) {
            return q(key, newValue) == 0;
        }
        AtomicLong atomicLong = this.f84790a.get(key);
        if (atomicLong == null) {
            return false;
        }
        return atomicLong.compareAndSet(expectedOldValue, newValue);
    }

    public int w() {
        return this.f84790a.size();
    }

    public long x() {
        Iterator<AtomicLong> it = this.f84790a.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            j10 += it.next().get();
        }
        return j10;
    }
}