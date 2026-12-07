package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.r2;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: XChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k2 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2 f85424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85427d;

    private k2(r2 parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85424a = parameters;
        this.f85425b = keyBytes;
        this.f85426c = outputPrefix;
        this.f85427d = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static k2 f(r2.a variant, x5.c secretBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        r2.a aVar = r2.a.f85513d;
        if (variant != aVar && idRequirement == null) {
            throw new GeneralSecurityException("For given Variant " + variant + " the value of idRequirement must be non-null");
        }
        if (variant == aVar && idRequirement != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.d() == 32) {
            r2 r2VarC = r2.c(variant);
            return new k2(r2VarC, secretBytes, j(r2VarC, idRequirement), idRequirement);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.d());
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static k2 g(x5.c secretBytes) throws GeneralSecurityException {
        return f(r2.a.f85513d, secretBytes, null);
    }

    private static x5.a j(r2 parameters, @tb.h Integer idRequirement) {
        if (parameters.d() == r2.a.f85513d) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (parameters.d() == r2.a.f85512c) {
            return com.google.crypto.tink.internal.g0.a(idRequirement.intValue());
        }
        if (parameters.d() == r2.a.f85511b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + parameters.d());
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) o10;
        return k2Var.f85424a.equals(this.f85424a) && k2Var.f85425b.b(this.f85425b) && Objects.equals(k2Var.f85427d, this.f85427d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85427d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85424a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85426c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85424a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c i() {
        return this.f85425b;
    }

    public r2 k() {
        return this.f85424a;
    }
}