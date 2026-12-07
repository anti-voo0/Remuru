package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.h1;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsAeadKey.java */
/* JADX INFO: loaded from: classes5.dex */
public class g1 extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1 f85256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f85257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final Integer f85258c;

    private g1(h1 parameters, x5.a outputPrefix, @tb.h Integer idRequirement) {
        this.f85256a = parameters;
        this.f85257b = outputPrefix;
        this.f85258c = idRequirement;
    }

    public static g1 f(h1 parameters) throws GeneralSecurityException {
        return g(parameters, null);
    }

    public static g1 g(h1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        x5.a aVarA;
        if (parameters.e() == h1.a.f85278b) {
            if (idRequirement == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarA = x5.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(idRequirement.intValue()).array());
        } else {
            if (parameters.e() != h1.a.f85279c) {
                throw new GeneralSecurityException("Unknown Variant: " + parameters.e());
            }
            if (idRequirement != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarA = x5.a.a(new byte[0]);
        }
        return new g1(parameters, aVarA, idRequirement);
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) o10;
        return g1Var.f85256a.equals(this.f85256a) && Objects.equals(g1Var.f85258c, this.f85258c);
    }

    @Override // com.google.crypto.tink.x0
    public Integer b() {
        return this.f85258c;
    }

    @Override // com.google.crypto.tink.aead.g
    public x5.a d() {
        return this.f85257b;
    }

    @Override // com.google.crypto.tink.aead.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public h1 c() {
        return this.f85256a;
    }
}