package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BrokenOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IOException f116291a;

    public a(IOException iOException) {
        this.f116291a = iOException;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.f116291a;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        throw this.f116291a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        throw this.f116291a;
    }

    public a() {
        this(new IOException("Broken output stream"));
    }
}