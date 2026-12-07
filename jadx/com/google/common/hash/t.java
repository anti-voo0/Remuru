package com.google.common.hash;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: HashingInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@com.google.common.annotations.a
public final class t extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f84140a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(q hashFunction, InputStream in) {
        super(in);
        in.getClass();
        r rVarI = hashFunction.i();
        rVarI.getClass();
        this.f84140a = rVarI;
    }

    public p a() {
        return this.f84140a.n();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int readlimit) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    @y5.a
    public int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        if (i10 != -1) {
            this.f84140a.g((byte) i10);
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new IOException("reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    @y5.a
    public int read(byte[] bytes, int off, int len) throws IOException {
        int i10 = ((FilterInputStream) this).in.read(bytes, off, len);
        if (i10 != -1) {
            this.f84140a.k(bytes, off, i10);
        }
        return i10;
    }
}