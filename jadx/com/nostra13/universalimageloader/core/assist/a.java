package com.nostra13.universalimageloader.core.assist;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f93112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93113b;

    public a(InputStream inputStream, int i10) {
        this.f93112a = inputStream;
        this.f93113b = i10;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f93113b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f93112a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f93112a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f93112a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.f93112a.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f93112a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        return this.f93112a.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return this.f93112a.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f93112a.read(bArr, i10, i11);
    }
}