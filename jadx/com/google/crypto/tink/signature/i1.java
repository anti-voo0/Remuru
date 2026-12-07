package com.google.crypto.tink.signature;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SignatureConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f87363a = "type.googleapis.com/google.crypto.tink.EcdsaPublicKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f87364b = "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f87365c = "type.googleapis.com/google.crypto.tink.Ed25519PublicKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f87366d = "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f87367e = "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f87368f = "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f87369g = "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f87370h = "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final m6 f87371i = m6.fa();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final m6 f87372j = m6.fa();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static final m6 f87373k = m6.fa();

    static {
        try {
            c();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private i1() {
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
        j0.d();
        n0.e();
        g.i(true);
        w0.k(true);
        g1.k(true);
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        o.i(true);
    }
}