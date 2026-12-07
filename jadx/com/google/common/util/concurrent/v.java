package com.google.common.util.concurrent;

import com.google.common.collect.y9;
import com.google.common.util.concurrent.f;
import f7.h;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: compiled from: AggregateFutureState.java */
/* JADX INFO: loaded from: classes4.dex */
@f7.h(h.a.FULL)
@o0
@com.google.common.annotations.b(emulated = true)
abstract class v<OutputT> extends f.j<OutputT> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f85143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s1 f85144d = new s1(v.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private volatile Set<Throwable> f85145a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f85146b;

    /* JADX INFO: compiled from: AggregateFutureState.java */
    private static abstract class b {
        private b() {
        }

        abstract void a(v<?> state, @tb.a Set<Throwable> expect, Set<Throwable> update);

        abstract int b(v<?> state);

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AggregateFutureState.java */
    private static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super v<?>, ? super Set<Throwable>> f85147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicIntegerFieldUpdater<? super v<?>> f85148b;

        c(AtomicReferenceFieldUpdater<? super v<?>, ? super Set<Throwable>> seenExceptionsUpdater, AtomicIntegerFieldUpdater<? super v<?>> remainingCountUpdater) {
            this.f85147a = seenExceptionsUpdater;
            this.f85148b = remainingCountUpdater;
        }

        @Override // com.google.common.util.concurrent.v.b
        void a(v<?> state, @tb.a Set<Throwable> expect, Set<Throwable> update) {
            androidx.concurrent.futures.c.a(this.f85147a, state, expect, update);
        }

        @Override // com.google.common.util.concurrent.v.b
        int b(v<?> state) {
            return this.f85148b.decrementAndGet(state);
        }
    }

    /* JADX INFO: compiled from: AggregateFutureState.java */
    private static final class d extends b {
        private d() {
        }

        @Override // com.google.common.util.concurrent.v.b
        void a(v<?> state, @tb.a Set<Throwable> expect, Set<Throwable> update) {
            synchronized (state) {
                try {
                    if (((v) state).f85145a == expect) {
                        ((v) state).f85145a = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.v.b
        int b(v<?> state) {
            int iC;
            synchronized (state) {
                iC = v.c(state);
            }
            return iC;
        }

        d(a aVar) {
        }
    }

    static {
        Throwable th;
        b dVar;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(v.class, Set.class, "a"), AtomicIntegerFieldUpdater.newUpdater(v.class, "b"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            dVar = new d();
        }
        f85143c = dVar;
        if (th != null) {
            f85144d.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    v(int remainingFutures) {
        this.f85146b = remainingFutures;
    }

    static /* synthetic */ int c(v vVar) {
        int i10 = vVar.f85146b - 1;
        vVar.f85146b = i10;
        return i10;
    }

    abstract void d(Set<Throwable> seen);

    final void e() {
        this.f85145a = null;
    }

    final int f() {
        return f85143c.b(this);
    }

    final Set<Throwable> g() {
        Set<Throwable> set = this.f85145a;
        if (set != null) {
            return set;
        }
        Set<Throwable> setP = y9.p();
        d(setP);
        f85143c.a(this, null, setP);
        Set<Throwable> set2 = this.f85145a;
        Objects.requireNonNull(set2);
        return set2;
    }
}