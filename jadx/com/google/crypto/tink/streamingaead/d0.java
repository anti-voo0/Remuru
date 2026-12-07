package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAeadConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f87653a = "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f87654b = "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final m6 f87655c = m6.fa();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m6 f87656d = m6.fa();

    static {
        try {
            c();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private d0() {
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
        l0.d();
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        g.m(true);
        p.n(true);
    }
}