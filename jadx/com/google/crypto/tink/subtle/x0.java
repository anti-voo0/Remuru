package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: XChaCha20.java */
/* JADX INFO: loaded from: classes5.dex */
class x0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f88043b = 24;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.aead.internal.i0 f88044a;

    x0(byte[] key, int initialCounter) throws InvalidKeyException {
        this.f88044a = new com.google.crypto.tink.aead.internal.i0(key, initialCounter);
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] a(final byte[] plaintext) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 24);
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(24);
        byteBufferAllocate.put(bArrD);
        this.f88044a.e(byteBufferAllocate, bArrD, plaintext);
        return byteBufferAllocate.array();
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] b(final byte[] ciphertext) throws GeneralSecurityException {
        if (ciphertext.length < 24) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return this.f88044a.c(Arrays.copyOf(ciphertext, 24), ByteBuffer.wrap(ciphertext, 24, ciphertext.length - 24));
    }
}