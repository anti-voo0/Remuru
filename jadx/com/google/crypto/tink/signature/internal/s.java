package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyFullSign.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class s implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s1 f87492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87494c;

    private s(s1 rawSigner, byte[] outputPrefix, byte[] messageSuffix) {
        this.f87492a = rawSigner;
        this.f87493b = outputPrefix;
        this.f87494c = messageSuffix;
    }

    public static s1 b(com.google.crypto.tink.internal.s key) throws GeneralSecurityException {
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        return new s((s1) u1.g((j5) bVarCa.build(), s1.class), t.d(q0VarF), t.c(q0VarF));
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87494c;
        byte[] bArrA = bArr.length == 0 ? this.f87492a.a(data) : this.f87492a.a(com.google.crypto.tink.subtle.h.d(data, bArr));
        byte[] bArr2 = this.f87493b;
        return bArr2.length == 0 ? bArrA : com.google.crypto.tink.subtle.h.d(bArr2, bArrA);
    }
}