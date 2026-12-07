package com.google.crypto.tink.mac;

import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f86363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f86365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f86366d;

    /* JADX INFO: compiled from: AesCmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private h f86367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f86368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f86369c;

        private x5.a b() {
            if (this.f86367a.f() == h.c.f86397e) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f86367a.f() == h.c.f86396d || this.f86367a.f() == h.c.f86395c) {
                return com.google.crypto.tink.internal.g0.a(this.f86369c.intValue());
            }
            if (this.f86367a.f() == h.c.f86394b) {
                return com.google.crypto.tink.internal.g0.b(this.f86369c.intValue());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f86367a.f());
        }

        public a a() throws GeneralSecurityException {
            h hVar = this.f86367a;
            if (hVar == null || this.f86368b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (hVar.d() != this.f86368b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f86367a.a() && this.f86369c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f86367a.a() && this.f86369c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.f86367a, this.f86368b, b(), this.f86369c);
        }

        @y5.a
        public b c(x5.c aesKeyBytes) throws GeneralSecurityException {
            this.f86368b = aesKeyBytes;
            return this;
        }

        @y5.a
        public b d(@tb.h Integer idRequirement) {
            this.f86369c = idRequirement;
            return this;
        }

        @y5.a
        public b e(h parameters) {
            this.f86367a = parameters;
            return this;
        }

        private b() {
            this.f86367a = null;
            this.f86368b = null;
            this.f86369c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof a)) {
            return false;
        }
        a aVar = (a) o10;
        return aVar.f86363a.equals(this.f86363a) && aVar.f86364b.b(this.f86364b) && Objects.equals(aVar.f86366d, this.f86366d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86366d;
    }

    @Override // com.google.crypto.tink.mac.a0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86363a;
    }

    @Override // com.google.crypto.tink.mac.a0
    public x5.a d() {
        return this.f86365c;
    }

    @Override // com.google.crypto.tink.mac.a0
    public c0 e() {
        return this.f86363a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f86364b;
    }

    public h i() {
        return this.f86363a;
    }

    private a(h parameters, x5.c aesKeyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f86363a = parameters;
        this.f86364b = aesKeyBytes;
        this.f86365c = outputPrefix;
        this.f86366d = idRequirement;
    }
}