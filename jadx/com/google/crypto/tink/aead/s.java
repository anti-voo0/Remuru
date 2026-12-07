package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.z;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesEaxKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class s extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f85515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85518d;

    /* JADX INFO: compiled from: AesEaxKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private z f85519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f85520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85521c;

        private x5.a b() {
            if (this.f85519a.f() == z.c.f85566d) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f85519a.f() == z.c.f85565c) {
                return com.google.crypto.tink.internal.g0.a(this.f85521c.intValue());
            }
            if (this.f85519a.f() == z.c.f85564b) {
                return com.google.crypto.tink.internal.g0.b(this.f85521c.intValue());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f85519a.f());
        }

        public s a() throws GeneralSecurityException {
            z zVar = this.f85519a;
            if (zVar == null || this.f85520b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (zVar.d() != this.f85520b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f85519a.a() && this.f85521c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f85519a.a() && this.f85521c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new s(this.f85519a, this.f85520b, b(), this.f85521c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f85521c = idRequirement;
            return this;
        }

        @y5.a
        public b d(x5.c keyBytes) {
            this.f85520b = keyBytes;
            return this;
        }

        @y5.a
        public b e(z parameters) {
            this.f85519a = parameters;
            return this;
        }

        private b() {
            this.f85519a = null;
            this.f85520b = null;
            this.f85521c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof s)) {
            return false;
        }
        s sVar = (s) o10;
        return sVar.f85515a.equals(this.f85515a) && sVar.f85516b.b(this.f85516b) && Objects.equals(sVar.f85518d, this.f85518d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85518d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85515a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85517c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85515a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85516b;
    }

    public z i() {
        return this.f85515a;
    }

    private s(z parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85515a = parameters;
        this.f85516b = keyBytes;
        this.f85517c = outputPrefix;
        this.f85518d = idRequirement;
    }
}