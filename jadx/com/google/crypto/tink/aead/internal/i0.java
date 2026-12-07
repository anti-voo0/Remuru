package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: InsecureNonceXChaCha20.java */
/* JADX INFO: loaded from: classes5.dex */
public class i0 extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f85331c = 24;

    public i0(byte[] key, int initialCounter) throws InvalidKeyException {
        super(key, initialCounter);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    int[] b(final int[] nonce, int counter) {
        if (nonce.length != 6) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(nonce.length * 32)));
        }
        int[] iArr = new int[16];
        b0.e(iArr, b0.b(this.f85319a, nonce));
        iArr[12] = counter;
        iArr[13] = 0;
        iArr[14] = nonce[4];
        iArr[15] = nonce[5];
        return iArr;
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    public /* bridge */ /* synthetic */ byte[] c(byte[] nonce, ByteBuffer ciphertext) throws GeneralSecurityException {
        return super.c(nonce, ciphertext);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    public /* bridge */ /* synthetic */ byte[] d(byte[] nonce, byte[] ciphertext) throws GeneralSecurityException {
        return super.d(nonce, ciphertext);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    public /* bridge */ /* synthetic */ void e(ByteBuffer output, byte[] nonce, byte[] plaintext) throws GeneralSecurityException {
        super.e(output, nonce, plaintext);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    public /* bridge */ /* synthetic */ byte[] f(byte[] nonce, byte[] plaintext) throws GeneralSecurityException {
        return super.f(nonce, plaintext);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    int g() {
        return 24;
    }
}