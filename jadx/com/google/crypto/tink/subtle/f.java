package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesSiv.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements com.google.crypto.tink.r0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87815d = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Collection<Integer> f87816e = Arrays.asList(64);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f87817f = new byte[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f87818g = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f87819h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f87820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87822c;

    /* JADX INFO: compiled from: AesSiv.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return u.f88025b.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private f(final byte[] key, x5.a outputPrefix) throws GeneralSecurityException {
        if (!f87815d.a()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (!f87816e.contains(Integer.valueOf(key.length))) {
            throw new InvalidKeyException(android.support.v4.media.b.a(new StringBuilder("invalid key size: "), key.length, " bytes; key must have 64 bytes"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(key, 0, key.length / 2);
        this.f87821b = Arrays.copyOfRange(key, key.length / 2, key.length);
        this.f87820a = new d0(bArrCopyOfRange);
        this.f87822c = outputPrefix.d();
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.r0 c(com.google.crypto.tink.daead.a key) throws GeneralSecurityException {
        return new f(key.g().e(com.google.crypto.tink.u0.a()), key.d());
    }

    private byte[] d(final byte[]... s10) throws GeneralSecurityException {
        if (s10.length == 0) {
            return this.f87820a.a(f87818g, 16);
        }
        byte[] bArrA = this.f87820a.a(f87817f, 16);
        for (int i10 = 0; i10 < s10.length - 1; i10++) {
            byte[] bArr = s10[i10];
            if (bArr == null) {
                bArr = new byte[0];
            }
            bArrA = h.i(com.google.crypto.tink.mac.internal.f.b(bArrA), this.f87820a.a(bArr, 16));
        }
        byte[] bArr2 = s10[s10.length - 1];
        return this.f87820a.a(bArr2.length >= 16 ? h.j(bArr2, bArrA) : h.i(com.google.crypto.tink.mac.internal.f.a(bArr2), com.google.crypto.tink.mac.internal.f.b(bArrA)), 16);
    }

    @Override // com.google.crypto.tink.r0
    public byte[] a(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        int length = ciphertext.length;
        byte[] bArr = this.f87822c;
        if (length < bArr.length + 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = f87819h.get();
        byte[] bArr2 = this.f87822c;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, bArr2.length, bArr2.length + 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(2, new SecretKeySpec(this.f87821b, "AES"), new IvParameterSpec(bArr3));
        int length2 = this.f87822c.length + 16;
        int length3 = ciphertext.length - length2;
        byte[] bArrDoFinal = cipher.doFinal(ciphertext, length2, length3);
        if (length3 == 0 && bArrDoFinal == null && u0.d()) {
            bArrDoFinal = new byte[0];
        }
        if (MessageDigest.isEqual(bArrCopyOfRange, d(associatedData, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    @Override // com.google.crypto.tink.r0
    public byte[] b(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext.length > 2147483631 - this.f87822c.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = f87819h.get();
        byte[] bArrD = d(associatedData, plaintext);
        byte[] bArr = (byte[]) bArrD.clone();
        bArr[8] = (byte) (bArr[8] & 127);
        bArr[12] = (byte) (bArr[12] & 127);
        cipher.init(1, new SecretKeySpec(this.f87821b, "AES"), new IvParameterSpec(bArr));
        byte[] bArr2 = this.f87822c;
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length + bArrD.length + plaintext.length);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.f87822c.length, bArrD.length);
        if (cipher.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.f87822c.length + bArrD.length) == plaintext.length) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    public f(final byte[] key) throws GeneralSecurityException {
        this(key, x5.a.a(new byte[0]));
    }
}