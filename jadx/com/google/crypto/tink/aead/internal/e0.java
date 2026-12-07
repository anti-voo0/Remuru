package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: InsecureNonceChaCha20Base.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f85319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85320b;

    public e0(final byte[] key, int initialCounter) throws InvalidKeyException {
        if (key.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f85319a = b0.h(key);
        this.f85320b = initialCounter;
    }

    private void h(final byte[] nonce, ByteBuffer output, ByteBuffer input) throws GeneralSecurityException {
        if (nonce.length != g()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + g());
        }
        int iRemaining = input.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferA = a(nonce, this.f85320b + i12);
            if (i12 == i10) {
                com.google.crypto.tink.subtle.h.g(output, input, byteBufferA, iRemaining % 64);
            } else {
                com.google.crypto.tink.subtle.h.g(output, input, byteBufferA, 64);
            }
        }
    }

    ByteBuffer a(final byte[] nonce, int counter) {
        int[] iArrB = b(b0.h(nonce), counter);
        int[] iArr = (int[]) iArrB.clone();
        b0.f(iArr);
        for (int i10 = 0; i10 < iArrB.length; i10++) {
            iArrB[i10] = iArrB[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrB, 0, 16);
        return byteBufferOrder;
    }

    abstract int[] b(final int[] nonce, int counter);

    public byte[] c(final byte[] nonce, ByteBuffer ciphertext) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(ciphertext.remaining());
        h(nonce, byteBufferAllocate, ciphertext);
        return byteBufferAllocate.array();
    }

    public byte[] d(final byte[] nonce, final byte[] ciphertext) throws GeneralSecurityException {
        return c(nonce, ByteBuffer.wrap(ciphertext));
    }

    public void e(ByteBuffer output, final byte[] nonce, final byte[] plaintext) throws GeneralSecurityException {
        if (output.remaining() < plaintext.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        h(nonce, output, ByteBuffer.wrap(plaintext));
    }

    public byte[] f(final byte[] nonce, final byte[] plaintext) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length);
        e(byteBufferAllocate, nonce, plaintext);
        return byteBufferAllocate.array();
    }

    abstract int g();
}