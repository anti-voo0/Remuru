package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.s;
import com.google.crypto.tink.prf.z;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyFullPrf.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public class p implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f86529a;

    private p(z rawPrf) {
        this.f86529a = rawPrf;
    }

    public static z b(s key) throws GeneralSecurityException {
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        return new p((z) u1.g(bVarCa.build(), z.class));
    }

    @Override // com.google.crypto.tink.prf.z
    public byte[] a(byte[] input, int outputLength) throws GeneralSecurityException {
        return this.f86529a.a(input, outputLength);
    }
}