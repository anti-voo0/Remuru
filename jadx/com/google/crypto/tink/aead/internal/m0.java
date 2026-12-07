package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.g2;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: XAesGcm.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class m0 implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85347d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85348e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f85349f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f85350g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f85351h = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.prf.z f85354c;

    private m0(final byte[] key, x5.a outputPrefix, int saltSize) throws GeneralSecurityException {
        this.f85354c = new com.google.crypto.tink.subtle.d0(key);
        this.f85352a = outputPrefix.d();
        this.f85353b = saltSize;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(g2 key) throws GeneralSecurityException {
        if (key.j().c() < 8 || key.j().c() > 12) {
            throw new GeneralSecurityException("invalid salt size");
        }
        return new m0(key.g().e(com.google.crypto.tink.u0.a()), key.d(), key.j().c());
    }

    private byte[] d(byte[] salt) throws GeneralSecurityException {
        byte[] bArr = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr2 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (salt.length > 12 || salt.length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(salt, 0, bArr, 4, salt.length);
        System.arraycopy(salt, 0, bArr2, 4, salt.length);
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.f85354c.a(bArr, 16), 0, bArr3, 0, 16);
        System.arraycopy(this.f85354c.a(bArr2, 16), 0, bArr3, 16, 16);
        return bArr3;
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(this.f85353b + 12);
        byte[] bArrCopyOf = Arrays.copyOf(bArrD, this.f85353b);
        int i10 = this.f85353b;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrD, i10, i10 + 12);
        byte[] bArrC = new c0(d(bArrCopyOf)).c(bArrCopyOfRange, plaintext, this.f85352a.length + this.f85353b + bArrCopyOfRange.length, associatedData);
        byte[] bArr = this.f85352a;
        System.arraycopy(bArr, 0, bArrC, 0, bArr.length);
        System.arraycopy(bArrD, 0, bArrC, this.f85352a.length, bArrD.length);
        return bArrC;
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = ciphertext.length;
        byte[] bArr = this.f85352a;
        if (length < bArr.length + this.f85353b + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int length2 = this.f85352a.length + this.f85353b;
        int i10 = length2 + 12;
        return new c0(d(Arrays.copyOfRange(ciphertext, this.f85352a.length, length2))).a(Arrays.copyOfRange(ciphertext, length2, i10), ciphertext, i10, associatedData);
    }
}