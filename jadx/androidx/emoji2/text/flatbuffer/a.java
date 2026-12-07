package androidx.emoji2.text.flatbuffer;

import java.util.Arrays;

/* JADX INFO: compiled from: ArrayReadWriteBuf.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f45507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45508b;

    public a() {
        this(10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void a(float f10) {
        r(this.f45508b, f10);
        this.f45508b += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void b(int i10) {
        p(this.f45508b, i10);
        this.f45508b += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void c(long j10) {
        v(this.f45508b, j10);
        this.f45508b += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void d(double d10) {
        u(this.f45508b, d10);
        this.f45508b += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void e(short s10) {
        n(this.f45508b, s10);
        this.f45508b += 2;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void f(boolean z10) {
        h(this.f45508b, z10);
        this.f45508b++;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public boolean g(int i10) {
        byte[] bArr = this.f45507a;
        if (bArr.length > i10) {
            return true;
        }
        int length = bArr.length;
        this.f45507a = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte get(int i10) {
        return this.f45507a[i10];
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public boolean getBoolean(int i10) {
        return this.f45507a[i10] != 0;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public int getInt(int i10) {
        byte[] bArr = this.f45507a;
        return (bArr[i10] & 255) | (bArr[i10 + 3] << com.google.common.base.c.B) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 1] & 255) << 8);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public long getLong(int i10) {
        byte[] bArr = this.f45507a;
        int i11 = i10 + 6;
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i11]) & 255) << 48) | (((long) bArr[i10 + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public short getShort(int i10) {
        byte[] bArr = this.f45507a;
        return (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void h(int i10, boolean z10) {
        i(i10, z10 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void i(int i10, byte b10) {
        g(i10 + 1);
        this.f45507a[i10] = b10;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public int j() {
        return this.f45508b;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void k(byte b10) {
        i(this.f45508b, b10);
        this.f45508b++;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void l(int i10, byte[] bArr, int i11, int i12) {
        g((i12 - i11) + i10);
        System.arraycopy(bArr, i11, this.f45507a, i10, i12);
    }

    @Override // androidx.emoji2.text.flatbuffer.q, androidx.emoji2.text.flatbuffer.p
    public int limit() {
        return this.f45508b;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public String m(int i10, int i11) {
        return z.g(this.f45507a, i10, i11);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void n(int i10, short s10) {
        g(i10 + 2);
        byte[] bArr = this.f45507a;
        bArr[i10] = (byte) (s10 & 255);
        bArr[i10 + 1] = (byte) ((s10 >> 8) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte[] o() {
        return this.f45507a;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void p(int i10, int i11) {
        g(i10 + 4);
        byte[] bArr = this.f45507a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void q(byte[] bArr, int i10, int i11) {
        l(this.f45508b, bArr, i10, i11);
        this.f45508b += i11;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void r(int i10, float f10) {
        g(i10 + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        byte[] bArr = this.f45507a;
        bArr[i10] = (byte) (iFloatToRawIntBits & 255);
        bArr[i10 + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i10 + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i10 + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void u(int i10, double d10) {
        g(i10 + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10);
        int i11 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.f45507a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
        int i12 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i10 + 4] = (byte) (i12 & 255);
        bArr[i10 + 5] = (byte) ((i12 >> 8) & 255);
        bArr[i10 + 6] = (byte) ((i12 >> 16) & 255);
        bArr[i10 + 7] = (byte) ((i12 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void v(int i10, long j10) {
        g(i10 + 8);
        int i11 = (int) j10;
        byte[] bArr = this.f45507a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
        int i12 = (int) (j10 >> 32);
        bArr[i10 + 4] = (byte) (i12 & 255);
        bArr[i10 + 5] = (byte) ((i12 >> 8) & 255);
        bArr[i10 + 6] = (byte) ((i12 >> 16) & 255);
        bArr[i10 + 7] = (byte) ((i12 >> 24) & 255);
    }

    public a(int i10) {
        this(new byte[i10]);
    }

    public a(byte[] bArr) {
        this.f45507a = bArr;
        this.f45508b = 0;
    }

    public a(byte[] bArr, int i10) {
        this.f45507a = bArr;
        this.f45508b = i10;
    }
}