package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.c;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Optional;

/* JADX INFO: compiled from: JwtEcdsaPublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class l extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f86173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ECPoint f86174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional<String> f86175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional<Integer> f86176d;

    /* JADX INFO: compiled from: JwtEcdsaPublicKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<c> f86177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<ECPoint> f86178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<Integer> f86179c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<String> f86180d;

        private Optional<String> b() throws GeneralSecurityException {
            if (this.f86177a.get().e().equals(c.d.f86085b)) {
                if (this.f86180d.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(com.google.crypto.tink.subtle.g.k(ByteBuffer.allocate(4).putInt(this.f86179c.get().intValue()).array()));
            }
            if (this.f86177a.get().e().equals(c.d.f86087d)) {
                if (this.f86180d.isPresent()) {
                    return this.f86180d;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!this.f86177a.get().e().equals(c.d.f86086c)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.f86180d.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public l a() throws GeneralSecurityException {
            if (!this.f86177a.isPresent()) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (!this.f86178b.isPresent()) {
                throw new GeneralSecurityException("Cannot build without public point");
            }
            com.google.crypto.tink.internal.g.b(this.f86178b.get(), this.f86177a.get().d().a().getCurve());
            if (this.f86177a.get().a() && !this.f86179c.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (this.f86177a.get().a() || !this.f86179c.isPresent()) {
                return new l(this.f86177a.get(), this.f86178b.get(), b(), this.f86179c);
            }
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }

        @y5.a
        public b c(String customKid) {
            this.f86180d = Optional.of(customKid);
            return this;
        }

        @y5.a
        public b d(Integer idRequirement) {
            this.f86179c = Optional.of(idRequirement);
            return this;
        }

        @y5.a
        public b e(c parameters) {
            this.f86177a = Optional.of(parameters);
            return this;
        }

        @y5.a
        public b f(ECPoint publicPoint) {
            this.f86178b = Optional.of(publicPoint);
            return this;
        }

        private b() {
            this.f86177a = Optional.empty();
            this.f86178b = Optional.empty();
            this.f86179c = Optional.empty();
            this.f86180d = Optional.empty();
        }
    }

    private l(c parameters, ECPoint publicPoint, Optional<String> kid, Optional<Integer> idRequirement) {
        this.f86173a = parameters;
        this.f86174b = publicPoint;
        this.f86175c = kid;
        this.f86176d = idRequirement;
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
        return lVar.f86173a.equals(this.f86173a) && lVar.f86174b.equals(this.f86174b) && lVar.f86175c.equals(this.f86175c);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86176d.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.y1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f86173a;
    }

    @Override // com.google.crypto.tink.jwt.y1
    public Optional<String> d() {
        return this.f86175c;
    }

    @Override // com.google.crypto.tink.jwt.y1
    /* JADX INFO: renamed from: e */
    public w1 c() {
        return this.f86173a;
    }

    public c g() {
        return this.f86173a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public ECPoint i() {
        return this.f86174b;
    }
}