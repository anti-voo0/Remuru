package com.google.crypto.tink.daead;

import com.google.crypto.tink.daead.h;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Objects;
import y5.t;

/* JADX INFO: compiled from: AesSivKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f85578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85581d;

    /* JADX INFO: compiled from: AesSivKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private h f85582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f85583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85584c;

        private x5.a b() {
            if (this.f85582a.d() == h.c.f85596d) {
                return g0.f85944d;
            }
            if (this.f85582a.d() == h.c.f85595c) {
                return g0.a(this.f85584c.intValue());
            }
            if (this.f85582a.d() == h.c.f85594b) {
                return g0.b(this.f85584c.intValue());
            }
            throw new IllegalStateException("Unknown AesSivParameters.Variant: " + this.f85582a.d());
        }

        public a a() throws GeneralSecurityException {
            h hVar = this.f85582a;
            if (hVar == null || this.f85583b == null) {
                throw new IllegalArgumentException("Cannot build without parameters and/or key material");
            }
            if (hVar.c() != this.f85583b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f85582a.a() && this.f85584c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f85582a.a() && this.f85584c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.f85582a, this.f85583b, b(), this.f85584c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f85584c = idRequirement;
            return this;
        }

        @y5.a
        public b d(x5.c keyBytes) {
            this.f85583b = keyBytes;
            return this;
        }

        @y5.a
        public b e(h parameters) {
            this.f85582a = parameters;
            return this;
        }

        private b() {
            this.f85582a = null;
            this.f85583b = null;
            this.f85584c = null;
        }
    }

    @t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof a)) {
            return false;
        }
        a aVar = (a) o10;
        return aVar.f85578a.equals(this.f85578a) && aVar.f85579b.b(this.f85579b) && Objects.equals(aVar.f85581d, this.f85581d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85581d;
    }

    @Override // com.google.crypto.tink.daead.m, com.google.crypto.tink.x0
    public o1 c() {
        return this.f85578a;
    }

    @Override // com.google.crypto.tink.daead.m
    public x5.a d() {
        return this.f85580c;
    }

    @Override // com.google.crypto.tink.daead.m
    /* JADX INFO: renamed from: e */
    public o c() {
        return this.f85578a;
    }

    @t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85579b;
    }

    public h i() {
        return this.f85578a;
    }

    private a(h parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85578a = parameters;
        this.f85579b = keyBytes;
        this.f85580c = outputPrefix;
        this.f85581d = idRequirement;
    }
}