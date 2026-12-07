package com.google.crypto.tink.jwt;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1PrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a1 f86252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.b f86253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.b f86254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b f86255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b f86256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x5.b f86257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x5.b f86258g;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PrivateKey.java */
    public static class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f86259h = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<a1> f86260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<x5.b> f86261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<x5.b> f86262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<x5.b> f86263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Optional<x5.b> f86264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Optional<x5.b> f86265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Optional<x5.b> f86266g;

        @com.google.crypto.tink.a
        public s0 a() throws GeneralSecurityException {
            if (!this.f86260a.isPresent()) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (!this.f86262c.isPresent() || !this.f86263d.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (!this.f86261b.isPresent()) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (!this.f86264e.isPresent() || !this.f86265f.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (!this.f86266g.isPresent()) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerG = this.f86260a.get().i().g();
            BigInteger bigIntegerG2 = this.f86260a.get().g();
            BigInteger bigIntegerC = this.f86262c.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC2 = this.f86263d.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC3 = this.f86261b.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC4 = this.f86264e.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC5 = this.f86265f.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC6 = this.f86266g.get().c(com.google.crypto.tink.u0.a());
            if (!bigIntegerC.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigIntegerC2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigIntegerC.multiply(bigIntegerC2).equals(bigIntegerG2)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerC.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerC2.subtract(bigInteger);
            if (!bigIntegerG.multiply(bigIntegerC3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!bigIntegerG.multiply(bigIntegerC4).mod(bigIntegerSubtract).equals(bigInteger)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!bigIntegerG.multiply(bigIntegerC5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (bigIntegerC2.multiply(bigIntegerC6).mod(bigIntegerC).equals(bigInteger)) {
                return new s0(this.f86260a.get(), this.f86262c.get(), this.f86263d.get(), this.f86261b.get(), this.f86264e.get(), this.f86265f.get(), this.f86266g.get());
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        @y5.a
        public b b(x5.b qInv) {
            this.f86266g = Optional.of(qInv);
            return this;
        }

        @y5.a
        public b c(x5.b dP, x5.b dQ) {
            this.f86264e = Optional.of(dP);
            this.f86265f = Optional.of(dQ);
            return this;
        }

        @y5.a
        public b d(x5.b p10, x5.b q10) {
            this.f86262c = Optional.of(p10);
            this.f86263d = Optional.of(q10);
            return this;
        }

        @y5.a
        public b e(x5.b d10) {
            this.f86261b = Optional.of(d10);
            return this;
        }

        @y5.a
        public b f(a1 publicKey) {
            this.f86260a = Optional.of(publicKey);
            return this;
        }

        private b() {
            this.f86260a = Optional.empty();
            this.f86261b = Optional.empty();
            this.f86262c = Optional.empty();
            this.f86263d = Optional.empty();
            this.f86264e = Optional.empty();
            this.f86265f = Optional.empty();
            this.f86266g = Optional.empty();
        }
    }

    private s0(a1 publicKey, x5.b p10, x5.b q10, x5.b d10, x5.b dP, x5.b dQ, x5.b qInv) {
        this.f86252a = publicKey;
        this.f86254c = p10;
        this.f86255d = q10;
        this.f86253b = d10;
        this.f86256e = dP;
        this.f86257f = dQ;
        this.f86258g = qInv;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b g() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) o10;
        return s0Var.f86252a.a(this.f86252a) && this.f86254c.a(s0Var.f86254c) && this.f86255d.a(s0Var.f86255d) && this.f86253b.a(s0Var.f86253b) && this.f86256e.a(s0Var.f86256e) && this.f86257f.a(s0Var.f86257f) && this.f86258g.a(s0Var.f86258g);
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f86252a.i();
    }

    @Override // com.google.crypto.tink.jwt.x1
    public w1 e() {
        return this.f86252a.i();
    }

    @Override // com.google.crypto.tink.jwt.x1
    /* JADX INFO: renamed from: f */
    public y1 h() {
        return this.f86252a;
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f86252a;
    }

    public x5.b i() {
        return this.f86258g;
    }

    public r0 j() {
        return this.f86252a.i();
    }

    public x5.b k() {
        return this.f86256e;
    }

    public x5.b l() {
        return this.f86257f;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b m() {
        return this.f86254c;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b n() {
        return this.f86255d;
    }

    public x5.b o() {
        return this.f86253b;
    }

    public a1 p() {
        return this.f86252a;
    }
}