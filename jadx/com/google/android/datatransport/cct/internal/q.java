package com.google.android.datatransport.cct.internal;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.g;
import r5.c;

/* JADX INFO: compiled from: ExperimentIds.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class q {

    /* JADX INFO: compiled from: ExperimentIds.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract q a();

        @o0
        public abstract a b(@q0 byte[] bArr);

        @o0
        public abstract a c(@q0 byte[] bArr);
    }

    @o0
    public static a a() {
        return new g.b();
    }

    @q0
    public abstract byte[] b();

    @q0
    public abstract byte[] c();
}