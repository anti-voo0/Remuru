package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.r0;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f86061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f86062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional<Integer> f86063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional<String> f86064d;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<r0> f86065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<BigInteger> f86066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<Integer> f86067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<String> f86068d;

        private Optional<String> b() throws GeneralSecurityException {
            if (this.f86065a.get().e().equals(r0.d.f86240b)) {
                if (this.f86068d.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(com.google.crypto.tink.subtle.g.k(ByteBuffer.allocate(4).putInt(this.f86067c.get().intValue()).array()));
            }
            if (this.f86065a.get().e().equals(r0.d.f86242d)) {
                if (this.f86068d.isPresent()) {
                    return this.f86068d;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!this.f86065a.get().e().equals(r0.d.f86241c)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.f86068d.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public a1 a() throws GeneralSecurityException {
            if (!this.f86065a.isPresent()) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (!this.f86066b.isPresent()) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = this.f86066b.get().bitLength();
            int iF = this.f86065a.get().f();
            if (iBitLength != iF) {
                throw new GeneralSecurityException(androidx.compose.foundation.text.input.j.a("Got modulus size ", iBitLength, ", but parameters requires modulus size ", iF));
            }
            if (this.f86065a.get().a() && !this.f86067c.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (this.f86065a.get().a() || !this.f86067c.isPresent()) {
                return new a1(this.f86065a.get(), this.f86066b.get(), this.f86067c, b());
            }
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }

        @y5.a
        public b c(String customKid) {
            this.f86068d = Optional.of(customKid);
            return this;
        }

        @y5.a
        public b d(Integer idRequirement) {
            this.f86067c = Optional.of(idRequirement);
            return this;
        }

        @y5.a
        public b e(BigInteger modulus) {
            this.f86066b = Optional.of(modulus);
            return this;
        }

        @y5.a
        public b f(r0 parameters) {
            this.f86065a = Optional.of(parameters);
            return this;
        }

        private b() {
            this.f86065a = Optional.empty();
            this.f86066b = Optional.empty();
            this.f86067c = Optional.empty();
            this.f86068d = Optional.empty();
        }
    }

    private a1(r0 parameters, BigInteger modulus, Optional<Integer> idRequirement, Optional<String> kid) {
        this.f86061a = parameters;
        this.f86062b = modulus;
        this.f86063c = idRequirement;
        this.f86064d = kid;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) o10;
        return a1Var.f86061a.equals(this.f86061a) && a1Var.f86062b.equals(this.f86062b) && a1Var.f86064d.equals(this.f86064d) && a1Var.f86063c.equals(this.f86063c);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86063c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.y1, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f86061a;
    }

    @Override // com.google.crypto.tink.jwt.y1
    public Optional<String> d() {
        return this.f86064d;
    }

    @Override // com.google.crypto.tink.jwt.y1
    /* JADX INFO: renamed from: e */
    public w1 c() {
        return this.f86061a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public BigInteger g() {
        return this.f86062b;
    }

    public r0 i() {
        return this.f86061a;
    }
}