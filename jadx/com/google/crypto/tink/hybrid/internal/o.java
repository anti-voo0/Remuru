package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.t0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeEncrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class o implements t0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f85754f = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f85756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f85757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f85758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85759e;

    private o(x5.a recipientPublicKey, q kem, p kdf, l aead, x5.a outputPrefix) {
        this.f85755a = recipientPublicKey.d();
        this.f85756b = kem;
        this.f85757c = kdf;
        this.f85758d = aead;
        this.f85759e = outputPrefix.d();
    }

    @com.google.crypto.tink.a
    public static t0 b(com.google.crypto.tink.hybrid.u key) throws GeneralSecurityException {
        com.google.crypto.tink.hybrid.l lVarJ = key.j();
        return new o(key.k(), u.e(lVarJ.e()), u.c(lVarJ.d()), u.a(lVarJ.c()), key.d());
    }

    @Override // com.google.crypto.tink.t0
    public byte[] a(final byte[] plaintext, final byte[] contextInfo) throws GeneralSecurityException {
        if (contextInfo == null) {
            contextInfo = new byte[0];
        }
        m mVarG = m.g(this.f85755a, this.f85756b, this.f85757c, this.f85758d, contextInfo);
        byte[] bArrI = mVarG.i();
        byte[] bArrO = mVarG.o(plaintext, this.f85759e.length + bArrI.length, f85754f);
        byte[] bArr = this.f85759e;
        System.arraycopy(bArr, 0, bArrO, 0, bArr.length);
        System.arraycopy(bArrI, 0, bArrO, this.f85759e.length, bArrI.length);
        return bArrO;
    }
}