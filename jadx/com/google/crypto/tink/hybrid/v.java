package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HybridConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f85855a = "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f85856b = "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final m6 f85857c = m6.fa();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final m6 f85858d = m6.fa();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final m6 f85859e = m6.fa();

    static {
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
        a0.e();
        e0.d();
        com.google.crypto.tink.aead.a.c();
        com.google.crypto.tink.daead.i.c();
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        f.m(true);
        com.google.crypto.tink.hybrid.internal.w.e(true);
    }
}