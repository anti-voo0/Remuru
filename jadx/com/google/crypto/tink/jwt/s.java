package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.z;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtHmacKey.java */
/* JADX INFO: loaded from: classes5.dex */
public class s extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f86244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional<Integer> f86246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional<String> f86247d;

    /* JADX INFO: compiled from: JwtHmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<z> f86248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional<x5.c> f86249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<Integer> f86250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional<String> f86251d;

        private Optional<String> b() throws GeneralSecurityException {
            if (this.f86248a.get().f().equals(z.d.f86302b)) {
                byte[] bArrArray = ByteBuffer.allocate(4).putInt(this.f86250c.get().intValue()).array();
                if (this.f86251d.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(com.google.crypto.tink.subtle.g.k(bArrArray));
            }
            if (this.f86248a.get().f().equals(z.d.f86304d)) {
                if (this.f86251d.isPresent()) {
                    return this.f86251d;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!this.f86248a.get().f().equals(z.d.f86303c)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.f86251d.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public s a() throws GeneralSecurityException {
            if (!this.f86248a.isPresent()) {
                throw new GeneralSecurityException("Parameters are required");
            }
            if (!this.f86249b.isPresent()) {
                throw new GeneralSecurityException("KeyBytes are required");
            }
            if (this.f86248a.get().e() != this.f86249b.get().d()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f86248a.get().a() && !this.f86250c.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (this.f86248a.get().a() || !this.f86250c.isPresent()) {
                return new s(this.f86248a.get(), this.f86249b.get(), this.f86250c, b());
            }
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }

        @y5.a
        public b c(String customKid) {
            this.f86251d = Optional.of(customKid);
            return this;
        }

        @y5.a
        public b d(int idRequirement) {
            this.f86250c = Optional.of(Integer.valueOf(idRequirement));
            return this;
        }

        @y5.a
        public b e(x5.c keyBytes) {
            this.f86249b = Optional.of(keyBytes);
            return this;
        }

        @y5.a
        public b f(z parameters) {
            this.f86248a = Optional.of(parameters);
            return this;
        }

        private b() {
            this.f86248a = Optional.empty();
            this.f86249b = Optional.empty();
            this.f86250c = Optional.empty();
            this.f86251d = Optional.empty();
        }
    }

    private s(z parameters, x5.c key, Optional<Integer> idRequirement, Optional<String> kid) {
        this.f86244a = parameters;
        this.f86245b = key;
        this.f86246c = idRequirement;
        this.f86247d = kid;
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
        return sVar.f86244a.equals(this.f86244a) && sVar.f86245b.b(this.f86245b) && sVar.f86247d.equals(this.f86247d) && sVar.f86246c.equals(this.f86246c);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86246c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.h0
    public Optional<String> d() {
        return this.f86247d;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f86245b;
    }

    @Override // com.google.crypto.tink.jwt.h0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public z e() {
        return this.f86244a;
    }
}