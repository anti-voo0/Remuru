package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
@y5.j
public final class d0 implements com.google.crypto.tink.prf.z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87798d = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f87799e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f87800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f87801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f87802c;

    /* JADX INFO: compiled from: PrfAesCmac.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return u.f88025b.a("AES/ECB/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public d0(final byte[] key) throws GeneralSecurityException {
        v0.a(key.length);
        this.f87800a = new SecretKeySpec(key, "AES");
        d();
    }

    static int b(int dataLength) {
        if (dataLength == 0) {
            return 1;
        }
        return androidx.appcompat.widget.a.a(dataLength, 1, 16, 1);
    }

    public static com.google.crypto.tink.prf.z c(com.google.crypto.tink.prf.a key) throws GeneralSecurityException {
        return new d0(key.f().e(com.google.crypto.tink.u0.a()));
    }

    private void d() throws GeneralSecurityException {
        Cipher cipherE = e();
        cipherE.init(1, this.f87800a);
        byte[] bArrB = com.google.crypto.tink.mac.internal.f.b(cipherE.doFinal(new byte[16]));
        this.f87801b = bArrB;
        this.f87802c = com.google.crypto.tink.mac.internal.f.b(bArrB);
    }

    private static Cipher e() throws GeneralSecurityException {
        if (f87798d.a()) {
            return f87799e.get();
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    private static void f(final byte[] x10, final byte[] y10, int offsetY, byte[] output) {
        for (int i10 = 0; i10 < 16; i10++) {
            output[i10] = (byte) (x10[i10] ^ y10[i10 + offsetY]);
        }
    }

    @Override // com.google.crypto.tink.prf.z
    public byte[] a(final byte[] data, int outputLength) throws GeneralSecurityException {
        if (outputLength > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherE = e();
        cipherE.init(1, this.f87800a);
        int iB = b(data.length);
        byte[] bArrH = iB * 16 == data.length ? h.h(data, (iB - 1) * 16, this.f87801b, 0, 16) : h.i(com.google.crypto.tink.mac.internal.f.a(Arrays.copyOfRange(data, (iB - 1) * 16, data.length)), this.f87802c);
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < iB - 1; i10++) {
            f(bArr, data, i10 * 16, bArr2);
            if (cipherE.doFinal(bArr2, 0, 16, bArr) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        f(bArr, bArrH, 0, bArr2);
        if (cipherE.doFinal(bArr2, 0, 16, bArr) == 16) {
            return 16 == outputLength ? bArr : Arrays.copyOf(bArr, outputLength);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}