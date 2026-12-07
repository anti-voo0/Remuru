package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteBufferReadWriteBuf.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f45513a;

    public d(ByteBuffer byteBuffer) {
        this.f45513a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void a(float f10) {
        this.f45513a.putFloat(f10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void b(int i10) {
        this.f45513a.putInt(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void c(long j10) {
        this.f45513a.putLong(j10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void d(double d10) {
        this.f45513a.putDouble(d10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void e(short s10) {
        this.f45513a.putShort(s10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void f(boolean z10) {
        this.f45513a.put(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public boolean g(int i10) {
        return i10 <= this.f45513a.limit();
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte get(int i10) {
        return this.f45513a.get(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public boolean getBoolean(int i10) {
        return get(i10) != 0;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public double getDouble(int i10) {
        return this.f45513a.getDouble(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public float getFloat(int i10) {
        return this.f45513a.getFloat(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public int getInt(int i10) {
        return this.f45513a.getInt(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public long getLong(int i10) {
        return this.f45513a.getLong(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public short getShort(int i10) {
        return this.f45513a.getShort(i10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void h(int i10, boolean z10) {
        i(i10, z10 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void i(int i10, byte b10) {
        g(i10 + 1);
        this.f45513a.put(i10, b10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public int j() {
        return this.f45513a.position();
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void k(byte b10) {
        this.f45513a.put(b10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void l(int i10, byte[] bArr, int i11, int i12) {
        g((i12 - i11) + i10);
        int iPosition = this.f45513a.position();
        this.f45513a.position(i10);
        this.f45513a.put(bArr, i11, i12);
        this.f45513a.position(iPosition);
    }

    @Override // androidx.emoji2.text.flatbuffer.q, androidx.emoji2.text.flatbuffer.p
    public int limit() {
        return this.f45513a.limit();
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public String m(int i10, int i11) {
        return z.h(this.f45513a, i10, i11);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void n(int i10, short s10) {
        g(i10 + 2);
        this.f45513a.putShort(i10, s10);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte[] o() {
        return this.f45513a.array();
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void p(int i10, int i11) {
        g(i10 + 4);
        this.f45513a.putInt(i10, i11);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void q(byte[] bArr, int i10, int i11) {
        this.f45513a.put(bArr, i10, i11);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void r(int i10, float f10) {
        g(i10 + 4);
        this.f45513a.putFloat(i10, f10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void u(int i10, double d10) {
        g(i10 + 8);
        this.f45513a.putDouble(i10, d10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void v(int i10, long j10) {
        g(i10 + 8);
        this.f45513a.putLong(i10, j10);
    }
}