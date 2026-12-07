package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.i;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: Ed25519PublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class p extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f87559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f87560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f87561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f87562d;

    private p(i parameters, x5.a publicKeyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f87559a = parameters;
        this.f87560b = publicKeyBytes;
        this.f87561c = outputPrefix;
        this.f87562d = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static p f(i.a variant, x5.a publicKeyBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        i iVarC = i.c(variant);
        i.a aVar = i.a.f87361e;
        if (!variant.equals(aVar) && idRequirement == null) {
            throw new GeneralSecurityException("For given Variant " + variant + " the value of idRequirement must be non-null");
        }
        if (variant.equals(aVar) && idRequirement != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (publicKeyBytes.c() == 32) {
            return new p(iVarC, publicKeyBytes, i(iVarC, idRequirement), idRequirement);
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + publicKeyBytes.c());
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static p g(x5.a publicKeyBytes) throws GeneralSecurityException {
        return f(i.a.f87361e, publicKeyBytes, null);
    }

    private static x5.a i(i parameters, @tb.h Integer idRequirement) {
        if (parameters.d() == i.a.f87361e) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (parameters.d() == i.a.f87359c || parameters.d() == i.a.f87360d) {
            return com.google.crypto.tink.internal.g0.a(idRequirement.intValue());
        }
        if (parameters.d() == i.a.f87358b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + parameters.d());
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof p)) {
            return false;
        }
        p pVar = (p) o10;
        return pVar.f87559a.equals(this.f87559a) && pVar.f87560b.equals(this.f87560b) && Objects.equals(pVar.f87562d, this.f87562d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f87562d;
    }

    @Override // com.google.crypto.tink.signature.o1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87559a;
    }

    @Override // com.google.crypto.tink.signature.o1
    public x5.a d() {
        return this.f87561c;
    }

    @Override // com.google.crypto.tink.signature.o1
    public l1 e() {
        return this.f87559a;
    }

    public i j() {
        return this.f87559a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.a k() {
        return this.f87560b;
    }
}