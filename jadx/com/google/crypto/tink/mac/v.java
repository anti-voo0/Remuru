package com.google.crypto.tink.mac;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: MacConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f86484a = "type.googleapis.com/google.crypto.tink.HmacKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final m6 f86485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final m6 f86486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final m6 f86487d;

    static {
        m6 m6VarFa = m6.fa();
        f86485b = m6VarFa;
        f86486c = m6VarFa;
        f86487d = m6VarFa;
        try {
            c();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private v() {
    }

    @Deprecated
    public static void a() throws GeneralSecurityException {
        c();
    }

    @y5.a
    private static String b(String s10) {
        return s10;
    }

    public static void c() throws GeneralSecurityException {
        e0.e();
        l.e();
        t.m(true);
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        g.l(true);
    }

    @Deprecated
    public static void d() throws GeneralSecurityException {
        c();
    }
}