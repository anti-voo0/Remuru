package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class d extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f4721b;

    d(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f4720a = outputStream;
        this.f4721b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.f4721b = byteOrder;
    }

    public void b(int i10) throws IOException {
        this.f4720a.write(i10);
    }

    public void c(int i10) throws IOException {
        ByteOrder byteOrder = this.f4721b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f4720a.write(i10 & 255);
            this.f4720a.write((i10 >>> 8) & 255);
            this.f4720a.write((i10 >>> 16) & 255);
            this.f4720a.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f4720a.write((i10 >>> 24) & 255);
            this.f4720a.write((i10 >>> 16) & 255);
            this.f4720a.write((i10 >>> 8) & 255);
            this.f4720a.write(i10 & 255);
        }
    }

    public void d(short s10) throws IOException {
        ByteOrder byteOrder = this.f4721b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f4720a.write(s10 & 255);
            this.f4720a.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f4720a.write((s10 >>> 8) & 255);
            this.f4720a.write(s10 & 255);
        }
    }

    public void e(long j10) throws IOException {
        c((int) j10);
    }

    public void f(int i10) throws IOException {
        d((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f4720a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f4720a.write(bArr, i10, i11);
    }
}