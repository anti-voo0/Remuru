package androidx.media3.common.util;

import androidx.camera.camera2.internal.o3;
import com.google.common.collect.y6;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ParsableByteArray.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@y5.b
public final class s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49008d = 1114112;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f49009e = {StringUtil.CARRIAGE_RETURN, '\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f49010f = {'\n'};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final y6<Charset> f49011g = y6.T(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicBoolean f49012h = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f49013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f49014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f49015c;

    public s0() {
        this.f49013a = r1.f48988f;
    }

    private static int c(int i10, int i11, int i12, int i13) {
        byte b10 = (byte) i12;
        return com.google.common.primitives.l.l((byte) 0, com.google.common.primitives.u.a(((i10 & 7) << 2) | ((i11 & 48) >> 4)), com.google.common.primitives.u.a(((((byte) i11) & com.google.common.base.c.f81826q) << 4) | ((b10 & 60) >> 2)), com.google.common.primitives.u.a(((b10 & 3) << 6) | (((byte) i13) & okio.h1.f115764a)));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int e(Charset charset) {
        int i10;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f49014b;
        while (true) {
            int i12 = this.f49015c;
            if (i11 >= i12 - (i10 - 1)) {
                return i12;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && r1.r1(this.f49013a[i11])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f49013a;
                if (bArr[i11] == 0 && r1.r1(bArr[i11 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    byte[] bArr2 = this.f49013a;
                    if (bArr2[i11 + 1] == 0 && r1.r1(bArr2[i11])) {
                        break;
                    }
                }
                i11 += i10;
            }
        }
        return i11;
    }

    private static int h(Charset charset) {
        com.google.common.base.j0.u(f49011g.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private static boolean i(byte b10) {
        return (b10 & 192) == 128;
    }

    private void k(int i10) {
        if (!f49012h.get() || a() >= i10) {
            return;
        }
        StringBuilder sbA = o3.a("bytesNeeded= ", i10, ", bytesLeft=");
        sbA.append(a());
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @androidx.annotation.m1
    public static void k0(boolean z10) {
        f49012h.set(z10);
    }

    private char m(ByteOrder byteOrder, int i10) {
        k(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f49013a;
            int i11 = this.f49014b;
            return com.google.common.primitives.c.l(bArr[i11 + i10], bArr[i11 + i10 + 1]);
        }
        byte[] bArr2 = this.f49013a;
        int i12 = this.f49014b;
        return com.google.common.primitives.c.l(bArr2[i12 + i10 + 1], bArr2[i12 + i10]);
    }

    private void n0(Charset charset) {
        if (x(charset, f49009e) == '\r') {
            x(charset, f49010f);
        }
    }

    private int p(Charset charset) {
        int codePoint;
        int iC;
        com.google.common.base.j0.u(f49011g.contains(charset), "Unsupported charset: %s", charset);
        if (a() < h(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f49014b + ", limit=" + this.f49015c);
        }
        byte b10 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b11 = this.f49013a[this.f49014b];
            if ((b11 & 128) != 0) {
                return 0;
            }
            codePoint = b11 & 255;
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte bT = t();
            if (bT == 1) {
                iC = this.f49013a[this.f49014b] & 255;
            } else if (bT == 2) {
                byte[] bArr = this.f49013a;
                int i10 = this.f49014b;
                iC = c(0, 0, bArr[i10], bArr[i10 + 1]);
            } else if (bT == 3) {
                byte[] bArr2 = this.f49013a;
                int i11 = this.f49014b;
                iC = c(0, bArr2[i11] & com.google.common.base.c.f81826q, bArr2[i11 + 1], bArr2[i11 + 2]);
            } else {
                if (bT != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f49013a;
                int i12 = this.f49014b;
                iC = c(bArr3[i12], bArr3[i12 + 1], bArr3[i12 + 2], bArr3[i12 + 3]);
            }
            b10 = bT;
            codePoint = iC;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM = m(byteOrder, 0);
            if (!Character.isHighSurrogate(cM) || a() < 4) {
                codePoint = cM;
                b10 = 2;
            } else {
                codePoint = Character.toCodePoint(cM, m(byteOrder, 2));
                b10 = 4;
            }
        }
        return (codePoint << 8) | b10;
    }

    private byte t() {
        byte b10 = this.f49013a[this.f49014b];
        if ((b10 & 128) == 0) {
            return (byte) 1;
        }
        if ((b10 & 224) == 192 && a() >= 2 && i(this.f49013a[this.f49014b + 1])) {
            return (byte) 2;
        }
        if ((this.f49013a[this.f49014b] & 240) == 224 && a() >= 3 && i(this.f49013a[this.f49014b + 1]) && i(this.f49013a[this.f49014b + 2])) {
            return (byte) 3;
        }
        return ((this.f49013a[this.f49014b] & 248) == 240 && a() >= 4 && i(this.f49013a[this.f49014b + 1]) && i(this.f49013a[this.f49014b + 2]) && i(this.f49013a[this.f49014b + 3])) ? (byte) 4 : (byte) 0;
    }

    private char x(Charset charset, char[] cArr) {
        int iP;
        if (a() < h(charset) || (iP = p(charset)) == 0) {
            return (char) 0;
        }
        int iA = com.google.common.primitives.w.a(iP >>> 8);
        if (Character.isSupplementaryCodePoint(iA)) {
            return (char) 0;
        }
        char cE = com.google.common.primitives.c.e(iA);
        if (!com.google.common.primitives.c.i(cArr, cE)) {
            return (char) 0;
        }
        this.f49014b = com.google.common.primitives.l.e(iP & 255) + this.f49014b;
        return cE;
    }

    public float A() {
        return Float.intBitsToFloat(B());
    }

    public int B() {
        k(4);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f49014b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f49014b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public int C() {
        k(3);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f49014b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    @androidx.annotation.q0
    public String D() {
        return E(StandardCharsets.UTF_8);
    }

    @androidx.annotation.q0
    public String E(Charset charset) {
        com.google.common.base.j0.u(f49011g.contains(charset), "Unsupported charset: %s", charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            e0();
        }
        String strS = S(e(charset) - this.f49014b, charset);
        if (this.f49014b == this.f49015c) {
            return strS;
        }
        n0(charset);
        return strS;
    }

    public int F() {
        k(4);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f49014b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f49014b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public int G() {
        k(3);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f49014b = i10 + 3;
        return ((bArr[i13] & 255) << 16) | i14;
    }

    public long H() {
        k(8);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f49014b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f49014b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f49014b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f49014b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f49014b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f49014b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f49014b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public short I() {
        k(2);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = bArr[i10] & 255;
        this.f49014b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long J() {
        k(4);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f49014b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f49014b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f49014b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public int K() {
        k(3);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f49014b = i10 + 3;
        return ((bArr[i13] & 255) << 16) | i14;
    }

    public int L() {
        int iF = F();
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException(android.support.v4.media.a.a("Top bit not zero: ", iF));
    }

    public int M() {
        k(2);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = bArr[i10] & 255;
        this.f49014b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public long N() {
        k(8);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f49014b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f49014b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f49014b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f49014b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f49014b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f49014b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f49014b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    @androidx.annotation.q0
    public String O() {
        return y((char) 0);
    }

    public String P(int i10) {
        k(i10);
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f49014b;
        int i12 = (i11 + i10) - 1;
        String strX = r1.X(this.f49013a, i11, (i12 >= this.f49015c || this.f49013a[i12] != 0) ? i10 : i10 - 1);
        this.f49014b += i10;
        return strX;
    }

    public short Q() {
        k(2);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f49014b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String R(int i10) {
        return S(i10, StandardCharsets.UTF_8);
    }

    public String S(int i10, Charset charset) {
        k(i10);
        String str = new String(this.f49013a, this.f49014b, i10, charset);
        this.f49014b += i10;
        return str;
    }

    public int T() {
        return (U() << 21) | (U() << 14) | (U() << 7) | U();
    }

    public int U() {
        k(1);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        this.f49014b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int V() {
        k(4);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f49014b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f49014b = i10 + 4;
        return i13;
    }

    public long W() {
        k(4);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f49014b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f49014b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f49014b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int X() {
        k(3);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f49014b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f49014b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public int Y() {
        int iB = B();
        if (iB >= 0) {
            return iB;
        }
        throw new IllegalStateException(android.support.v4.media.a.a("Top bit not zero: ", iB));
    }

    public int Z() {
        return com.google.common.primitives.l.e(a0());
    }

    public int a() {
        return Math.max(this.f49015c - this.f49014b, 0);
    }

    public long a0() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f49014b == this.f49015c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jU = U();
            j10 |= (127 & jU) << (i10 * 7);
            if ((jU & 128) == 0) {
                return j10;
            }
        }
        return j10;
    }

    public int b() {
        return this.f49013a.length;
    }

    public long b0() {
        long jN = N();
        if (jN >= 0) {
            return jN;
        }
        throw new IllegalStateException(androidx.camera.camera2.internal.u.a("Top bit not zero: ", jN));
    }

    public int c0() {
        k(2);
        byte[] bArr = this.f49013a;
        int i10 = this.f49014b;
        int i11 = i10 + 1;
        this.f49014b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f49014b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public void d(int i10) {
        byte[] bArr = this.f49013a;
        if (i10 > bArr.length) {
            this.f49013a = Arrays.copyOf(bArr, i10);
        }
    }

    public long d0() {
        int i10;
        k(1);
        long j10 = this.f49013a[this.f49014b];
        int i11 = 7;
        while (true) {
            if (i11 < 0) {
                break;
            }
            int i12 = 1 << i11;
            if ((((long) i12) & j10) != 0) {
                i11--;
            } else if (i11 < 6) {
                j10 &= (long) (i12 - 1);
                i10 = 7 - i11;
            } else if (i11 == 7) {
                i10 = 1;
            }
        }
        i10 = 0;
        if (i10 == 0) {
            throw new NumberFormatException(androidx.camera.camera2.internal.u.a("Invalid UTF-8 sequence first byte: ", j10));
        }
        k(i10);
        for (int i13 = 1; i13 < i10; i13++) {
            byte b10 = this.f49013a[this.f49014b + i13];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException(androidx.camera.camera2.internal.u.a("Invalid UTF-8 sequence continuation byte: ", j10));
            }
            j10 = (j10 << 6) | ((long) (b10 & okio.h1.f115764a));
        }
        this.f49014b += i10;
        return j10;
    }

    @androidx.annotation.q0
    public Charset e0() {
        if (a() >= 3) {
            byte[] bArr = this.f49013a;
            int i10 = this.f49014b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f49014b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f49013a;
        int i11 = this.f49014b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f49014b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f49014b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public byte[] f() {
        return this.f49013a;
    }

    public void f0(int i10) {
        byte[] bArr = this.f49013a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        h0(bArr, i10);
    }

    public int g() {
        return this.f49014b;
    }

    public void g0(byte[] bArr) {
        h0(bArr, bArr.length);
    }

    public void h0(byte[] bArr, int i10) {
        this.f49013a = bArr;
        this.f49015c = i10;
        this.f49014b = 0;
    }

    public void i0(int i10) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= this.f49013a.length);
        this.f49015c = i10;
    }

    public int j() {
        return this.f49015c;
    }

    public void j0(int i10) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= this.f49015c);
        this.f49014b = i10;
    }

    public char l() {
        return m(ByteOrder.BIG_ENDIAN, 0);
    }

    public void l0(int i10) {
        j0(this.f49014b + i10);
    }

    public void m0() {
        while ((U() & 128) != 0) {
        }
    }

    @Deprecated
    public char n(Charset charset) {
        int iR;
        com.google.common.base.j0.u(f49011g.contains(charset), "Unsupported charset: %s", charset);
        if (a() == 0) {
            return (char) 0;
        }
        if (charset.equals(StandardCharsets.US_ASCII)) {
            iR = r();
        } else {
            if (!charset.equals(StandardCharsets.UTF_8)) {
                if (a() < 2) {
                    return (char) 0;
                }
                return m(charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN, 0);
            }
            if ((this.f49013a[this.f49014b] & 128) != 0) {
                return (char) 0;
            }
            iR = r();
        }
        return (char) iR;
    }

    public int o(Charset charset) {
        return p(charset) != 0 ? com.google.common.primitives.l.e(r3 >>> 8) : f49008d;
    }

    public int q() {
        if (a() >= 4) {
            int iB = B();
            this.f49014b -= 4;
            return iB;
        }
        throw new IndexOutOfBoundsException("position=" + this.f49014b + ", limit=" + this.f49015c);
    }

    public int r() {
        k(1);
        return this.f49013a[this.f49014b] & 255;
    }

    public int s() {
        if (a() >= 3) {
            int iX = X();
            this.f49014b -= 3;
            return iX;
        }
        throw new IndexOutOfBoundsException("position=" + this.f49014b + ", limit=" + this.f49015c);
    }

    public void u(r0 r0Var, int i10) {
        w(r0Var.f48979a, 0, i10);
        r0Var.q(0);
    }

    public void v(ByteBuffer byteBuffer, int i10) {
        k(i10);
        byteBuffer.put(this.f49013a, this.f49014b, i10);
        this.f49014b += i10;
    }

    public void w(byte[] bArr, int i10, int i11) {
        k(i11);
        System.arraycopy(this.f49013a, this.f49014b, bArr, i10, i11);
        this.f49014b += i11;
    }

    @androidx.annotation.q0
    public String y(char c10) {
        if (a() == 0) {
            return null;
        }
        int i10 = this.f49014b;
        while (i10 < this.f49015c && this.f49013a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f49013a;
        int i11 = this.f49014b;
        String strX = r1.X(bArr, i11, i10 - i11);
        this.f49014b = i10;
        if (i10 < this.f49015c) {
            this.f49014b = i10 + 1;
        }
        return strX;
    }

    public double z() {
        return Double.longBitsToDouble(N());
    }

    public s0(int i10) {
        this.f49013a = new byte[i10];
        this.f49015c = i10;
    }

    public s0(byte[] bArr) {
        this.f49013a = bArr;
        this.f49015c = bArr.length;
    }

    public s0(byte[] bArr, int i10) {
        this.f49013a = bArr;
        this.f49015c = i10;
    }
}