package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractStreamingHasher.java */
/* JADX INFO: loaded from: classes4.dex */
@k
abstract class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f84015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84017c;

    protected f(int chunkSize, int bufferSize) {
        com.google.common.base.j0.d(bufferSize % chunkSize == 0);
        this.f84015a = ByteBuffer.allocate(bufferSize + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f84016b = bufferSize;
        this.f84017c = chunkSize;
    }

    private void q() {
        this.f84015a.flip();
        while (this.f84015a.remaining() >= this.f84017c) {
            s(this.f84015a);
        }
        this.f84015a.compact();
    }

    private void r() {
        if (this.f84015a.remaining() < 8) {
            q();
        }
    }

    @y5.a
    private r u(ByteBuffer readBuffer) {
        if (readBuffer.remaining() <= this.f84015a.remaining()) {
            this.f84015a.put(readBuffer);
            r();
            return this;
        }
        int iPosition = this.f84016b - this.f84015a.position();
        for (int i10 = 0; i10 < iPosition; i10++) {
            this.f84015a.put(readBuffer.get());
        }
        q();
        while (readBuffer.remaining() >= this.f84017c) {
            s(readBuffer);
        }
        this.f84015a.put(readBuffer);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 b(int i10) {
        b(i10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 c(long l10) {
        c(l10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 e(short s10) {
        e(s10);
        return this;
    }

    @Override // com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 g(byte b10) {
        g(b10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 i(char c10) {
        i(c10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 k(byte[] bytes, int off, int len) {
        k(bytes, off, len);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public /* bridge */ /* synthetic */ i0 l(ByteBuffer readBuffer) {
        l(readBuffer);
        return this;
    }

    @Override // com.google.common.hash.r
    public final p n() {
        q();
        this.f84015a.flip();
        if (this.f84015a.remaining() > 0) {
            t(this.f84015a);
            ByteBuffer byteBuffer = this.f84015a;
            byteBuffer.position(byteBuffer.limit());
        }
        return p();
    }

    protected abstract p p();

    protected abstract void s(ByteBuffer bb2);

    protected void t(ByteBuffer bb2) {
        bb2.position(bb2.limit());
        bb2.limit(this.f84017c + 7);
        while (true) {
            int iPosition = bb2.position();
            int i10 = this.f84017c;
            if (iPosition >= i10) {
                bb2.limit(i10);
                bb2.flip();
                s(bb2);
                return;
            }
            bb2.putLong(0L);
        }
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r b(int i10) {
        this.f84015a.putInt(i10);
        r();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r c(long l10) {
        this.f84015a.putLong(l10);
        r();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r e(short s10) {
        this.f84015a.putShort(s10);
        r();
        return this;
    }

    @Override // com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r g(byte b10) {
        this.f84015a.put(b10);
        r();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r i(char c10) {
        this.f84015a.putChar(c10);
        r();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r k(byte[] bytes, int off, int len) {
        u(ByteBuffer.wrap(bytes, off, len).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public final r l(ByteBuffer readBuffer) {
        ByteOrder byteOrderOrder = readBuffer.order();
        try {
            readBuffer.order(ByteOrder.LITTLE_ENDIAN);
            u(readBuffer);
            return this;
        } finally {
            readBuffer.order(byteOrderOrder);
        }
    }

    protected f(int chunkSize) {
        this(chunkSize, chunkSize);
    }
}