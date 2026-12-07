package com.google.crypto.tink.jwt;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPssPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1 f86129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.b f86130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.b f86131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.b f86132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.b f86133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x5.b f86134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x5.b f86135g;

    /* JADX INFO: compiled from: JwtRsaSsaPssPrivateKey.java */
    public static class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f86136h = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<p1> f86137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<x5.b> f86138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<x5.b> f86139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<x5.b> f86140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Optional<x5.b> f86141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Optional<x5.b> f86142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Optional<x5.b> f86143g;

        @com.google.crypto.tink.a
        public h1 a() throws GeneralSecurityException {
            if (!this.f86137a.isPresent()) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PSS public key");
            }
            if (!this.f86139c.isPresent() || !this.f86140d.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (!this.f86138b.isPresent()) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (!this.f86141e.isPresent() || !this.f86142f.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (!this.f86143g.isPresent()) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerG = this.f86137a.get().i().g();
            BigInteger bigIntegerG2 = this.f86137a.get().g();
            BigInteger bigIntegerC = this.f86139c.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC2 = this.f86140d.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC3 = this.f86138b.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC4 = this.f86141e.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC5 = this.f86142f.get().c(com.google.crypto.tink.u0.a());
            BigInteger bigIntegerC6 = this.f86143g.get().c(com.google.crypto.tink.u0.a());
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
                return new h1(this.f86137a.get(), this.f86139c.get(), this.f86140d.get(), this.f86138b.get(), this.f86141e.get(), this.f86142f.get(), this.f86143g.get());
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        @y5.a
        public b b(x5.b qInv) {
            this.f86143g = Optional.of(qInv);
            return this;
        }

        @y5.a
        public b c(x5.b dP, x5.b dQ) {
            this.f86141e = Optional.of(dP);
            this.f86142f = Optional.of(dQ);
            return this;
        }

        @y5.a
        public b d(x5.b p10, x5.b q10) {
            this.f86139c = Optional.of(p10);
            this.f86140d = Optional.of(q10);
            return this;
        }

        @y5.a
        public b e(x5.b d10) {
            this.f86138b = Optional.of(d10);
            return this;
        }

        @y5.a
        public b f(p1 publicKey) {
            this.f86137a = Optional.of(publicKey);
            return this;
        }

        private b() {
            this.f86137a = Optional.empty();
            this.f86138b = Optional.empty();
            this.f86139c = Optional.empty();
            this.f86140d = Optional.empty();
            this.f86141e = Optional.empty();
            this.f86142f = Optional.empty();
            this.f86143g = Optional.empty();
        }
    }

    private h1(p1 publicKey, x5.b p10, x5.b q10, x5.b d10, x5.b dP, x5.b dQ, x5.b qInv) {
        this.f86129a = publicKey;
        this.f86131c = p10;
        this.f86132d = q10;
        this.f86130b = d10;
        this.f86133e = dP;
        this.f86134f = dQ;
        this.f86135g = qInv;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b g() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) o10;
        return h1Var.f86129a.a(this.f86129a) && this.f86131c.a(h1Var.f86131c) && this.f86132d.a(h1Var.f86132d) && this.f86130b.a(h1Var.f86130b) && this.f86133e.a(h1Var.f86133e) && this.f86134f.a(h1Var.f86134f) && this.f86135g.a(h1Var.f86135g);
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f86129a.i();
    }

    @Override // com.google.crypto.tink.jwt.x1
    public w1 e() {
        return this.f86129a.i();
    }

    @Override // com.google.crypto.tink.jwt.x1
    /* JADX INFO: renamed from: f */
    public y1 h() {
        return this.f86129a;
    }

    @Override // com.google.crypto.tink.jwt.x1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f86129a;
    }

    public x5.b i() {
        return this.f86135g;
    }

    public g1 j() {
        return this.f86129a.i();
    }

    public x5.b k() {
        return this.f86133e;
    }

    public x5.b l() {
        return this.f86134f;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b m() {
        return this.f86131c;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.b n() {
        return this.f86132d;
    }

    public x5.b o() {
        return this.f86130b;
    }

    public p1 p() {
        return this.f86129a;
    }
}