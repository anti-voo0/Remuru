package com.google.crypto.tink.aead;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AeadConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f85211a = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f85212b = "type.googleapis.com/google.crypto.tink.AesGcmKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f85213c = "type.googleapis.com/google.crypto.tink.AesGcmSivKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f85214d = "type.googleapis.com/google.crypto.tink.AesEaxKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f85215e = "type.googleapis.com/google.crypto.tink.KmsAeadKey";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f85216f = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f85217g = "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f85218h = "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final m6 f85219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final m6 f85220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static final m6 f85221k;

    static {
        m6 m6VarFa = m6.fa();
        f85219i = m6VarFa;
        f85220j = m6VarFa;
        f85221k = m6VarFa;
        try {
            c();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private a() {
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
        k.e();
        com.google.crypto.tink.mac.v.c();
        q.i(true);
        h0.n(true);
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        y.m(true);
        q0.n(true);
        x0.j(true);
        b1.g(true);
        f1.o(true);
        q2.j(true);
        i2.d(true);
    }

    @Deprecated
    public static void d() throws GeneralSecurityException {
        c();
    }
}