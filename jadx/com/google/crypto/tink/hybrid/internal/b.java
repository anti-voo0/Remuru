package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.aead.internal.f0;
import com.google.crypto.tink.aead.internal.h0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;

/* JADX INFO: compiled from: ChaCha20Poly1305HpkeAead.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
final class b implements l {
    b() {
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] a(byte[] key, byte[] nonce, byte[] plaintext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        if (key.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (h0.f()) {
            return h0.a(key).d(nonce, plaintext, ciphertextOffset, associatedData);
        }
        byte[] bArrD = new f0(key).d(nonce, plaintext, associatedData);
        if (bArrD.length > Integer.MAX_VALUE - ciphertextOffset) {
            throw new InvalidAlgorithmParameterException("Plaintext too long");
        }
        byte[] bArr = new byte[bArrD.length + ciphertextOffset];
        System.arraycopy(bArrD, 0, bArr, ciphertextOffset, bArrD.length);
        return bArr;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public int d() {
        return 12;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public int e() {
        return 32;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] f() {
        return y.f85780l;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] g(byte[] key, byte[] nonce, byte[] ciphertext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        if (key.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (h0.f()) {
            return h0.a(key).b(nonce, ciphertext, ciphertextOffset, associatedData);
        }
        return new f0(key).b(nonce, Arrays.copyOfRange(ciphertext, ciphertextOffset, ciphertext.length), associatedData);
    }
}