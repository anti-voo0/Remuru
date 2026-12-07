package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: compiled from: InsecureNonceChaCha20Poly1305Base.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c.b f85321c = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f85322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f85323b;

    public g0(final byte[] key) throws GeneralSecurityException {
        if (!f85321c.a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f85322a = g(key, 1);
        this.f85323b = g(key, 0);
    }

    private byte[] e(final byte[] nonce) throws GeneralSecurityException {
        byte[] bArr = new byte[32];
        this.f85323b.a(nonce, 0).get(bArr);
        return bArr;
    }

    private static byte[] f(final byte[] aad, ByteBuffer ciphertext) {
        int length = aad.length % 16 == 0 ? aad.length : (aad.length + 16) - (aad.length % 16);
        int iRemaining = ciphertext.remaining();
        int i10 = iRemaining % 16;
        int i11 = (i10 == 0 ? iRemaining : (iRemaining + 16) - i10) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(aad);
        byteBufferOrder.position(length);
        byteBufferOrder.put(ciphertext);
        byteBufferOrder.position(i11);
        byteBufferOrder.putLong(aad.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public byte[] a(ByteBuffer ciphertext, final byte[] nonce, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = ciphertext.position();
        byte[] bArr = new byte[16];
        ciphertext.position(ciphertext.limit() - 16);
        ciphertext.get(bArr);
        ciphertext.position(iPosition);
        ciphertext.limit(ciphertext.limit() - 16);
        if (associatedData == null) {
            associatedData = new byte[0];
        }
        try {
            l0.f(e(nonce), f(associatedData, ciphertext), bArr);
            ciphertext.position(iPosition);
            return this.f85322a.c(nonce, ciphertext);
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    public byte[] b(final byte[] nonce, final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        return a(ByteBuffer.wrap(ciphertext), nonce, associatedData);
    }

    public void c(ByteBuffer output, final byte[] nonce, final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (output.remaining() < plaintext.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = output.position();
        this.f85322a.e(output, nonce, plaintext);
        output.position(iPosition);
        output.limit(output.limit() - 16);
        if (associatedData == null) {
            associatedData = new byte[0];
        }
        byte[] bArrA = l0.a(e(nonce), f(associatedData, output));
        output.limit(output.limit() + 16);
        output.put(bArrA);
    }

    public byte[] d(final byte[] nonce, final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 16);
        c(byteBufferAllocate, nonce, plaintext, associatedData);
        return byteBufferAllocate.array();
    }

    abstract e0 g(final byte[] key, int initialCounter) throws InvalidKeyException;
}