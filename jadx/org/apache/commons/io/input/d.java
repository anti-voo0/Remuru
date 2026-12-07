package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BrokenInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IOException f116159a;

    public d(IOException iOException) {
        this.f116159a = iOException;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        throw this.f116159a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.f116159a;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        throw this.f116159a;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        throw this.f116159a;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        throw this.f116159a;
    }

    public d() {
        this(new IOException("Broken input stream"));
    }
}