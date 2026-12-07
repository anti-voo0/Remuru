package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: InsecureNonceChaCha20.java */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends e0 {
    public d0(final byte[] key, int initialCounter) throws InvalidKeyException {
        super(key, initialCounter);
    }

    @Override // com.google.crypto.tink.aead.internal.e0
    public int[] b(final int[] nonce, int counter) {
        if (nonce.length != 3) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(nonce.length * 32)));
        }
        int[] iArr = new int[16];
        b0.e(iArr, this.f85319a);
        iArr[12] = counter;
        System.arraycopy(nonce, 0, iArr, 13, nonce.length);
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
    public int g() {
        return 12;
    }
}