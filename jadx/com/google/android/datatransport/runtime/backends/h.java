package com.google.android.datatransport.runtime.backends;

/* JADX INFO: compiled from: BackendResponse.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class h {

    /* JADX INFO: compiled from: BackendResponse.java */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static h a() {
        return new b(a.FATAL_ERROR, -1L);
    }

    public static h d() {
        return new b(a.INVALID_PAYLOAD, -1L);
    }

    public static h e(long j10) {
        return new b(a.OK, j10);
    }

    public static h f() {
        return new b(a.TRANSIENT_ERROR, -1L);
    }

    public abstract long b();

    public abstract a c();
}