package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: TeeInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class w extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f116218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f116219b;

    public w(InputStream inputStream, OutputStream outputStream, boolean z10) {
        super(inputStream);
        this.f116218a = outputStream;
        this.f116219b = z10;
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.f116219b) {
                this.f116218a.close();
            }
        }
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = super.read();
        if (i10 != -1) {
            this.f116218a.write(i10);
        }
        return i10;
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = super.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f116218a.write(bArr, i10, i12);
        }
        return i12;
    }

    public w(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, false);
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i10 = super.read(bArr);
        if (i10 != -1) {
            this.f116218a.write(bArr, 0, i10);
        }
        return i10;
    }
}