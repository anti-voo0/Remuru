package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Objects;

/* JADX INFO: compiled from: EciesPublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f85792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.h
    private final ECPoint f85793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final x5.a f85794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.a f85795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.h
    private final Integer f85796e;

    private k(i parameters, @tb.h ECPoint nistPublicPoint, @tb.h x5.a x25519PublicPointBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85792a = parameters;
        this.f85793b = nistPublicPoint;
        this.f85794c = x25519PublicPointBytes;
        this.f85795d = outputPrefix;
        this.f85796e = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static k f(i parameters, x5.a publicPointBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (!parameters.e().equals(i.c.f85685e)) {
            throw new GeneralSecurityException("createForCurveX25519 may only be called with parameters for curve X25519");
        }
        n(parameters.j(), idRequirement);
        if (publicPointBytes.c() == 32) {
            return new k(parameters, null, publicPointBytes, i(parameters.j(), idRequirement), idRequirement);
        }
        throw new GeneralSecurityException("Encoded public point byte length for X25519 curve must be 32");
    }

    public static k g(i parameters, ECPoint publicPoint, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (parameters.e().equals(i.c.f85685e)) {
            throw new GeneralSecurityException("createForNistCurve may only be called with parameters for NIST curve");
        }
        n(parameters.j(), idRequirement);
        com.google.crypto.tink.internal.g.b(publicPoint, k(parameters.e()));
        return new k(parameters, publicPoint, null, i(parameters.j(), idRequirement), idRequirement);
    }

    private static x5.a i(i.f variant, @tb.h Integer idRequirement) {
        if (variant == i.f.f85699d) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (idRequirement == null) {
            throw new IllegalStateException("idRequirement must be non-null for EciesParameters.Variant: " + variant);
        }
        if (variant == i.f.f85698c) {
            return com.google.crypto.tink.internal.g0.a(idRequirement.intValue());
        }
        if (variant == i.f.f85697b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown EciesParameters.Variant: " + variant);
    }

    private static EllipticCurve k(i.c curveType) {
        if (curveType == i.c.f85682b) {
            return com.google.crypto.tink.internal.g.f85930a.getCurve();
        }
        if (curveType == i.c.f85683c) {
            return com.google.crypto.tink.internal.g.f85931b.getCurve();
        }
        if (curveType == i.c.f85684d) {
            return com.google.crypto.tink.internal.g.f85932c.getCurve();
        }
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + curveType);
    }

    private static void n(i.f variant, @tb.h Integer idRequirement) throws GeneralSecurityException {
        i.f fVar = i.f.f85699d;
        if (variant.equals(fVar) || idRequirement != null) {
            if (variant.equals(fVar) && idRequirement != null) {
                throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
            }
        } else {
            throw new GeneralSecurityException("'idRequirement' must be non-null for " + variant + " variant.");
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof k)) {
            return false;
        }
        k kVar = (k) o10;
        return this.f85792a.equals(kVar.f85792a) && Objects.equals(this.f85794c, kVar.f85794c) && Objects.equals(this.f85793b, kVar.f85793b) && Objects.equals(this.f85796e, kVar.f85796e);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85796e;
    }

    @Override // com.google.crypto.tink.hybrid.i0, com.google.crypto.tink.x0
    public o1 c() {
        return this.f85792a;
    }

    @Override // com.google.crypto.tink.hybrid.i0
    public x5.a d() {
        return this.f85795d;
    }

    @Override // com.google.crypto.tink.hybrid.i0
    /* JADX INFO: renamed from: e */
    public g0 c() {
        return this.f85792a;
    }

    @tb.h
    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public ECPoint j() {
        return this.f85793b;
    }

    public i l() {
        return this.f85792a;
    }

    @tb.h
    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.a m() {
        return this.f85794c;
    }
}