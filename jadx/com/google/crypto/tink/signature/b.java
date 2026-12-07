package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: EcdsaPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class b extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f87320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.b f87321b;

    /* JADX INFO: renamed from: com.google.crypto.tink.signature.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EcdsaPrivateKey.java */
    public static class C0930b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f87322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x5.b f87323b;

        private static void d(BigInteger privateValue, ECPoint publicPoint, a.c curveType) throws GeneralSecurityException {
            BigInteger order = curveType.b().getOrder();
            if (privateValue.signum() <= 0 || privateValue.compareTo(order) >= 0) {
                throw new GeneralSecurityException("Invalid private value");
            }
            if (!com.google.crypto.tink.internal.g.k(privateValue, curveType.b()).equals(publicPoint)) {
                throw new GeneralSecurityException("Invalid private value");
            }
        }

        @com.google.crypto.tink.a
        public b a() throws GeneralSecurityException {
            if (this.f87322a == null) {
                throw new GeneralSecurityException("Cannot build without a ecdsa public key");
            }
            x5.b bVar = this.f87323b;
            if (bVar == null) {
                throw new GeneralSecurityException("Cannot build without a private value");
            }
            d(bVar.c(com.google.crypto.tink.u0.a()), this.f87322a.i(), this.f87322a.g().c());
            return new b(this.f87322a, this.f87323b);
        }

        @y5.a
        public C0930b b(x5.b privateValue) {
            this.f87323b = privateValue;
            return this;
        }

        @y5.a
        public C0930b c(c publicKey) {
            this.f87322a = publicKey;
            return this;
        }

        private C0930b() {
            this.f87322a = null;
            this.f87323b = null;
        }
    }

    private b(c publicKey, x5.b privateValue) {
        this.f87320a = publicKey;
        this.f87321b = privateValue;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static C0930b g() {
        return new C0930b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof b)) {
            return false;
        }
        b bVar = (b) o10;
        return bVar.f87320a.a(this.f87320a) && this.f87321b.a(bVar.f87321b);
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87320a.g();
    }

    @Override // com.google.crypto.tink.signature.n1
    public l1 e() {
        return this.f87320a.g();
    }

    @Override // com.google.crypto.tink.signature.n1
    /* JADX INFO: renamed from: f */
    public o1 h() {
        return this.f87320a;
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f87320a;
    }

    public com.google.crypto.tink.signature.a i() {
        return this.f87320a.g();
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b j() {
        return this.f87321b;
    }

    public c k() {
        return this.f87320a;
    }
}