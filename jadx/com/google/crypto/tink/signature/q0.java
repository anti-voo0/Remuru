package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.o0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: RsaSsaPkcs1PublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f87578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f87579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f87580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f87581d;

    /* JADX INFO: compiled from: RsaSsaPkcs1PublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private o0 f87582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private BigInteger f87583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f87584c;

        private x5.a b() {
            if (this.f87582a.f() == o0.d.f87557e) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f87582a.f() == o0.d.f87556d || this.f87582a.f() == o0.d.f87555c) {
                return com.google.crypto.tink.internal.g0.a(this.f87584c.intValue());
            }
            if (this.f87582a.f() == o0.d.f87554b) {
                return com.google.crypto.tink.internal.g0.b(this.f87584c.intValue());
            }
            throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: " + this.f87582a.f());
        }

        public q0 a() throws GeneralSecurityException {
            if (this.f87582a == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            BigInteger bigInteger = this.f87583b;
            if (bigInteger == null) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = bigInteger.bitLength();
            int iD = this.f87582a.d();
            if (iBitLength != iD) {
                throw new GeneralSecurityException(androidx.compose.foundation.text.input.j.a("Got modulus size ", iBitLength, ", but parameters requires modulus size ", iD));
            }
            if (this.f87582a.a() && this.f87584c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f87582a.a() && this.f87584c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new q0(this.f87582a, this.f87583b, b(), this.f87584c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f87584c = idRequirement;
            return this;
        }

        @y5.a
        public b d(BigInteger modulus) {
            this.f87583b = modulus;
            return this;
        }

        @y5.a
        public b e(o0 parameters) {
            this.f87582a = parameters;
            return this;
        }

        private b() {
            this.f87582a = null;
            this.f87583b = null;
            this.f87584c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) o10;
        return q0Var.f87578a.equals(this.f87578a) && q0Var.f87579b.equals(this.f87579b) && Objects.equals(q0Var.f87581d, this.f87581d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f87581d;
    }

    @Override // com.google.crypto.tink.signature.o1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87578a;
    }

    @Override // com.google.crypto.tink.signature.o1
    public x5.a d() {
        return this.f87580c;
    }

    @Override // com.google.crypto.tink.signature.o1
    public l1 e() {
        return this.f87578a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public BigInteger g() {
        return this.f87579b;
    }

    public o0 i() {
        return this.f87578a;
    }

    private q0(o0 parameters, BigInteger modulus, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f87578a = parameters;
        this.f87579b = modulus;
        this.f87580c = outputPrefix;
        this.f87581d = idRequirement;
    }
}