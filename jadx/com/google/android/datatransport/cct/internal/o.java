package com.google.android.datatransport.cct.internal;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.e;
import r5.c;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class o {

    /* JADX INFO: compiled from: ClientInfo.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract o a();

        @o0
        public abstract a b(@q0 com.google.android.datatransport.cct.internal.a aVar);

        @o0
        public abstract a c(@q0 b bVar);
    }

    /* JADX INFO: compiled from: ClientInfo.java */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        b(int i10) {
            this.value = i10;
        }
    }

    @o0
    public static a a() {
        return new e.b();
    }

    @q0
    public abstract com.google.android.datatransport.cct.internal.a b();

    @q0
    public abstract b c();
}