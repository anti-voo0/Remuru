package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: ChaCha20.java */
/* JADX INFO: loaded from: classes5.dex */
class i implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f87861b = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.aead.internal.d0 f87862a;

    i(final byte[] key, int initialCounter) throws InvalidKeyException {
        this.f87862a = new com.google.crypto.tink.aead.internal.d0(key, initialCounter);
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] a(final byte[] plaintext) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 12);
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(12);
        byteBufferAllocate.put(bArrD);
        this.f87862a.e(byteBufferAllocate, bArrD, plaintext);
        return byteBufferAllocate.array();
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] b(final byte[] ciphertext) throws GeneralSecurityException {
        if (ciphertext.length < 12) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return this.f87862a.c(Arrays.copyOf(ciphertext, 12), ByteBuffer.wrap(ciphertext, 12, ciphertext.length - 12));
    }
}