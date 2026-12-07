package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.c;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: JwtEcdsaPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class d extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f86089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x5.b f86090b;

    private d(l publicKey, x5.b privateKeyValue) {
        this.f86089a = publicKey;
        this.f86090b = privateKeyValue;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static d g(l publicKey, x5.b privateValue) throws GeneralSecurityException {
        l(privateValue.c(com.google.crypto.tink.u0.a()), publicKey.i(), publicKey.g().d());
        return new d(publicKey, privateValue);
    }

    private static void l(BigInteger privateValue, ECPoint publicPoint, c.b algorithm) throws GeneralSecurityException {
        BigInteger order = algorithm.a().getOrder();
        if (privateValue.signum() <= 0 || privateValue.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (!com.google.crypto.tink.internal.g.k(privateValue, algorithm.a()).equals(publicPoint)) {
            throw new GeneralSecurityException("Invalid private value");
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof d)) {
            return false;
        }
        d dVar = (d) o10;
        return dVar.f86089a.a(this.f86089a) && this.f86090b.a(dVar.f86090b);
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f86089a.g();
    }

    @Override // com.google.crypto.tink.jwt.x1
    public w1 e() {
        return this.f86089a.g();
    }

    @Override // com.google.crypto.tink.jwt.x1
    /* JADX INFO: renamed from: f */
    public y1 h() {
        return this.f86089a;
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f86089a;
    }

    public c i() {
        return this.f86089a.g();
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b j() {
        return this.f86090b;
    }

    public l k() {
        return this.f86089a;
    }
}