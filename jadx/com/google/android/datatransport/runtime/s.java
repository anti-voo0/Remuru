package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.annotation.c1;
import androidx.annotation.q0;
import com.google.android.datatransport.runtime.e;
import r5.c;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class s {

    /* JADX INFO: compiled from: TransportContext.java */
    @c.a
    public static abstract class a {
        public abstract s a();

        public abstract a b(String str);

        public abstract a c(@q0 byte[] bArr);

        @c1({c1.a.LIBRARY_GROUP})
        public abstract a d(com.google.android.datatransport.h hVar);
    }

    public static a a() {
        e.b bVar = new e.b();
        bVar.d(com.google.android.datatransport.h.DEFAULT);
        return bVar;
    }

    public abstract String b();

    @q0
    public abstract byte[] c();

    @c1({c1.a.LIBRARY_GROUP})
    public abstract com.google.android.datatransport.h d();

    public boolean e() {
        return c() != null;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public s f(com.google.android.datatransport.h hVar) {
        a aVarA = a();
        aVarA.b(b());
        aVarA.d(hVar);
        aVarA.c(c());
        return aVarA.a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}