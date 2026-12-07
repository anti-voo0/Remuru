package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: TeeOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class p extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected OutputStream f116316a;

    public p(OutputStream outputStream, OutputStream outputStream2) {
        super(outputStream);
        this.f116316a = outputStream2;
    }

    @Override // org.apache.commons.io.output.l, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            this.f116316a.close();
        }
    }

    @Override // org.apache.commons.io.output.l, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        super.flush();
        this.f116316a.flush();
    }

    @Override // org.apache.commons.io.output.l, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr) throws IOException {
        super.write(bArr);
        this.f116316a.write(bArr);
    }

    @Override // org.apache.commons.io.output.l, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i10, int i11) throws IOException {
        super.write(bArr, i10, i11);
        this.f116316a.write(bArr, i10, i11);
    }

    @Override // org.apache.commons.io.output.l, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int i10) throws IOException {
        super.write(i10);
        this.f116316a.write(i10);
    }
}