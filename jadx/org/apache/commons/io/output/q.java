package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ThresholdingOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class q extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f116317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f116318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f116319c;

    public q(int i10) {
        this.f116317a = i10;
    }

    protected void a(int i10) throws IOException {
        if (this.f116319c || this.f116318b + ((long) i10) <= this.f116317a) {
            return;
        }
        this.f116319c = true;
        g();
    }

    public long b() {
        return this.f116318b;
    }

    protected abstract OutputStream c() throws IOException;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } catch (IOException unused) {
        }
        c().close();
    }

    public int d() {
        return this.f116317a;
    }

    public boolean e() {
        return this.f116318b > ((long) this.f116317a);
    }

    protected void f() {
        this.f116319c = false;
        this.f116318b = 0L;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        c().flush();
    }

    protected abstract void g() throws IOException;

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        a(1);
        c().write(i10);
        this.f116318b++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        a(bArr.length);
        c().write(bArr);
        this.f116318b += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        a(i11);
        c().write(bArr, i10, i11);
        this.f116318b += (long) i11;
    }
}