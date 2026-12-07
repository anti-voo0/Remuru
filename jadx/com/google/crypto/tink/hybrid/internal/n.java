package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: HpkeDecrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class n implements s0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f85747g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f85748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f85749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f85750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f85751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f85753f;

    private n(t recipientPrivateKey, q kem, p kdf, l aead, int encapsulatedKeyLength, x5.a outputPrefix) {
        this.f85748a = recipientPrivateKey;
        this.f85749b = kem;
        this.f85750c = kdf;
        this.f85751d = aead;
        this.f85752e = encapsulatedKeyLength;
        this.f85753f = outputPrefix.d();
    }

    public static s0 a(com.google.crypto.tink.hybrid.m privateKey) throws GeneralSecurityException {
        com.google.crypto.tink.hybrid.l lVarJ = privateKey.j();
        return new n(c(privateKey), u.e(lVarJ.e()), u.c(lVarJ.d()), u.a(lVarJ.c()), d(lVarJ.e()), privateKey.d());
    }

    @com.google.crypto.tink.a
    private static t c(com.google.crypto.tink.hybrid.m privateKey) throws GeneralSecurityException {
        l.f fVarE = privateKey.j().e();
        if (fVarE.equals(l.f.f85816f) || fVarE.equals(l.f.f85813c) || fVarE.equals(l.f.f85814d) || fVarE.equals(l.f.f85815e)) {
            return new t(x5.a.a(privateKey.k().e(u0.a())), privateKey.l().k());
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    private static int d(l.f kemId) throws GeneralSecurityException {
        if (kemId.equals(l.f.f85816f)) {
            return 32;
        }
        if (kemId.equals(l.f.f85813c)) {
            return 65;
        }
        if (kemId.equals(l.f.f85814d)) {
            return 97;
        }
        if (kemId.equals(l.f.f85815e)) {
            return 133;
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    @Override // com.google.crypto.tink.s0
    public byte[] b(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
        byte[] bArr = this.f85753f;
        int length = bArr.length + this.f85752e;
        if (ciphertext.length < length) {
            throw new GeneralSecurityException("Ciphertext is too short.");
        }
        if (!w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        if (contextInfo == null) {
            contextInfo = new byte[0];
        }
        return m.f(Arrays.copyOfRange(ciphertext, this.f85753f.length, length), this.f85748a, this.f85749b, this.f85750c, this.f85751d, contextInfo).m(ciphertext, length, f85747g);
    }
}