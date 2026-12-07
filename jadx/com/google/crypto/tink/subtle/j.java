package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: ChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.aead.internal.f0 f87872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87873b;

    private j(final byte[] key, final byte[] outputPrefix) throws GeneralSecurityException {
        this.f87872a = new com.google.crypto.tink.aead.internal.f0(key);
        this.f87873b = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(com.google.crypto.tink.aead.s0 key) throws GeneralSecurityException {
        return new j(key.i().e(com.google.crypto.tink.u0.a()), key.d().d());
    }

    private byte[] d(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(ciphertext, 12);
        return this.f87872a.a(ByteBuffer.wrap(ciphertext, 12, ciphertext.length - 12), bArrCopyOf, associatedData);
    }

    private byte[] e(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 28);
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(12);
        byteBufferAllocate.put(bArrD);
        this.f87872a.c(byteBufferAllocate, bArrD, plaintext, associatedData);
        return byteBufferAllocate.array();
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrE = e(plaintext, associatedData);
        byte[] bArr = this.f87873b;
        return bArr.length == 0 ? bArrE : h.d(bArr, bArrE);
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.f87873b;
        if (bArr.length == 0) {
            return d(ciphertext, associatedData);
        }
        if (com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            return d(Arrays.copyOfRange(ciphertext, this.f87873b.length, ciphertext.length), associatedData);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public j(final byte[] key) throws GeneralSecurityException {
        this(key, new byte[0]);
    }
}