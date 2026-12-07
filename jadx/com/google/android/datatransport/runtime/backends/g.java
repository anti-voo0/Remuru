package com.google.android.datatransport.runtime.backends;

import androidx.annotation.q0;
import com.google.android.datatransport.runtime.backends.a;
import r5.c;

/* JADX INFO: compiled from: BackendRequest.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class g {

    /* JADX INFO: compiled from: BackendRequest.java */
    @c.a
    public static abstract class a {
        public abstract g a();

        public abstract a b(Iterable<com.google.android.datatransport.runtime.k> iterable);

        public abstract a c(@q0 byte[] bArr);
    }

    public static a a() {
        return new a.b();
    }

    public static g b(Iterable<com.google.android.datatransport.runtime.k> iterable) {
        a.b bVar = new a.b();
        bVar.b(iterable);
        return bVar.a();
    }

    public abstract Iterable<com.google.android.datatransport.runtime.k> c();

    @q0
    public abstract byte[] d();
}