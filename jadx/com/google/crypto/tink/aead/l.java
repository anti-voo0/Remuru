package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.r;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCtrHmacAeadKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f85428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.c f85430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.a f85431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.h
    private final Integer f85432e;

    /* JADX INFO: compiled from: AesCtrHmacAeadKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private r f85433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f85434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private x5.c f85435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private Integer f85436d;

        private x5.a b() {
            if (this.f85433a.i() == r.d.f85500d) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f85433a.i() == r.d.f85499c) {
                return com.google.crypto.tink.internal.g0.a(this.f85436d.intValue());
            }
            if (this.f85433a.i() == r.d.f85498b) {
                return com.google.crypto.tink.internal.g0.b(this.f85436d.intValue());
            }
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + this.f85433a.i());
        }

        public l a() throws GeneralSecurityException {
            r rVar = this.f85433a;
            if (rVar == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (this.f85434b == null || this.f85435c == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (rVar.c() != this.f85434b.d()) {
                throw new GeneralSecurityException("AES key size mismatch");
            }
            if (this.f85433a.f() != this.f85435c.d()) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            }
            if (this.f85433a.a() && this.f85436d == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f85433a.a() && this.f85436d != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new l(this.f85433a, this.f85434b, this.f85435c, b(), this.f85436d);
        }

        @y5.a
        public b c(x5.c aesKeyBytes) {
            this.f85434b = aesKeyBytes;
            return this;
        }

        @y5.a
        public b d(x5.c hmacKeyBytes) {
            this.f85435c = hmacKeyBytes;
            return this;
        }

        @y5.a
        public b e(@tb.h Integer idRequirement) {
            this.f85436d = idRequirement;
            return this;
        }

        @y5.a
        public b f(r parameters) {
            this.f85433a = parameters;
            return this;
        }

        private b() {
            this.f85433a = null;
            this.f85434b = null;
            this.f85435c = null;
            this.f85436d = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof l)) {
            return false;
        }
        l lVar = (l) o10;
        return lVar.f85428a.equals(this.f85428a) && lVar.f85429b.b(this.f85429b) && lVar.f85430c.b(this.f85430c) && Objects.equals(lVar.f85432e, this.f85432e);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85432e;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85428a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85431d;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85428a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85429b;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c i() {
        return this.f85430c;
    }

    public r j() {
        return this.f85428a;
    }

    private l(r parameters, x5.c aesKeyBytes, x5.c hmacKeyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85428a = parameters;
        this.f85429b = aesKeyBytes;
        this.f85430c = hmacKeyBytes;
        this.f85431d = outputPrefix;
        this.f85432e = idRequirement;
    }
}