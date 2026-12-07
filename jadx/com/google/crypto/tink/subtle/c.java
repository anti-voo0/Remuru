package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesEaxJce.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c.b f87768f = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f87769g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f87770h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f87771i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f87772j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ boolean f87773k = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f87774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SecretKeySpec f87777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87778e;

    /* JADX INFO: compiled from: AesEaxJce.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return u.f88025b.a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: AesEaxJce.java */
    class b extends ThreadLocal<Cipher> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return u.f88025b.a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private c(final byte[] key, int ivSizeInBytes, byte[] outputPrefix) throws GeneralSecurityException {
        if (!f87768f.a()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (ivSizeInBytes != 12 && ivSizeInBytes != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f87778e = ivSizeInBytes;
        v0.a(key.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
        this.f87777d = secretKeySpec;
        Cipher cipher = f87769g.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrD = d(cipher.doFinal(new byte[16]));
        this.f87774a = bArrD;
        this.f87775b = d(bArrD);
        this.f87776c = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(com.google.crypto.tink.aead.s key) throws GeneralSecurityException {
        if (!f87768f.a()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (key.i().e() == 16) {
            return new c(key.g().e(com.google.crypto.tink.u0.a()), key.i().c(), key.d().d());
        }
        throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + key.i().e());
    }

    private static byte[] d(final byte[] block) {
        byte[] bArr = new byte[16];
        int i10 = 0;
        while (i10 < 15) {
            int i11 = i10 + 1;
            bArr[i10] = (byte) (((block[i10] << 1) ^ ((block[i11] & 255) >>> 7)) & 255);
            i10 = i11;
        }
        bArr[15] = (byte) (((block[0] >> 7) & 135) ^ (block[15] << 1));
        return bArr;
    }

    private byte[] e(Cipher ecb, int tag, final byte[] data, int offset, int length) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        byte[] bArr = new byte[16];
        bArr[15] = (byte) tag;
        if (length == 0) {
            g(bArr, this.f87774a);
            return ecb.doFinal(bArr);
        }
        byte[] bArr2 = new byte[16];
        ecb.doFinal(bArr, 0, 16, bArr2);
        byte[] bArr3 = bArr2;
        byte[] bArr4 = bArr;
        int i10 = 0;
        while (length - i10 > 16) {
            for (int i11 = 0; i11 < 16; i11++) {
                bArr3[i11] = (byte) (bArr3[i11] ^ data[(offset + i10) + i11]);
            }
            ecb.doFinal(bArr3, 0, 16, bArr4);
            i10 += 16;
            byte[] bArr5 = bArr3;
            bArr3 = bArr4;
            bArr4 = bArr5;
        }
        g(bArr3, f(data, i10 + offset, offset + length));
        ecb.doFinal(bArr3, 0, 16, bArr4);
        return bArr4;
    }

    private byte[] f(final byte[] data, int lastBlockFrom, int lastBlockTo) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(data, lastBlockFrom, lastBlockTo);
        if (bArrCopyOfRange.length == 16) {
            g(bArrCopyOfRange, this.f87774a);
            return bArrCopyOfRange;
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f87775b, 16);
        for (int i10 = 0; i10 < bArrCopyOfRange.length; i10++) {
            bArrCopyOf[i10] = (byte) (bArrCopyOf[i10] ^ bArrCopyOfRange[i10]);
        }
        bArrCopyOf[bArrCopyOfRange.length] = (byte) (bArrCopyOf[bArrCopyOfRange.length] ^ 128);
        return bArrCopyOf;
    }

    private static void g(final byte[] x10, final byte[] y10) {
        int length = x10.length;
        for (int i10 = 0; i10 < length; i10++) {
            x10[i10] = (byte) (x10[i10] ^ y10[i10]);
        }
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        int length = plaintext.length;
        byte[] bArr = this.f87776c;
        int length2 = Integer.MAX_VALUE - bArr.length;
        int i10 = this.f87778e;
        if (length > (length2 - i10) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + i10 + plaintext.length + 16);
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(this.f87778e);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.f87776c.length, this.f87778e);
        Cipher cipher = f87769g.get();
        cipher.init(1, this.f87777d);
        byte[] bArrE = e(cipher, 0, bArrD, 0, bArrD.length);
        byte[] bArr2 = associatedData == null ? new byte[0] : associatedData;
        byte[] bArrE2 = e(cipher, 1, bArr2, 0, bArr2.length);
        Cipher cipher2 = f87770h.get();
        cipher2.init(1, this.f87777d, new IvParameterSpec(bArrE));
        cipher2.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.f87776c.length + this.f87778e);
        byte[] bArrE3 = e(cipher, 2, bArrCopyOf, this.f87776c.length + this.f87778e, plaintext.length);
        int length3 = this.f87776c.length + plaintext.length + this.f87778e;
        for (int i11 = 0; i11 < 16; i11++) {
            bArrCopyOf[length3 + i11] = (byte) ((bArrE2[i11] ^ bArrE[i11]) ^ bArrE3[i11]);
        }
        return bArrCopyOf;
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        int length = ciphertext.length;
        byte[] bArr = this.f87776c;
        int length2 = ((length - bArr.length) - this.f87778e) - 16;
        if (length2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = f87769g.get();
        cipher.init(1, this.f87777d);
        byte[] bArrE = e(cipher, 0, ciphertext, this.f87776c.length, this.f87778e);
        byte[] bArr2 = associatedData == null ? new byte[0] : associatedData;
        byte[] bArrE2 = e(cipher, 1, bArr2, 0, bArr2.length);
        byte[] bArrE3 = e(cipher, 2, ciphertext, this.f87776c.length + this.f87778e, length2);
        int length3 = ciphertext.length - 16;
        byte b10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            b10 = (byte) (b10 | (((ciphertext[length3 + i10] ^ bArrE2[i10]) ^ bArrE[i10]) ^ bArrE3[i10]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f87770h.get();
        cipher2.init(1, this.f87777d, new IvParameterSpec(bArrE));
        return cipher2.doFinal(ciphertext, this.f87776c.length + this.f87778e, length2);
    }

    public c(final byte[] key, int ivSizeInBytes) throws GeneralSecurityException {
        this(key, ivSizeInBytes, new byte[0]);
    }
}