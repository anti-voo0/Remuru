package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeKemKeyFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    private s() {
    }

    @com.google.crypto.tink.a
    public static t a(com.google.crypto.tink.hybrid.m privateKey) throws GeneralSecurityException {
        l.f fVarE = privateKey.j().e();
        if (fVarE == l.f.f85816f || fVarE == l.f.f85813c || fVarE == l.f.f85814d || fVarE == l.f.f85815e) {
            return new t(x5.a.a(privateKey.k().e(u0.a())), privateKey.l().k());
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }
}