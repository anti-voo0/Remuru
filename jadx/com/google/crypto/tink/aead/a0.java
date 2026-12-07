package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.i0;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a0 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f85222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85225d;

    /* JADX INFO: compiled from: AesGcmKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private i0 f85226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f85227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85228c;

        private x5.a b() {
            if (this.f85226a.f() == i0.c.f85291d) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f85226a.f() == i0.c.f85290c) {
                return com.google.crypto.tink.internal.g0.a(this.f85228c.intValue());
            }
            if (this.f85226a.f() == i0.c.f85289b) {
                return com.google.crypto.tink.internal.g0.b(this.f85228c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f85226a.f());
        }

        public a0 a() throws GeneralSecurityException {
            i0 i0Var = this.f85226a;
            if (i0Var == null || this.f85227b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (i0Var.d() != this.f85227b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f85226a.a() && this.f85228c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f85226a.a() && this.f85228c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a0(this.f85226a, this.f85227b, b(), this.f85228c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f85228c = idRequirement;
            return this;
        }

        @y5.a
        public b d(x5.c keyBytes) {
            this.f85227b = keyBytes;
            return this;
        }

        @y5.a
        public b e(i0 parameters) {
            this.f85226a = parameters;
            return this;
        }

        private b() {
            this.f85226a = null;
            this.f85227b = null;
            this.f85228c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) o10;
        return a0Var.f85222a.equals(this.f85222a) && a0Var.f85223b.b(this.f85223b) && Objects.equals(a0Var.f85225d, this.f85225d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85225d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85222a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85224c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85222a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85223b;
    }

    public i0 i() {
        return this.f85222a;
    }

    private a0(i0 parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85222a = parameters;
        this.f85223b = keyBytes;
        this.f85224c = outputPrefix;
        this.f85225d = idRequirement;
    }
}