package com.google.crypto.tink.mac;

import com.google.crypto.tink.mac.u;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class m extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f86452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f86454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f86455d;

    /* JADX INFO: compiled from: HmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private u f86456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f86457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f86458c;

        private x5.a b() {
            if (this.f86456a.g() == u.d.f86482e) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f86456a.g() == u.d.f86481d || this.f86456a.g() == u.d.f86480c) {
                return com.google.crypto.tink.internal.g0.a(this.f86458c.intValue());
            }
            if (this.f86456a.g() == u.d.f86479b) {
                return com.google.crypto.tink.internal.g0.b(this.f86458c.intValue());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f86456a.g());
        }

        public m a() throws GeneralSecurityException {
            u uVar = this.f86456a;
            if (uVar == null || this.f86457b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (uVar.e() != this.f86457b.d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f86456a.a() && this.f86458c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f86456a.a() && this.f86458c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new m(this.f86456a, this.f86457b, b(), this.f86458c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f86458c = idRequirement;
            return this;
        }

        @y5.a
        public b d(x5.c keyBytes) {
            this.f86457b = keyBytes;
            return this;
        }

        @y5.a
        public b e(u parameters) {
            this.f86456a = parameters;
            return this;
        }

        private b() {
            this.f86456a = null;
            this.f86457b = null;
            this.f86458c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof m)) {
            return false;
        }
        m mVar = (m) o10;
        return mVar.f86452a.equals(this.f86452a) && mVar.f86453b.b(this.f86453b) && Objects.equals(mVar.f86455d, this.f86455d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86455d;
    }

    @Override // com.google.crypto.tink.mac.a0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86452a;
    }

    @Override // com.google.crypto.tink.mac.a0
    public x5.a d() {
        return this.f86454c;
    }

    @Override // com.google.crypto.tink.mac.a0
    public c0 e() {
        return this.f86452a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f86453b;
    }

    public u i() {
        return this.f86452a;
    }

    private m(u parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f86452a = parameters;
        this.f86453b = keyBytes;
        this.f86454c = outputPrefix;
        this.f86455d = idRequirement;
    }
}