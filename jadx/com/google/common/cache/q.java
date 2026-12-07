package com.google.common.cache;

import com.google.common.base.s0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LongAddables.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b(emulated = true)
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s0<p> f82267a;

    /* JADX INFO: compiled from: LongAddables.java */
    class a implements s0<p> {
        a() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p get() {
            return new r();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    class b implements s0<p> {
        b() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p get() {
            return new c();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    private static final class c extends AtomicLong implements p {
        private c() {
        }

        @Override // com.google.common.cache.p
        public long a() {
            return get();
        }

        @Override // com.google.common.cache.p
        public void add(long x10) {
            getAndAdd(x10);
        }

        @Override // com.google.common.cache.p
        public void increment() {
            getAndIncrement();
        }

        c(a aVar) {
        }
    }

    static {
        s0<p> bVar;
        try {
            new r();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f82267a = bVar;
    }

    q() {
    }

    public static p a() {
        return (p) f82267a.get();
    }
}