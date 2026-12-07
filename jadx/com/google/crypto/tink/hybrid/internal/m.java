package com.google.crypto.tink.hybrid.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeContext.java */
/* JADX INFO: loaded from: classes5.dex */
@ub.d
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f85740g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f85741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f85742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f85743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f85744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ub.a("this")
    private BigInteger f85746f = BigInteger.ZERO;

    private m(byte[] encapsulatedKey, byte[] key, byte[] baseNonce, BigInteger maxSequenceNumber, l aead) {
        this.f85745e = encapsulatedKey;
        this.f85743c = key;
        this.f85744d = baseNonce;
        this.f85742b = maxSequenceNumber;
        this.f85741a = aead;
    }

    @ub.a("this")
    private byte[] a() throws GeneralSecurityException {
        byte[] bArr = this.f85744d;
        BigInteger bigInteger = this.f85746f;
        this.f85741a.getClass();
        return com.google.crypto.tink.subtle.h.i(bArr, com.google.crypto.tink.internal.a.c(bigInteger, 12));
    }

    private synchronized byte[] b() throws GeneralSecurityException {
        byte[] bArrA;
        bArrA = a();
        k();
        return bArrA;
    }

    @com.google.crypto.tink.a
    public static m c(byte[] encapsulatedKey, t recipientPrivateKey, q kem, p kdf, l aead, byte[] info, com.google.crypto.tink.hybrid.u senderPublicKey) throws GeneralSecurityException {
        return e(y.f85770b, encapsulatedKey, kem.b(encapsulatedKey, recipientPrivateKey, senderPublicKey.k().d()), kem, kdf, aead, info);
    }

    @com.google.crypto.tink.a
    public static m d(com.google.crypto.tink.hybrid.u recipientPublicKey, q kem, p kdf, l aead, byte[] info, t senderPrivateKey) throws GeneralSecurityException {
        r rVarA = kem.a(recipientPublicKey.k().d(), senderPrivateKey);
        return e(y.f85770b, rVarA.a(), rVarA.b(), kem, kdf, aead, info);
    }

    static m e(byte[] mode, byte[] encapsulatedKey, byte[] sharedSecret, q kem, p kdf, l aead, byte[] info) throws GeneralSecurityException {
        byte[] bArrD = y.d(kem.e(), kdf.b(), aead.f());
        byte[] bArr = y.f85781m;
        byte[] bArr2 = f85740g;
        byte[] bArrD2 = com.google.crypto.tink.subtle.h.d(mode, kdf.a(bArr, bArr2, "psk_id_hash", bArrD), kdf.a(bArr, info, "info_hash", bArrD));
        byte[] bArrA = kdf.a(sharedSecret, bArr2, "secret", bArrD);
        return new m(encapsulatedKey, kdf.d(bArrA, bArrD2, "key", bArrD, aead.e()), kdf.d(bArrA, bArrD2, "base_nonce", bArrD, 12), l(12), aead);
    }

    public static m f(byte[] encapsulatedKey, t recipientPrivateKey, q kem, p kdf, l aead, byte[] info) throws GeneralSecurityException {
        return e(y.f85769a, encapsulatedKey, kem.d(encapsulatedKey, recipientPrivateKey), kem, kdf, aead, info);
    }

    static m g(byte[] recipientPublicKey, q kem, p kdf, l aead, byte[] info) throws GeneralSecurityException {
        r rVarC = kem.c(recipientPublicKey);
        return e(y.f85769a, rVarC.a(), rVarC.b(), kem, kdf, aead, info);
    }

    @ub.a("this")
    private void k() throws GeneralSecurityException {
        if (this.f85746f.compareTo(this.f85742b) >= 0) {
            throw new GeneralSecurityException("message limit reached");
        }
        this.f85746f = this.f85746f.add(BigInteger.ONE);
    }

    private static BigInteger l(int nonceLength) {
        BigInteger bigInteger = BigInteger.ONE;
        return bigInteger.shiftLeft(nonceLength * 8).subtract(bigInteger);
    }

    byte[] h() {
        return this.f85744d;
    }

    public byte[] i() {
        return this.f85745e;
    }

    byte[] j() {
        return this.f85743c;
    }

    byte[] m(byte[] ciphertext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        return this.f85741a.g(this.f85743c, b(), ciphertext, ciphertextOffset, associatedData);
    }

    public byte[] n(byte[] ciphertext, byte[] associatedData) throws GeneralSecurityException {
        return m(ciphertext, 0, associatedData);
    }

    byte[] o(byte[] plaintext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException {
        return this.f85741a.a(this.f85743c, b(), plaintext, ciphertextOffset, associatedData);
    }

    public byte[] p(byte[] plaintext, byte[] associatedData) throws GeneralSecurityException {
        return this.f85741a.c(this.f85743c, b(), plaintext, associatedData);
    }
}