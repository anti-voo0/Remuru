package com.google.android.datatransport;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.b;
import r5.c;

/* JADX INFO: compiled from: EventContext.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class g {

    /* JADX INFO: compiled from: EventContext.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract g a();

        @o0
        public abstract a b(byte[] bArr);

        @o0
        public abstract a c(byte[] bArr);

        @o0
        public abstract a d(String str);
    }

    public static a a() {
        return new b.C0811b();
    }

    @q0
    public abstract byte[] b();

    @q0
    public abstract byte[] c();

    @q0
    public abstract String d();
}