package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.d;
import r5.c;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
abstract class r {

    /* JADX INFO: compiled from: SendRequest.java */
    @c.a
    public static abstract class a {
        public abstract r a();

        abstract a b(com.google.android.datatransport.e eVar);

        abstract a c(com.google.android.datatransport.f<?> fVar);

        public <T> a d(com.google.android.datatransport.f<T> fVar, com.google.android.datatransport.e eVar, com.google.android.datatransport.k<T, byte[]> kVar) {
            c(fVar);
            b(eVar);
            e(kVar);
            return this;
        }

        abstract a e(com.google.android.datatransport.k<?, byte[]> kVar);

        public abstract a f(s sVar);

        public abstract a g(String str);
    }

    r() {
    }

    public static a a() {
        return new d.b();
    }

    public abstract com.google.android.datatransport.e b();

    abstract com.google.android.datatransport.f<?> c();

    public byte[] d() {
        return (byte[]) e().apply(c().c());
    }

    abstract com.google.android.datatransport.k<?, byte[]> e();

    public abstract s f();

    public abstract String g();
}