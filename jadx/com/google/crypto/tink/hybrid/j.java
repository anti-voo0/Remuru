package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.subtle.w0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.x0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* JADX INFO: compiled from: EciesPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f85788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.h
    private final x5.b f85789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final x5.c f85790c;

    private j(k publicKey, @tb.h x5.b nistPrivateKeyValue, @tb.h x5.c x25519PrivateKeyBytes) {
        this.f85788a = publicKey;
        this.f85789b = nistPrivateKeyValue;
        this.f85790c = x25519PrivateKeyBytes;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static j g(k publicKey, x5.c x25519PrivateKeyBytes) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
        }
        if (publicKey.m() == null) {
            throw new GeneralSecurityException("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
        }
        if (x25519PrivateKeyBytes == null) {
            throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
        }
        p(x25519PrivateKeyBytes.e(u0.a()), publicKey.m().d());
        return new j(publicKey, null, x25519PrivateKeyBytes);
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static j i(k publicKey, x5.b nistPrivateKeyValue) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
        }
        if (publicKey.j() == null) {
            throw new GeneralSecurityException("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
        }
        if (nistPrivateKeyValue == null) {
            throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
        }
        o(nistPrivateKeyValue.c(u0.a()), publicKey.j(), publicKey.l().e());
        return new j(publicKey, nistPrivateKeyValue, null);
    }

    private static ECParameterSpec n(i.c curveType) {
        if (curveType == i.c.f85682b) {
            return com.google.crypto.tink.internal.g.f85930a;
        }
        if (curveType == i.c.f85683c) {
            return com.google.crypto.tink.internal.g.f85931b;
        }
        if (curveType == i.c.f85684d) {
            return com.google.crypto.tink.internal.g.f85932c;
        }
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + curveType);
    }

    private static void o(BigInteger privateValue, ECPoint publicPoint, i.c curveType) throws GeneralSecurityException {
        BigInteger order = n(curveType).getOrder();
        if (privateValue.signum() <= 0 || privateValue.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (!com.google.crypto.tink.internal.g.k(privateValue, n(curveType)).equals(publicPoint)) {
            throw new GeneralSecurityException("Invalid private value");
        }
    }

    private static void p(byte[] privateKeyBytes, byte[] publicKeyBytes) throws GeneralSecurityException {
        if (privateKeyBytes.length != 32) {
            throw new GeneralSecurityException("Private key bytes length for X25519 curve must be 32");
        }
        if (!Arrays.equals(w0.c(privateKeyBytes), publicKeyBytes)) {
            throw new GeneralSecurityException("Invalid private key for public key.");
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof j)) {
            return false;
        }
        j jVar = (j) o10;
        if (!this.f85788a.a(jVar.f85788a)) {
            return false;
        }
        x5.c cVar = this.f85790c;
        return (cVar == null && jVar.f85790c == null) ? this.f85789b.a(jVar.f85789b) : cVar.b(jVar.f85790c);
    }

    @Override // com.google.crypto.tink.hybrid.h0, com.google.crypto.tink.x0
    public o1 c() {
        return this.f85788a.l();
    }

    @Override // com.google.crypto.tink.hybrid.h0
    /* JADX INFO: renamed from: e */
    public g0 c() {
        return this.f85788a.l();
    }

    @Override // com.google.crypto.tink.hybrid.h0
    /* JADX INFO: renamed from: f */
    public i0 h() {
        return this.f85788a;
    }

    @Override // com.google.crypto.tink.hybrid.h0, com.google.crypto.tink.q1
    public x0 h() {
        return this.f85788a;
    }

    @tb.h
    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b j() {
        return this.f85789b;
    }

    public i k() {
        return this.f85788a.l();
    }

    public k l() {
        return this.f85788a;
    }

    @tb.h
    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c m() {
        return this.f85790c;
    }
}