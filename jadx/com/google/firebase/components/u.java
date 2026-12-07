package com.google.firebase.components;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes5.dex */
class u<T> implements r6.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f88284b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<r6.b<T>> f88283a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection<r6.b<T>> collection) {
        this.f88283a.addAll(collection);
    }

    static u<?> b(Collection<r6.b<?>> collection) {
        return new u<>((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator<r6.b<T>> it = this.f88283a.iterator();
            while (it.hasNext()) {
                this.f88284b.add(it.next().get());
            }
            this.f88283a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(r6.b<T> bVar) {
        try {
            if (this.f88284b == null) {
                this.f88283a.add(bVar);
            } else {
                this.f88284b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r6.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f88284b == null) {
            synchronized (this) {
                try {
                    if (this.f88284b == null) {
                        this.f88284b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f88284b);
    }
}