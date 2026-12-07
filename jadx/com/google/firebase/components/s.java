package com.google.firebase.components;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes5.dex */
class s implements o6.d, o6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private final Map<Class<?>, ConcurrentHashMap<o6.b<Object>, Executor>> f88277a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private Queue<o6.a<?>> f88278b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f88279c;

    s(Executor executor) {
        this.f88279c = executor;
    }

    private synchronized Set<Map.Entry<o6.b<Object>, Executor>> g(o6.a<?> aVar) {
        ConcurrentHashMap<o6.b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f88277a.get(aVar.b());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    @Override // o6.c
    public void a(final o6.a<?> aVar) {
        aVar.getClass();
        synchronized (this) {
            try {
                Queue<o6.a<?>> queue = this.f88278b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<o6.b<Object>, Executor> entry : g(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: com.google.firebase.components.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((o6.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o6.d
    public synchronized <T> void b(Class<T> cls, o6.b<? super T> bVar) {
        cls.getClass();
        bVar.getClass();
        if (this.f88277a.containsKey(cls)) {
            ConcurrentHashMap<o6.b<Object>, Executor> concurrentHashMap = this.f88277a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f88277a.remove(cls);
            }
        }
    }

    @Override // o6.d
    public <T> void c(Class<T> cls, o6.b<? super T> bVar) {
        d(cls, this.f88279c, bVar);
    }

    @Override // o6.d
    public synchronized <T> void d(Class<T> cls, Executor executor, o6.b<? super T> bVar) {
        try {
            cls.getClass();
            bVar.getClass();
            executor.getClass();
            if (!this.f88277a.containsKey(cls)) {
                this.f88277a.put(cls, new ConcurrentHashMap<>());
            }
            this.f88277a.get(cls).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void f() {
        Queue<o6.a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f88278b;
                if (queue != null) {
                    this.f88278b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<o6.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
    }
}