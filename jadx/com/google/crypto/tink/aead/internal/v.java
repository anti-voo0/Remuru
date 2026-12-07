package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: ChaCha20Poly1305Jce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class v implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85386d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85387e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f85388f = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f85395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85396b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f85389g = "ChaCha20-Poly1305";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f85390h = "ChaCha20";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.b f85385c = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f85391i = com.google.crypto.tink.subtle.x.a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f85392j = com.google.crypto.tink.subtle.x.a("070000004041424344454647");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f85393k = com.google.crypto.tink.subtle.x.a("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f85394l = new a();

    /* JADX INFO: compiled from: ChaCha20Poly1305Jce.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        @tb.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipherA = com.google.crypto.tink.subtle.u.f88025b.a("ChaCha20-Poly1305");
                if (v.g(cipherA)) {
                    return cipherA;
                }
                return null;
            } catch (GeneralSecurityException unused) {
                return null;
            }
        }
    }

    private v(final byte[] key, final byte[] outputPrefix) throws GeneralSecurityException {
        if (!f85385c.a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (!f()) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        if (key.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f85395a = new SecretKeySpec(key, "ChaCha20");
        this.f85396b = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b d(com.google.crypto.tink.aead.s0 key) throws GeneralSecurityException {
        return new v(key.i().e(com.google.crypto.tink.u0.a()), key.d().d());
    }

    @tb.h
    static Cipher e() {
        return f85394l.get();
    }

    public static boolean f() {
        return f85394l.get() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f85392j);
            byte[] bArr = f85391i;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f85393k;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            return cipher.doFinal(bArr2).length == 0;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrD);
        Cipher cipher = f85394l.get();
        cipher.init(1, this.f85395a, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipher.updateAAD(associatedData);
        }
        int outputSize = cipher.getOutputSize(plaintext.length);
        byte[] bArr = this.f85396b;
        if (outputSize > 2147483635 - bArr.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 12 + outputSize);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.f85396b.length, 12);
        if (cipher.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.f85396b.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = ciphertext.length;
        byte[] bArr = this.f85396b;
        if (length < bArr.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr2 = new byte[12];
        System.arraycopy(ciphertext, this.f85396b.length, bArr2, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = f85394l.get();
        cipher.init(2, this.f85395a, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipher.updateAAD(associatedData);
        }
        byte[] bArr3 = this.f85396b;
        return cipher.doFinal(ciphertext, bArr3.length + 12, (ciphertext.length - bArr3.length) - 12);
    }
}