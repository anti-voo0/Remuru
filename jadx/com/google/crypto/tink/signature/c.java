package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.a;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Objects;

/* JADX INFO: compiled from: EcdsaPublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class c extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.signature.a f87324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ECPoint f87325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f87326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f87327d;

    /* JADX INFO: compiled from: EcdsaPublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private com.google.crypto.tink.signature.a f87328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private ECPoint f87329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f87330c;

        private x5.a b() {
            if (this.f87328a.f() == a.f.f87311e) {
                return com.google.crypto.tink.internal.g0.f85944d;
            }
            if (this.f87328a.f() == a.f.f87310d || this.f87328a.f() == a.f.f87309c) {
                return com.google.crypto.tink.internal.g0.a(this.f87330c.intValue());
            }
            if (this.f87328a.f() == a.f.f87308b) {
                return com.google.crypto.tink.internal.g0.b(this.f87330c.intValue());
            }
            throw new IllegalStateException("Unknown EcdsaParameters.Variant: " + this.f87328a.f());
        }

        public c a() throws GeneralSecurityException {
            com.google.crypto.tink.signature.a aVar = this.f87328a;
            if (aVar == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            ECPoint eCPoint = this.f87329b;
            if (eCPoint == null) {
                throw new GeneralSecurityException("Cannot build without public point");
            }
            com.google.crypto.tink.internal.g.b(eCPoint, aVar.c().b().getCurve());
            if (this.f87328a.a() && this.f87330c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f87328a.a() && this.f87330c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new c(this.f87328a, this.f87329b, b(), this.f87330c);
        }

        @y5.a
        public b c(@tb.h Integer idRequirement) {
            this.f87330c = idRequirement;
            return this;
        }

        @y5.a
        public b d(com.google.crypto.tink.signature.a parameters) {
            this.f87328a = parameters;
            return this;
        }

        @y5.a
        public b e(ECPoint publicPoint) {
            this.f87329b = publicPoint;
            return this;
        }

        private b() {
            this.f87328a = null;
            this.f87329b = null;
            this.f87330c = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b f() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof c)) {
            return false;
        }
        c cVar = (c) o10;
        return cVar.f87324a.equals(this.f87324a) && cVar.f87325b.equals(this.f87325b) && Objects.equals(cVar.f87327d, this.f87327d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f87327d;
    }

    @Override // com.google.crypto.tink.signature.o1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87324a;
    }

    @Override // com.google.crypto.tink.signature.o1
    public x5.a d() {
        return this.f87326c;
    }

    @Override // com.google.crypto.tink.signature.o1
    public l1 e() {
        return this.f87324a;
    }

    public com.google.crypto.tink.signature.a g() {
        return this.f87324a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public ECPoint i() {
        return this.f87325b;
    }

    private c(com.google.crypto.tink.signature.a parameters, ECPoint publicPoint, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f87324a = parameters;
        this.f87325b = publicPoint;
        this.f87326c = outputPrefix;
        this.f87327d = idRequirement;
    }
}