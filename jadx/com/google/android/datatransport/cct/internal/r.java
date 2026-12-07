package com.google.android.datatransport.cct.internal;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.h;
import r5.c;

/* JADX INFO: compiled from: ExternalPRequestContext.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class r {

    /* JADX INFO: compiled from: ExternalPRequestContext.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract r a();

        @o0
        public abstract a b(@q0 Integer num);
    }

    @o0
    public static a a() {
        return new h.b();
    }

    @q0
    public abstract Integer b();
}