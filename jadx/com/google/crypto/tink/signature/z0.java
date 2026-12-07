package com.google.crypto.tink.signature;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: RsaSsaPssPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a1 f87616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.b f87617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.b f87618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b f87619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b f87620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x5.b f87621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x5.b f87622g;

    /* JADX INFO: compiled from: RsaSsaPssPrivateKey.java */
    public static class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f87623h = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private a1 f87624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.b f87625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private x5.b f87626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private x5.b f87627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.h
        private x5.b f87628e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.h
        private x5.b f87629f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.h
        private x5.b f87630g;

        @com.google.crypto.tink.a
        public z0 a() throws GeneralSecurityException {
            a1 a1Var = this.f87624a;
            if (a1Var == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f87626c == null || this.f87627d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.f87625b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f87628e == null || this.f87629f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f87630g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerE = a1Var.i().e();
            BigInteger bigIntegerG = this.f87624a.g();
            BigInteger bigIntegerC = this.f87626c.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC2 = this.f87627d.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC3 = this.f87625b.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC4 = this.f87628e.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC5 = this.f87629f.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC6 = this.f87630g.c(com.google.crypto.tink.u0.a());
            if (!bigIntegerC.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigIntegerC2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigIntegerC.multiply(bigIntegerC2).equals(bigIntegerG)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerC.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerC2.subtract(bigInteger);
            if (!bigIntegerE.multiply(bigIntegerC3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!bigIntegerE.multiply(bigIntegerC4).mod(bigIntegerSubtract).equals(bigInteger)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!bigIntegerE.multiply(bigIntegerC5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (bigIntegerC2.multiply(bigIntegerC6).mod(bigIntegerC).equals(bigInteger)) {
                return new z0(this.f87624a, this.f87626c, this.f87627d, this.f87625b, this.f87628e, this.f87629f, this.f87630g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        @y5.a
        public b b(x5.b qInv) {
            this.f87630g = qInv;
            return this;
        }

        @y5.a
        public b c(x5.b dP, x5.b dQ) {
            this.f87628e = dP;
            this.f87629f = dQ;
            return this;
        }

        @y5.a
        public b d(x5.b p10, x5.b q10) {
            this.f87626c = p10;
            this.f87627d = q10;
            return this;
        }

        @y5.a
        public b e(x5.b d10) {
            this.f87625b = d10;
            return this;
        }

        @y5.a
        public b f(a1 publicKey) {
            this.f87624a = publicKey;
            return this;
        }

        private b() {
            this.f87624a = null;
            this.f87625b = null;
            this.f87626c = null;
            this.f87627d = null;
            this.f87628e = null;
            this.f87629f = null;
            this.f87630g = null;
        }
    }

    private z0(a1 publicKey, x5.b p10, x5.b q10, x5.b d10, x5.b dP, x5.b dQ, x5.b qInv) {
        this.f87616a = publicKey;
        this.f87618c = p10;
        this.f87619d = q10;
        this.f87617b = d10;
        this.f87620e = dP;
        this.f87621f = dQ;
        this.f87622g = qInv;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b g() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) o10;
        return z0Var.f87616a.a(this.f87616a) && this.f87618c.a(z0Var.f87618c) && this.f87619d.a(z0Var.f87619d) && this.f87617b.a(z0Var.f87617b) && this.f87620e.a(z0Var.f87620e) && this.f87621f.a(z0Var.f87621f) && this.f87622g.a(z0Var.f87622g);
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87616a.i();
    }

    @Override // com.google.crypto.tink.signature.n1
    public l1 e() {
        return this.f87616a.i();
    }

    @Override // com.google.crypto.tink.signature.n1
    /* JADX INFO: renamed from: f */
    public o1 h() {
        return this.f87616a;
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f87616a;
    }

    public x5.b i() {
        return this.f87622g;
    }

    public y0 j() {
        return this.f87616a.i();
    }

    public x5.b k() {
        return this.f87620e;
    }

    public x5.b l() {
        return this.f87621f;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b m() {
        return this.f87618c;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b n() {
        return this.f87619d;
    }

    public x5.b o() {
        return this.f87617b;
    }

    public a1 p() {
        return this.f87616a;
    }
}