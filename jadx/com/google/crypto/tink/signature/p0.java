package com.google.crypto.tink.signature;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: RsaSsaPkcs1PrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f87563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.b f87564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.b f87565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b f87566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b f87567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x5.b f87568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x5.b f87569g;

    /* JADX INFO: compiled from: RsaSsaPkcs1PrivateKey.java */
    public static class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f87570h = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private q0 f87571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.b f87572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private x5.b f87573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private x5.b f87574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.h
        private x5.b f87575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.h
        private x5.b f87576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.h
        private x5.b f87577g;

        @com.google.crypto.tink.a
        public p0 a() throws GeneralSecurityException {
            q0 q0Var = this.f87571a;
            if (q0Var == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f87573c == null || this.f87574d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.f87572b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f87575e == null || this.f87576f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f87577g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerE = q0Var.i().e();
            BigInteger bigIntegerG = this.f87571a.g();
            BigInteger bigIntegerC = this.f87573c.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC2 = this.f87574d.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC3 = this.f87572b.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC4 = this.f87575e.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC5 = this.f87576f.c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC6 = this.f87577g.c(com.google.crypto.tink.u0.a());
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
                return new p0(this.f87571a, this.f87573c, this.f87574d, this.f87572b, this.f87575e, this.f87576f, this.f87577g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        @y5.a
        public b b(x5.b qInv) {
            this.f87577g = qInv;
            return this;
        }

        @y5.a
        public b c(x5.b dP, x5.b dQ) {
            this.f87575e = dP;
            this.f87576f = dQ;
            return this;
        }

        @y5.a
        public b d(x5.b p10, x5.b q10) {
            this.f87573c = p10;
            this.f87574d = q10;
            return this;
        }

        @y5.a
        public b e(x5.b d10) {
            this.f87572b = d10;
            return this;
        }

        @y5.a
        public b f(q0 publicKey) {
            this.f87571a = publicKey;
            return this;
        }

        private b() {
            this.f87571a = null;
            this.f87572b = null;
            this.f87573c = null;
            this.f87574d = null;
            this.f87575e = null;
            this.f87576f = null;
            this.f87577g = null;
        }
    }

    private p0(q0 publicKey, x5.b p10, x5.b q10, x5.b d10, x5.b dP, x5.b dQ, x5.b qInv) {
        this.f87563a = publicKey;
        this.f87565c = p10;
        this.f87566d = q10;
        this.f87564b = d10;
        this.f87567e = dP;
        this.f87568f = dQ;
        this.f87569g = qInv;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b g() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) o10;
        return p0Var.f87563a.a(this.f87563a) && this.f87565c.a(p0Var.f87565c) && this.f87566d.a(p0Var.f87566d) && this.f87564b.a(p0Var.f87564b) && this.f87567e.a(p0Var.f87567e) && this.f87568f.a(p0Var.f87568f) && this.f87569g.a(p0Var.f87569g);
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87563a.i();
    }

    @Override // com.google.crypto.tink.signature.n1
    public l1 e() {
        return this.f87563a.i();
    }

    @Override // com.google.crypto.tink.signature.n1
    /* JADX INFO: renamed from: f */
    public o1 h() {
        return this.f87563a;
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f87563a;
    }

    public x5.b i() {
        return this.f87569g;
    }

    public o0 j() {
        return this.f87563a.i();
    }

    public x5.b k() {
        return this.f87567e;
    }

    public x5.b l() {
        return this.f87568f;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b m() {
        return this.f87565c;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b n() {
        return this.f87566d;
    }

    public x5.b o() {
        return this.f87564b;
    }

    public q0 p() {
        return this.f87563a;
    }
}