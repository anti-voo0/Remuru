package com.squareup.okhttp.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import okio.a1;
import okio.f1;

/* JADX INFO: compiled from: RetryableSink.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f95131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f95132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okio.l f95133c;

    public n(int i10) {
        this.f95133c = new okio.l();
        this.f95132b = i10;
    }

    @Override // okio.a1
    public f1 I() {
        return f1.f115747f;
    }

    public long a() throws IOException {
        return this.f95133c.size();
    }

    public void b(a1 a1Var) throws IOException {
        okio.l lVar = new okio.l();
        okio.l lVar2 = this.f95133c;
        lVar2.o(lVar, 0L, lVar2.size());
        a1Var.m3(lVar, lVar.size());
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f95131a) {
            return;
        }
        this.f95131a = true;
        if (this.f95133c.size() >= this.f95132b) {
            return;
        }
        throw new ProtocolException("content-length promised " + this.f95132b + " bytes, but received " + this.f95133c.size());
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // okio.a1
    public void m3(okio.l lVar, long j10) throws IOException {
        if (this.f95131a) {
            throw new IllegalStateException("closed");
        }
        com.squareup.okhttp.internal.j.a(lVar.size(), 0L, j10);
        if (this.f95132b != -1 && this.f95133c.size() > ((long) this.f95132b) - j10) {
            throw new ProtocolException(android.support.v4.media.b.a(new StringBuilder("exceeded content-length limit of "), this.f95132b, " bytes"));
        }
        this.f95133c.m3(lVar, j10);
    }

    public n() {
        this(-1);
    }
}