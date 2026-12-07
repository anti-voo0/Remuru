package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.q1;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadKey.java */
/* JADX INFO: loaded from: classes5.dex */
public class p1 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1 f85444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f85445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final Integer f85446c;

    private p1(q1 parameters, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85444a = parameters;
        this.f85445b = outputPrefix;
        this.f85446c = idRequirement;
    }

    public static p1 f(q1 parameters) throws GeneralSecurityException {
        return g(parameters, null);
    }

    public static p1 g(q1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        x5.a aVarB;
        if (parameters.f() == q1.d.f85472c) {
            if (idRequirement != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarB = com.google.crypto.tink.internal.g0.f85944d;
        } else {
            if (parameters.f() != q1.d.f85471b) {
                throw new GeneralSecurityException("Unknown Variant: " + parameters.f());
            }
            if (idRequirement == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarB = com.google.crypto.tink.internal.g0.b(idRequirement.intValue());
        }
        return new p1(parameters, aVarB, idRequirement);
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) o10;
        return p1Var.f85444a.equals(this.f85444a) && Objects.equals(p1Var.f85446c, this.f85446c);
    }

    @Override // com.google.crypto.tink.x0
    public Integer b() {
        return this.f85446c;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85445b;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public q1 c() {
        return this.f85444a;
    }
}