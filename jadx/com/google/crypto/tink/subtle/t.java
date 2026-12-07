package com.google.crypto.tink.subtle;

import com.google.crypto.tink.m1;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: EncryptThenAuthenticate.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class t implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f88001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m1 f88002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f88004d;

    public t(final z cipher, final m1 mac, int macLength) {
        this(cipher, mac, macLength, new byte[0]);
    }

    public static com.google.crypto.tink.b c(com.google.crypto.tink.aead.l key) throws GeneralSecurityException {
        return new t(new b(key.g().e(com.google.crypto.tink.u0.a()), key.j().g()), new f0(new e0("HMAC" + key.j().e(), new SecretKeySpec(key.i().e(com.google.crypto.tink.u0.a()), "HMAC")), key.j().h()), key.j().h(), key.d().d());
    }

    public static com.google.crypto.tink.b d(final byte[] aesCtrKey, int ivSize, String hmacAlgorithm, final byte[] hmacKey, int tagSize) throws GeneralSecurityException {
        return new t(new b(aesCtrKey, ivSize), new f0(new e0(hmacAlgorithm, new SecretKeySpec(hmacKey, "HMAC")), tagSize), tagSize);
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrA = this.f88001a.a(plaintext);
        if (associatedData == null) {
            associatedData = new byte[0];
        }
        return h.d(this.f88004d, bArrA, this.f88002b.b(h.d(associatedData, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) associatedData.length) * 8).array(), 8))));
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        int length = ciphertext.length;
        int i10 = this.f88003c;
        byte[] bArr = this.f88004d;
        if (length < i10 + bArr.length) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, this.f88004d.length, ciphertext.length - this.f88003c);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(ciphertext, ciphertext.length - this.f88003c, ciphertext.length);
        if (associatedData == null) {
            associatedData = new byte[0];
        }
        this.f88002b.a(bArrCopyOfRange2, h.d(associatedData, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) associatedData.length) * 8).array(), 8)));
        return this.f88001a.b(bArrCopyOfRange);
    }

    private t(z cipher, m1 mac, int macLength, byte[] outputPrefix) {
        this.f88001a = cipher;
        this.f88002b = mac;
        this.f88003c = macLength;
        this.f88004d = outputPrefix;
    }
}