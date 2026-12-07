package com.google.crypto.tink.jwt;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtSignatureConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f86278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f86279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m6 f86284g;

    static {
        q.e();
        f86278a = "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
        o.d();
        f86279b = "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey";
        d1.d();
        f86280c = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey";
        f86281d = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
        s1.d();
        f86282e = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey";
        f86283f = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";
        f86284g = m6.fa();
    }

    private v1() {
    }

    public static void a() throws GeneralSecurityException {
        n0.d();
        q0.d();
        o.f(true);
        d1.f(true);
        s1.f(true);
    }
}