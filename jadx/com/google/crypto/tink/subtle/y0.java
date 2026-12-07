package com.google.crypto.tink.subtle;

import com.google.crypto.tink.aead.k2;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: XChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.aead.internal.j0 f88045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f88046b;

    private y0(final byte[] key, final byte[] outputPrefix) throws GeneralSecurityException {
        this.f88045a = new com.google.crypto.tink.aead.internal.j0(key);
        this.f88046b = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(k2 key) throws GeneralSecurityException {
        return new y0(key.i().e(com.google.crypto.tink.u0.a()), key.d().d());
    }

    private byte[] d(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(ciphertext, 24);
        return this.f88045a.a(ByteBuffer.wrap(ciphertext, 24, ciphertext.length - 24), bArrCopyOf, associatedData);
    }

    private byte[] e(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 40);
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(24);
        byteBufferAllocate.put(bArrD);
        this.f88045a.c(byteBufferAllocate, bArrD, plaintext, associatedData);
        return byteBufferAllocate.array();
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrE = e(plaintext, associatedData);
        byte[] bArr = this.f88046b;
        return bArr.length == 0 ? bArrE : h.d(bArr, bArrE);
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.f88046b;
        if (bArr.length == 0) {
            return d(ciphertext, associatedData);
        }
        if (com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            return d(Arrays.copyOfRange(ciphertext, this.f88046b.length, ciphertext.length), associatedData);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public y0(final byte[] key) throws GeneralSecurityException {
        this(key, new byte[0]);
    }
}