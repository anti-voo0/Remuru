package com.google.firebase.installations.remote;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.installations.remote.b;
import r5.c;

/* JADX INFO: compiled from: TokenResult.java */
/* JADX INFO: loaded from: classes5.dex */
@r5.c
public abstract class f {

    /* JADX INFO: compiled from: TokenResult.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract f a();

        @o0
        public abstract a b(@o0 b bVar);

        @o0
        public abstract a c(@o0 String str);

        @o0
        public abstract a d(long j10);
    }

    /* JADX INFO: compiled from: TokenResult.java */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @o0
    public static a a() {
        b.C0961b c0961b = new b.C0961b();
        c0961b.d(0L);
        return c0961b;
    }

    @q0
    public abstract b b();

    @q0
    public abstract String c();

    @o0
    public abstract long d();

    @o0
    public abstract a e();
}