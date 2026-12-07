package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.y0;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: ChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class s0 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f85522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85525d;

    private s0(y0 parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85522a = parameters;
        this.f85523b = keyBytes;
        this.f85524c = outputPrefix;
        this.f85525d = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static s0 f(y0.a variant, x5.c secretBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        y0.a aVar = y0.a.f85554d;
        if (variant != aVar && idRequirement == null) {
            throw new GeneralSecurityException("For given Variant " + variant + " the value of idRequirement must be non-null");
        }
        if (variant == aVar && idRequirement != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.d() == 32) {
            y0 y0VarC = y0.c(variant);
            return new s0(y0VarC, secretBytes, j(y0VarC, idRequirement), idRequirement);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.d());
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static s0 g(x5.c secretBytes) throws GeneralSecurityException {
        return f(y0.a.f85554d, secretBytes, null);
    }

    private static x5.a j(y0 parameters, @tb.h Integer idRequirement) {
        if (parameters.d() == y0.a.f85554d) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (parameters.d() == y0.a.f85553c) {
            return com.google.crypto.tink.internal.g0.a(idRequirement.intValue());
        }
        if (parameters.d() == y0.a.f85552b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + parameters.d());
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) o10;
        return s0Var.f85522a.equals(this.f85522a) && s0Var.f85523b.b(this.f85523b) && Objects.equals(s0Var.f85525d, this.f85525d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85525d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85522a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85524c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85522a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c i() {
        return this.f85523b;
    }

    public y0 k() {
        return this.f85522a;
    }
}