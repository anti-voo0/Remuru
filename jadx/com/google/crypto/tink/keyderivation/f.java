package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.prf.e0;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Objects;
import tb.h;
import y5.t;

/* JADX INFO: compiled from: PrfBasedKeyDerivationKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f86340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f86341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f86342c;

    private f(g parameters, e0 prfKey, @h Integer idRequirement) {
        this.f86340a = parameters;
        this.f86341b = prfKey;
        this.f86342c = idRequirement;
    }

    @t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static f e(g parameters, e0 prfKey, @h Integer idRequirement) throws GeneralSecurityException {
        if (!parameters.d().equals(prfKey.e())) {
            throw new GeneralSecurityException("PrfParameters of passed in PrfBasedKeyDerivationParameters and passed in prfKey parameters object must match. DerivationParameters gave: " + parameters.d() + ", key gives: " + prfKey.e());
        }
        if (parameters.b().a() && idRequirement == null) {
            throw new GeneralSecurityException("Derived key has an ID requirement, but no idRequirement was passed in on creation of this key");
        }
        if (parameters.b().a() || idRequirement == null) {
            return new f(parameters, prfKey, idRequirement);
        }
        throw new GeneralSecurityException("Derived key has no ID requirement, but idRequirement was passed in on creation of this key");
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 other) {
        if (!(other instanceof f)) {
            return false;
        }
        f fVar = (f) other;
        return fVar.f86340a.equals(this.f86340a) && fVar.f86341b.a(this.f86341b) && Objects.equals(fVar.f86342c, this.f86342c);
    }

    @Override // com.google.crypto.tink.x0
    @h
    public Integer b() {
        return this.f86342c;
    }

    @Override // com.google.crypto.tink.keyderivation.b, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86340a;
    }

    @Override // com.google.crypto.tink.keyderivation.b
    /* JADX INFO: renamed from: d */
    public c e() {
        return this.f86340a;
    }

    public g f() {
        return this.f86340a;
    }

    @t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public e0 g() {
        return this.f86341b;
    }
}