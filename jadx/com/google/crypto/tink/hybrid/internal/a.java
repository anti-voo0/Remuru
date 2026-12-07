package com.google.crypto.tink.hybrid.internal;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: AesGcmHpkeAead.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
final class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85701a;

    a(int keyLength) throws InvalidAlgorithmParameterException {
        if (keyLength != 16 && keyLength != 32) {
            throw new InvalidAlgorithmParameterException(android.support.v4.media.a.a("Unsupported key length: ", keyLength));
        }
        this.f85701a = keyLength;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] a(byte[] key, byte[] nonce, byte[] plaintext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        if (key.length == this.f85701a) {
            return new com.google.crypto.tink.aead.internal.c0(key).c(nonce, plaintext, ciphertextOffset, associatedData);
        }
        throw new InvalidAlgorithmParameterException("Unexpected key length: " + key.length);
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public int d() {
        return 12;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public int e() {
        return this.f85701a;
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] f() throws GeneralSecurityException {
        int i10 = this.f85701a;
        if (i10 == 16) {
            return y.f85778j;
        }
        if (i10 == 32) {
            return y.f85779k;
        }
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    }

    @Override // com.google.crypto.tink.hybrid.internal.l
    public byte[] g(byte[] key, byte[] nonce, byte[] ciphertext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        if (key.length == this.f85701a) {
            return new com.google.crypto.tink.aead.internal.c0(key).a(nonce, ciphertext, ciphertextOffset, associatedData);
        }
        throw new InvalidAlgorithmParameterException("Unexpected key length: " + key.length);
    }
}