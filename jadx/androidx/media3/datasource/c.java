package androidx.media3.datasource;

import androidx.media3.common.util.r1;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesFlushingCipher.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cipher f49875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f49877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f49878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f49879e;

    public c(int i10, byte[] bArr, @androidx.annotation.q0 String str, long j10) {
        this(i10, bArr, a(str), j10);
    }

    private static long a(@androidx.annotation.q0 String str) {
        long j10 = 0;
        if (str == null) {
            return 0L;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            long jCharAt = j10 ^ ((long) str.charAt(i10));
            j10 = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j10;
    }

    private byte[] b(long j10, long j11) {
        return ByteBuffer.allocate(16).putLong(j10).putLong(j11).array();
    }

    private int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        try {
            return this.f49875a.update(bArr, i10, i11, bArr2, i12);
        } catch (ShortBufferException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i10;
        int i14 = i11;
        int i15 = i12;
        do {
            int i16 = this.f49879e;
            if (i16 <= 0) {
                int iC = c(bArr, i13, i14, bArr2, i15);
                if (i14 == iC) {
                    return;
                }
                int i17 = i14 - iC;
                int i18 = 0;
                com.google.common.base.j0.g0(i17 < this.f49876b);
                int i19 = i15 + iC;
                int i20 = this.f49876b - i17;
                this.f49879e = i20;
                com.google.common.base.j0.g0(c(this.f49877c, 0, i20, this.f49878d, 0) == this.f49876b);
                while (i18 < i17) {
                    bArr2[i19] = this.f49878d[i18];
                    i18++;
                    i19++;
                }
                return;
            }
            bArr2[i15] = (byte) (bArr[i13] ^ this.f49878d[this.f49876b - i16]);
            i15++;
            i13++;
            this.f49879e = i16 - 1;
            i14--;
        } while (i14 != 0);
    }

    public void e(byte[] bArr, int i10, int i11) {
        d(bArr, i10, i11, bArr, i10);
    }

    public c(int i10, byte[] bArr, long j10, long j11) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.f49875a = cipher;
            int blockSize = cipher.getBlockSize();
            this.f49876b = blockSize;
            this.f49877c = new byte[blockSize];
            this.f49878d = new byte[blockSize];
            long j12 = j11 / ((long) blockSize);
            int i11 = (int) (j11 % ((long) blockSize));
            cipher.init(i10, new SecretKeySpec(bArr, r1.A2(cipher.getAlgorithm(), "/")[0]), new IvParameterSpec(b(j10, j12)));
            if (i11 != 0) {
                byte[] bArr2 = new byte[i11];
                d(bArr2, 0, i11, bArr2, 0);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new RuntimeException(e10);
        }
    }
}