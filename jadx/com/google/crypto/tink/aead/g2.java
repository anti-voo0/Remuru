package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.j2;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: XAesGcmKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class g2 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j2 f85259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85262d;

    private g2(j2 parameters, x5.c keyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85259a = parameters;
        this.f85260b = keyBytes;
        this.f85261c = outputPrefix;
        this.f85262d = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static g2 f(j2 parameters, x5.c secretBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        j2.a aVarD = parameters.d();
        j2.a aVar = j2.a.f85414c;
        if (aVarD != aVar && idRequirement == null) {
            throw new GeneralSecurityException("For given Variant " + parameters.d() + " the value of idRequirement must be non-null");
        }
        if (parameters.d() == aVar && idRequirement != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.d() == 32) {
            return new g2(parameters, secretBytes, i(parameters, idRequirement), idRequirement);
        }
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + secretBytes.d());
    }

    private static x5.a i(j2 parameters, @tb.h Integer idRequirement) {
        if (parameters.d() == j2.a.f85414c) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (parameters.d() == j2.a.f85413b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + parameters.d());
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) o10;
        return g2Var.f85259a.equals(this.f85259a) && g2Var.f85260b.b(this.f85260b) && Objects.equals(g2Var.f85262d, this.f85262d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85262d;
    }

    @Override // com.google.crypto.tink.aead.g, com.google.crypto.tink.x0
    public com.google.crypto.tink.o1 c() {
        return this.f85259a;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85261c;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: e */
    public i c() {
        return this.f85259a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c g() {
        return this.f85260b;
    }

    public j2 j() {
        return this.f85259a;
    }
}