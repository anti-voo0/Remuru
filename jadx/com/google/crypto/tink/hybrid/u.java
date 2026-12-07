package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;
import java.util.Objects;

/* JADX INFO: compiled from: HpkePublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class u extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f85851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f85852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x5.a f85853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final Integer f85854d;

    private u(l parameters, x5.a publicKeyBytes, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85851a = parameters;
        this.f85852b = publicKeyBytes;
        this.f85853c = outputPrefix;
        this.f85854d = idRequirement;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static u f(l parameters, x5.a publicKeyBytes, @tb.h Integer idRequirement) throws GeneralSecurityException {
        m(parameters.f(), idRequirement);
        n(parameters.e(), publicKeyBytes);
        return new u(parameters, publicKeyBytes, g(parameters.f(), idRequirement), idRequirement);
    }

    private static x5.a g(l.g variant, @tb.h Integer idRequirement) {
        if (variant == l.g.f85819d) {
            return com.google.crypto.tink.internal.g0.f85944d;
        }
        if (idRequirement == null) {
            throw new IllegalStateException("idRequirement must be non-null for HpkeParameters.Variant " + variant);
        }
        if (variant == l.g.f85818c) {
            return com.google.crypto.tink.internal.g0.a(idRequirement.intValue());
        }
        if (variant == l.g.f85817b) {
            return com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        throw new IllegalStateException("Unknown HpkeParameters.Variant: " + variant);
    }

    private static EllipticCurve i(l.f kemId) {
        if (kemId == l.f.f85813c) {
            return com.google.crypto.tink.internal.g.f85930a.getCurve();
        }
        if (kemId == l.f.f85814d) {
            return com.google.crypto.tink.internal.g.f85931b.getCurve();
        }
        if (kemId == l.f.f85815e) {
            return com.google.crypto.tink.internal.g.f85932c.getCurve();
        }
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + kemId);
    }

    private static boolean l(l.f kemId) {
        return kemId == l.f.f85813c || kemId == l.f.f85814d || kemId == l.f.f85815e;
    }

    private static void m(l.g variant, @tb.h Integer idRequirement) throws GeneralSecurityException {
        l.g gVar = l.g.f85819d;
        if (variant.equals(gVar) || idRequirement != null) {
            if (variant.equals(gVar) && idRequirement != null) {
                throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
            }
        } else {
            throw new GeneralSecurityException("'idRequirement' must be non-null for " + variant + " variant.");
        }
    }

    private static void n(l.f kemId, x5.a publicKeyBytes) throws GeneralSecurityException {
        o(kemId, publicKeyBytes);
        p(kemId, publicKeyBytes);
    }

    private static void o(l.f kemId, x5.a publicKeyBytes) throws GeneralSecurityException {
        int iC = publicKeyBytes.c();
        String str = "Encoded public key byte length for " + kemId + " must be %d, not " + iC;
        if (kemId == l.f.f85813c) {
            if (iC != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
            return;
        }
        if (kemId == l.f.f85814d) {
            if (iC != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (kemId == l.f.f85815e) {
            if (iC != 133) {
                throw new GeneralSecurityException(String.format(str, 133));
            }
        } else if (kemId == l.f.f85816f) {
            if (iC != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            throw new GeneralSecurityException("Unable to validate public key length for " + kemId);
        }
    }

    private static void p(l.f kemId, x5.a publicKeyBytes) throws GeneralSecurityException {
        if (l(kemId)) {
            EllipticCurve ellipticCurveI = i(kemId);
            com.google.crypto.tink.internal.g.b(com.google.crypto.tink.subtle.s.D(ellipticCurveI, s.d.UNCOMPRESSED, publicKeyBytes.d()), ellipticCurveI);
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof u)) {
            return false;
        }
        u uVar = (u) o10;
        return this.f85851a.equals(uVar.f85851a) && this.f85852b.equals(uVar.f85852b) && Objects.equals(this.f85854d, uVar.f85854d);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f85854d;
    }

    @Override // com.google.crypto.tink.hybrid.i0, com.google.crypto.tink.x0
    public o1 c() {
        return this.f85851a;
    }

    @Override // com.google.crypto.tink.hybrid.i0
    public x5.a d() {
        return this.f85853c;
    }

    @Override // com.google.crypto.tink.hybrid.i0
    /* JADX INFO: renamed from: e */
    public g0 c() {
        return this.f85851a;
    }

    public l j() {
        return this.f85851a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.a k() {
        return this.f85852b;
    }
}