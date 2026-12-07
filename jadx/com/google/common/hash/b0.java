package com.google.common.hash;

import com.google.common.base.s0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LongAddables.java */
/* JADX INFO: loaded from: classes4.dex */
@k
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s0<a0> f83993a;

    /* JADX INFO: compiled from: LongAddables.java */
    class a implements s0<a0> {
        a() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a0 get() {
            return new c0();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    class b implements s0<a0> {
        b() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a0 get() {
            return new c();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    private static final class c extends AtomicLong implements a0 {
        private c() {
        }

        @Override // com.google.common.hash.a0
        public long a() {
            return get();
        }

        @Override // com.google.common.hash.a0
        public void add(long x10) {
            getAndAdd(x10);
        }

        @Override // com.google.common.hash.a0
        public void increment() {
            getAndIncrement();
        }

        c(a aVar) {
        }
    }

    static {
        s0<a0> bVar;
        try {
            new c0();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f83993a = bVar;
    }

    b0() {
    }

    public static a0 a() {
        return (a0) f83993a.get();
    }
}