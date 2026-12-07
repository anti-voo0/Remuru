package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.r0;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmSivKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j0 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f85404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85407d;

    /* JADX INFO: compiled from: AesGcmSivKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private r0 f85408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f85409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85410c;

        private x5.a b() {
            if (this.f85408a.d() == r0.c.f85508d) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f85408a.d() == r0.c.f85507c) {
                return com.google.crypto.tink.internal.g0.a(this.f85410c.intValue());
            }
            if (this.f85408a.d() == r0.c.f85506b) {
                return com.google.crypto.tink.internal.g0.b(this.f85410c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f85408a.d());
        }

        public j0 a() throws GeneralSecurityException {
            r0 r0Var = this.f85408a;
            if (r0Var == null || this.f85409b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (r0Var.c() != this.f85409b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f85408a.a() && this.f85410c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f85408a.a() && this.f85410c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new j0(this.f85408a, this.f85409b, b(), this.f85410c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f85410c = idRequirement;
            return this;
        }

        @y5.a
        public b d(x5.c keyBytes) {
            this.f85409b = keyBytes;
            return this;
        }

        @y5.a
        public b e(r0 parameters) {
            this.f85408a = parameters;
            return this;
        }

        private b() {
            this.f85408a = null;
            this.f85409b = null;
            this.f85410c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) o10;
        return j0Var.f85404a.equals(this.f85404a) && j0Var.f85405b.b(this.f85405b) && Objects.equals(j0Var.f85407d, this.f85407d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85407d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85404a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85406c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85404a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85405b;
    }

    public r0 i() {
        return this.f85404a;
    }

    private j0(r0 parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85404a = parameters;
        this.f85405b = keyBytes;
        this.f85406c = outputPrefix;
        this.f85407d = idRequirement;
    }
}