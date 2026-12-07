package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: IterableByteBufferInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
class s1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f87071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f87072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87073c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f87075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f87076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f87077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f87078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f87079i;

    s1(Iterable<ByteBuffer> data) {
        this.f87071a = data.iterator();
        for (ByteBuffer byteBuffer : data) {
            this.f87073c++;
        }
        this.f87074d = -1;
        if (a()) {
            return;
        }
        this.f87072b = r1.f87003f;
        this.f87074d = 0;
        this.f87075e = 0;
        this.f87079i = 0L;
    }

    private boolean a() {
        this.f87074d++;
        if (!this.f87071a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f87071a.next();
        this.f87072b = next;
        this.f87075e = next.position();
        if (this.f87072b.hasArray()) {
            this.f87076f = true;
            this.f87077g = this.f87072b.array();
            this.f87078h = this.f87072b.arrayOffset();
        } else {
            this.f87076f = false;
            this.f87079i = s4.k(this.f87072b);
            this.f87077g = null;
        }
        return true;
    }

    private void b(int numberOfBytesRead) {
        int i10 = this.f87075e + numberOfBytesRead;
        this.f87075e = i10;
        if (i10 == this.f87072b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f87074d == this.f87073c) {
            return -1;
        }
        if (this.f87076f) {
            int i10 = this.f87077g[this.f87075e + this.f87078h] & 255;
            b(1);
            return i10;
        }
        int iA = s4.A(((long) this.f87075e) + this.f87079i) & 255;
        b(1);
        return iA;
    }

    @Override // java.io.InputStream
    public int read(byte[] output, int offset, int length) throws IOException {
        if (this.f87074d == this.f87073c) {
            return -1;
        }
        int iLimit = this.f87072b.limit();
        int i10 = this.f87075e;
        int i11 = iLimit - i10;
        if (length > i11) {
            length = i11;
        }
        if (this.f87076f) {
            System.arraycopy(this.f87077g, i10 + this.f87078h, output, offset, length);
            b(length);
            return length;
        }
        int iPosition = this.f87072b.position();
        this.f87072b.position(this.f87075e);
        this.f87072b.get(output, offset, length);
        this.f87072b.position(iPosition);
        b(length);
        return length;
    }
}