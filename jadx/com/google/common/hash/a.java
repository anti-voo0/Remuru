package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractByteHasher.java */
/* JADX INFO: loaded from: classes4.dex */
@k
abstract class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f83988a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    a() {
    }

    @y5.a
    private r p(int bytes) {
        try {
            t(this.f83988a.array(), 0, bytes);
            return this;
        } finally {
            this.f83988a.clear();
        }
    }

    protected abstract void q(byte b10);

    protected void r(ByteBuffer b10) {
        if (b10.hasArray()) {
            t(b10.array(), b10.position() + b10.arrayOffset(), b10.remaining());
            b10.position(b10.limit());
            return;
        }
        for (int iRemaining = b10.remaining(); iRemaining > 0; iRemaining--) {
            q(b10.get());
        }
    }

    protected void s(byte[] b10) {
        t(b10, 0, b10.length);
    }

    protected void t(byte[] b10, int off, int len) {
        for (int i10 = off; i10 < off + len; i10++) {
            q(b10[i10]);
        }
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r b(int i10) {
        this.f83988a.putInt(i10);
        p(4);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r c(long l10) {
        this.f83988a.putLong(l10);
        p(8);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r e(short s10) {
        this.f83988a.putShort(s10);
        p(2);
        return this;
    }

    @Override // com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r g(byte b10) {
        q(b10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r h(byte[] bytes) {
        bytes.getClass();
        s(bytes);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r i(char c10) {
        this.f83988a.putChar(c10);
        p(2);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r k(byte[] bytes, int off, int len) {
        com.google.common.base.j0.f0(off, off + len, bytes.length);
        t(bytes, off, len);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.r, com.google.common.hash.i0
    @y5.a
    public r l(ByteBuffer bytes) {
        r(bytes);
        return this;
    }
}