package com.google.common.hash;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: HashingOutputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@com.google.common.annotations.a
public final class u extends FilterOutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f84141a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(q hashFunction, OutputStream out) {
        super(out);
        out.getClass();
        r rVarI = hashFunction.i();
        rVarI.getClass();
        this.f84141a = rVarI;
    }

    public p a() {
        return this.f84141a.n();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int b10) throws IOException {
        this.f84141a.g((byte) b10);
        ((FilterOutputStream) this).out.write(b10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bytes, int off, int len) throws IOException {
        this.f84141a.k(bytes, off, len);
        ((FilterOutputStream) this).out.write(bytes, off, len);
    }
}