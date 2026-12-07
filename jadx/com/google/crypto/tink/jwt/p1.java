package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.g1;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPssPublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f86204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f86205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional<Integer> f86206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional<String> f86207d;

    /* JADX INFO: compiled from: JwtRsaSsaPssPublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<g1> f86208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<BigInteger> f86209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<Integer> f86210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<String> f86211d;

        private Optional<String> b() throws GeneralSecurityException {
            if (this.f86208a.get().e().equals(g1.d.f86125b)) {
                if (this.f86211d.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(com.google.crypto.tink.subtle.g.k(ByteBuffer.allocate(4).putInt(this.f86210c.get().intValue()).array()));
            }
            if (this.f86208a.get().e().equals(g1.d.f86127d)) {
                if (this.f86211d.isPresent()) {
                    return this.f86211d;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!this.f86208a.get().e().equals(g1.d.f86126c)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.f86211d.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public p1 a() throws GeneralSecurityException {
            if (!this.f86208a.isPresent()) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (!this.f86209b.isPresent()) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = this.f86209b.get().bitLength();
            int iF = this.f86208a.get().f();
            if (iBitLength != iF) {
                throw new GeneralSecurityException(androidx.compose.foundation.text.input.j.a("Got modulus size ", iBitLength, ", but parameters requires modulus size ", iF));
            }
            if (this.f86208a.get().a() && !this.f86210c.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (this.f86208a.get().a() || !this.f86210c.isPresent()) {
                return new p1(this.f86208a.get(), this.f86209b.get(), this.f86210c, b());
            }
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }

        @y5.a
        public b c(String customKid) {
            this.f86211d = Optional.of(customKid);
            return this;
        }

        @y5.a
        public b d(Integer idRequirement) {
            this.f86210c = Optional.of(idRequirement);
            return this;
        }

        @y5.a
        public b e(BigInteger modulus) {
            this.f86209b = Optional.of(modulus);
            return this;
        }

        @y5.a
        public b f(g1 parameters) {
            this.f86208a = Optional.of(parameters);
            return this;
        }

        private b() {
            this.f86208a = Optional.empty();
            this.f86209b = Optional.empty();
            this.f86210c = Optional.empty();
            this.f86211d = Optional.empty();
        }
    }

    private p1(g1 parameters, BigInteger modulus, Optional<Integer> idRequirement, Optional<String> kid) {
        this.f86204a = parameters;
        this.f86205b = modulus;
        this.f86206c = idRequirement;
        this.f86207d = kid;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) o10;
        return p1Var.f86204a.equals(this.f86204a) && p1Var.f86205b.equals(this.f86205b) && p1Var.f86207d.equals(this.f86207d) && p1Var.f86206c.equals(this.f86206c);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86206c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.y1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f86204a;
    }

    @Override // com.google.crypto.tink.jwt.y1
    public Optional<String> d() {
        return this.f86207d;
    }

    @Override // com.google.crypto.tink.jwt.y1
    /* JADX INFO: renamed from: e */
    public w1 c() {
        return this.f86204a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public BigInteger g() {
        return this.f86205b;
    }

    public g1 i() {
        return this.f86204a;
    }
}