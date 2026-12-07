package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.y0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: RsaSsaPssPublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f87313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f87314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f87315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f87316d;

    /* JADX INFO: compiled from: RsaSsaPssPublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private y0 f87317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private BigInteger f87318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f87319c;

        private x5.a b() {
            if (this.f87317a.h() == y0.d.f87614e) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f87317a.h() == y0.d.f87613d || this.f87317a.h() == y0.d.f87612c) {
                return com.google.crypto.tink.internal.g0.a(this.f87319c.intValue());
            }
            if (this.f87317a.h() == y0.d.f87611b) {
                return com.google.crypto.tink.internal.g0.b(this.f87319c.intValue());
            }
            throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: " + this.f87317a.h());
        }

        public a1 a() throws GeneralSecurityException {
            if (this.f87317a == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            BigInteger bigInteger = this.f87318b;
            if (bigInteger == null) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = bigInteger.bitLength();
            int iD = this.f87317a.d();
            if (iBitLength != iD) {
                throw new GeneralSecurityException(androidx.compose.foundation.text.input.j.a("Got modulus size ", iBitLength, ", but parameters requires modulus size ", iD));
            }
            if (this.f87317a.a() && this.f87319c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f87317a.a() && this.f87319c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a1(this.f87317a, this.f87318b, b(), this.f87319c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f87319c = idRequirement;
            return this;
        }

        @y5.a
        public b d(BigInteger modulus) {
            this.f87318b = modulus;
            return this;
        }

        @y5.a
        public b e(y0 parameters) {
            this.f87317a = parameters;
            return this;
        }

        private b() {
            this.f87317a = null;
            this.f87318b = null;
            this.f87319c = null;
        }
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
        return a1Var.f87313a.equals(this.f87313a) && a1Var.f87314b.equals(this.f87314b) && Objects.equals(a1Var.f87316d, this.f87316d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f87316d;
    }

    @Override // com.google.crypto.tink.signature.o1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87313a;
    }

    @Override // com.google.crypto.tink.signature.o1
    public x5.a d() {
        return this.f87315c;
    }

    @Override // com.google.crypto.tink.signature.o1
    public l1 e() {
        return this.f87313a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public BigInteger g() {
        return this.f87314b;
    }

    public y0 i() {
        return this.f87313a;
    }

    private a1(y0 parameters, BigInteger modulus, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f87313a = parameters;
        this.f87314b = modulus;
        this.f87315c = outputPrefix;
        this.f87316d = idRequirement;
    }
}