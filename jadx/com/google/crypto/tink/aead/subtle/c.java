package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.aead.j0;
import com.google.crypto.tink.internal.s0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.subtle.h;
import com.google.crypto.tink.subtle.u;
import com.google.crypto.tink.subtle.v0;
import com.google.crypto.tink.subtle.x;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesGcmSiv.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
public final class c implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f85527c = x.a("7a806c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f85528d = x.a("46bb91c3c5");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f85529e = x.a("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f85530f = x.a("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f85531g = x.a("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f85532h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f85533i = 12;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f85534j = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f85535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85536b;

    /* JADX INFO: compiled from: AesGcmSiv.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipherA = u.f88025b.a("AES/GCM-SIV/NoPadding");
                if (c.h(cipherA)) {
                    return cipherA;
                }
                return null;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private c(byte[] key, byte[] outputPrefix) throws GeneralSecurityException {
        this.f85536b = outputPrefix;
        v0.a(key.length);
        this.f85535a = new SecretKeySpec(key, "AES");
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b d(j0 key) throws GeneralSecurityException {
        return new c(key.g().e(u0.a()), key.d().d());
    }

    private Cipher e() throws GeneralSecurityException {
        Cipher cipher = f85532h.get();
        if (cipher != null) {
            return cipher;
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    private static AlgorithmParameterSpec f(final byte[] iv) throws GeneralSecurityException {
        return g(iv, 0, iv.length);
    }

    private static AlgorithmParameterSpec g(final byte[] buf, int offset, int len) throws GeneralSecurityException {
        return new GCMParameterSpec(128, buf, offset, len);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(Cipher cipher) {
        try {
            byte[] bArr = f85530f;
            cipher.init(2, new SecretKeySpec(f85529e, "AES"), g(bArr, 0, bArr.length));
            cipher.updateAAD(f85528d);
            byte[] bArr2 = f85531g;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f85527c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    private byte[] i(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        Cipher cipherE = e();
        if (ciphertext.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        cipherE.init(2, this.f85535a, g(ciphertext, 0, 12));
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        return cipherE.doFinal(ciphertext, 12, ciphertext.length - 12);
    }

    private byte[] j(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        Cipher cipherE = e();
        if (plaintext.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr = new byte[plaintext.length + 28];
        byte[] bArrD = s0.d(12);
        System.arraycopy(bArrD, 0, bArr, 0, 12);
        cipherE.init(1, this.f85535a, g(bArrD, 0, bArrD.length));
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        int iDoFinal = cipherE.doFinal(plaintext, 0, plaintext.length, bArr, 12);
        if (iDoFinal == plaintext.length + 16) {
            return bArr;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - plaintext.length)));
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArrJ = j(plaintext, associatedData);
        byte[] bArr = this.f85536b;
        return bArr.length == 0 ? bArrJ : h.d(bArr, bArrJ);
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.f85536b;
        if (bArr.length == 0) {
            return i(ciphertext, associatedData);
        }
        if (w0.e(bArr, ciphertext)) {
            return i(Arrays.copyOfRange(ciphertext, this.f85536b.length, ciphertext.length), associatedData);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public c(final byte[] key) throws GeneralSecurityException {
        this(key, new byte[0]);
    }
}