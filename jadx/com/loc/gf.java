package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Arrays;

/* JADX INFO: compiled from: FlatBufferBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public class gf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f92531c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ boolean f92532p = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ByteBuffer f92533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f92534b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f92535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f92536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f92537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f92538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f92539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f92540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[] f92541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f92542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f92543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f92544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharsetEncoder f92545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ByteBuffer f92546o;

    private gf() {
        this.f92535d = 1;
        this.f92536e = null;
        this.f92537f = 0;
        this.f92538g = false;
        this.f92539h = false;
        this.f92541j = new int[16];
        this.f92542k = 0;
        this.f92543l = 0;
        this.f92544m = false;
        this.f92545n = f92531c.newEncoder();
        this.f92534b = 1024;
        this.f92533a = d(1024);
    }

    private int c(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        a((byte) 0);
        a(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f92533a;
        int i10 = this.f92534b - iRemaining;
        this.f92534b = i10;
        byteBuffer2.position(i10);
        this.f92533a.put(byteBuffer);
        return a();
    }

    private int d() {
        return this.f92533a.capacity() - this.f92534b;
    }

    private void e() {
        if (!this.f92539h) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    private void f() {
        if (this.f92538g) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    private void g(int i10) {
        c(4, 0);
        f(i10);
    }

    private void h(int i10) {
        this.f92536e[i10] = d();
    }

    public final int a() {
        if (!this.f92538g) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f92538g = false;
        f(this.f92543l);
        return d();
    }

    public final int b() {
        int i10;
        int i11;
        if (this.f92536e == null || !this.f92538g) {
            throw new AssertionError("FlatBuffers: endObject called without startObject");
        }
        g(0);
        int iD = d();
        for (int i12 = this.f92537f - 1; i12 >= 0; i12--) {
            int i13 = this.f92536e[i12];
            b((short) (i13 != 0 ? iD - i13 : 0));
        }
        b((short) (iD - this.f92540i));
        b((short) ((this.f92537f + 2) * 2));
        int i14 = 0;
        loop1: while (true) {
            if (i14 >= this.f92542k) {
                i10 = 0;
                break;
            }
            int iCapacity = this.f92533a.capacity() - this.f92541j[i14];
            int i15 = this.f92534b;
            short s10 = this.f92533a.getShort(iCapacity);
            if (s10 == this.f92533a.getShort(i15)) {
                for (2; i11 < s10; i11 + 2) {
                    i11 = this.f92533a.getShort(iCapacity + i11) == this.f92533a.getShort(i15 + i11) ? i11 + 2 : 2;
                }
                i10 = this.f92541j[i14];
                break loop1;
            }
            i14++;
        }
        if (i10 != 0) {
            int iCapacity2 = this.f92533a.capacity() - iD;
            this.f92534b = iCapacity2;
            this.f92533a.putInt(iCapacity2, i10 - iD);
        } else {
            int i16 = this.f92542k;
            int[] iArr = this.f92541j;
            if (i16 == iArr.length) {
                this.f92541j = Arrays.copyOf(iArr, i16 * 2);
            }
            int[] iArr2 = this.f92541j;
            int i17 = this.f92542k;
            this.f92542k = i17 + 1;
            iArr2[i17] = d();
            ByteBuffer byteBuffer = this.f92533a;
            byteBuffer.putInt(byteBuffer.capacity() - iD, d() - iD);
        }
        this.f92538g = false;
        return iD;
    }

    public gf(ByteBuffer byteBuffer) {
        this.f92535d = 1;
        this.f92536e = null;
        this.f92537f = 0;
        this.f92538g = false;
        this.f92539h = false;
        this.f92541j = new int[16];
        this.f92542k = 0;
        this.f92543l = 0;
        this.f92544m = false;
        this.f92545n = f92531c.newEncoder();
        a(byteBuffer);
    }

    private static ByteBuffer b(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i10 = iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferD = d(i10);
        byteBufferD.position(i10 - iCapacity);
        byteBufferD.put(byteBuffer);
        return byteBufferD;
    }

    private static ByteBuffer d(int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferAllocate;
    }

    private void e(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBuffer = this.f92533a;
            int i12 = this.f92534b - 1;
            this.f92534b = i12;
            byteBuffer.put(i12, (byte) 0);
        }
    }

    private void f(int i10) {
        ByteBuffer byteBuffer = this.f92533a;
        int i11 = this.f92534b - 4;
        this.f92534b = i11;
        byteBuffer.putInt(i11, i10);
    }

    public int a(CharSequence charSequence) {
        int iMaxBytesPerChar = (int) (this.f92545n.maxBytesPerChar() * charSequence.length());
        ByteBuffer byteBuffer = this.f92546o;
        if (byteBuffer == null || byteBuffer.capacity() < iMaxBytesPerChar) {
            this.f92546o = ByteBuffer.allocate(Math.max(128, iMaxBytesPerChar));
        }
        this.f92546o.clear();
        CoderResult coderResultEncode = this.f92545n.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), this.f92546o, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e10) {
                throw new Error(e10);
            }
        }
        this.f92546o.flip();
        return c(this.f92546o);
    }

    public final void c(int i10) {
        c(this.f92535d, 4);
        a(i10);
        this.f92533a.position(this.f92534b);
        this.f92539h = true;
    }

    private void b(byte b10) {
        ByteBuffer byteBuffer = this.f92533a;
        int i10 = this.f92534b - 1;
        this.f92534b = i10;
        byteBuffer.put(i10, b10);
    }

    private void c(int i10, int i11) {
        if (i10 > this.f92535d) {
            this.f92535d = i10;
        }
        int i12 = ((~((this.f92533a.capacity() - this.f92534b) + i11)) + 1) & (i10 - 1);
        while (this.f92534b < i12 + i10 + i11) {
            int iCapacity = this.f92533a.capacity();
            ByteBuffer byteBufferB = b(this.f92533a);
            this.f92533a = byteBufferB;
            this.f92534b = (byteBufferB.capacity() - iCapacity) + this.f92534b;
        }
        e(i12);
    }

    private byte[] d(int i10, int i11) {
        e();
        byte[] bArr = new byte[i11];
        this.f92533a.position(i10);
        this.f92533a.get(bArr);
        return bArr;
    }

    public final gf a(ByteBuffer byteBuffer) {
        this.f92533a = byteBuffer;
        byteBuffer.clear();
        this.f92533a.order(ByteOrder.LITTLE_ENDIAN);
        this.f92535d = 1;
        this.f92534b = this.f92533a.capacity();
        this.f92537f = 0;
        this.f92538g = false;
        this.f92539h = false;
        this.f92540i = 0;
        this.f92542k = 0;
        this.f92543l = 0;
        return this;
    }

    private void c(boolean z10) {
        c(1, 0);
        b(z10);
    }

    public final void a(byte b10) {
        c(1, 0);
        b(b10);
    }

    public final void b(int i10) {
        f();
        int[] iArr = this.f92536e;
        if (iArr == null || iArr.length < i10) {
            this.f92536e = new int[i10];
        }
        this.f92537f = i10;
        Arrays.fill(this.f92536e, 0, i10, 0);
        this.f92538g = true;
        this.f92540i = d();
    }

    public final void a(int i10) {
        c(4, 0);
        if (!f92532p && i10 > d()) {
            throw new AssertionError();
        }
        f((d() - i10) + 4);
    }

    public final void b(int i10, int i11) {
        if (this.f92544m || i11 != 0) {
            a(i11);
            h(i10);
        }
    }

    public final byte[] c() {
        return d(this.f92534b, this.f92533a.capacity() - this.f92534b);
    }

    private void b(long j10) {
        c(8, 0);
        a(j10);
    }

    public final void a(int i10, byte b10) {
        if (this.f92544m || b10 != 0) {
            a(b10);
            h(i10);
        }
    }

    private void b(short s10) {
        c(2, 0);
        a(s10);
    }

    public final void a(int i10, int i11) {
        if (this.f92544m || i11 != 0) {
            g(i11);
            h(i10);
        }
    }

    private void b(boolean z10) {
        ByteBuffer byteBuffer = this.f92533a;
        int i10 = this.f92534b - 1;
        this.f92534b = i10;
        byteBuffer.put(i10, z10 ? (byte) 1 : (byte) 0);
    }

    public final void a(int i10, int i11, int i12) {
        f();
        this.f92543l = i11;
        int i13 = i10 * i11;
        c(4, i13);
        c(i12, i13);
        this.f92538g = true;
    }

    public final void a(int i10, long j10) {
        if (this.f92544m || j10 != 0) {
            b(j10);
            h(i10);
        }
    }

    public final void a(int i10, short s10) {
        if (this.f92544m || s10 != 0) {
            b(s10);
            h(i10);
        }
    }

    private void a(long j10) {
        ByteBuffer byteBuffer = this.f92533a;
        int i10 = this.f92534b - 8;
        this.f92534b = i10;
        byteBuffer.putLong(i10, j10);
    }

    private void a(short s10) {
        ByteBuffer byteBuffer = this.f92533a;
        int i10 = this.f92534b - 2;
        this.f92534b = i10;
        byteBuffer.putShort(i10, s10);
    }

    public final void a(boolean z10) {
        if (this.f92544m || z10) {
            c(z10);
            h(0);
        }
    }
}