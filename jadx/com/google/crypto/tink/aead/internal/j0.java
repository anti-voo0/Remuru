package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: InsecureNonceXChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends g0 {
    public j0(final byte[] key) throws GeneralSecurityException {
        super(key);
    }

    @Override // com.google.crypto.tink.aead.internal.g0
    public /* bridge */ /* synthetic */ byte[] a(ByteBuffer ciphertext, byte[] nonce, byte[] associatedData) throws GeneralSecurityException {
        return super.a(ciphertext, nonce, associatedData);
    }

    @Override // com.google.crypto.tink.aead.internal.g0
    public /* bridge */ /* synthetic */ byte[] b(byte[] nonce, byte[] ciphertext, byte[] associatedData) throws GeneralSecurityException {
        return super.b(nonce, ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.aead.internal.g0
    public /* bridge */ /* synthetic */ void c(ByteBuffer output, byte[] nonce, byte[] plaintext, byte[] associatedData) throws GeneralSecurityException {
        super.c(output, nonce, plaintext, associatedData);
    }

    @Override // com.google.crypto.tink.aead.internal.g0
    public /* bridge */ /* synthetic */ byte[] d(byte[] nonce, byte[] plaintext, byte[] associatedData) throws GeneralSecurityException {
        return super.d(nonce, plaintext, associatedData);
    }

    @Override // com.google.crypto.tink.aead.internal.g0
    e0 g(final byte[] key, int initialCounter) throws InvalidKeyException {
        return new i0(key, initialCounter);
    }
}