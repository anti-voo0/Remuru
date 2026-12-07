package com.squareup.okhttp.internal;

import java.io.IOException;
import okio.a1;
import okio.l;
import okio.x;

/* JADX INFO: compiled from: FaultHidingSink.java */
/* JADX INFO: loaded from: classes7.dex */
class c extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f94783b;

    public c(a1 a1Var) {
        super(a1Var);
    }

    protected void c(IOException iOException) {
    }

    @Override // okio.x, okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f94783b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f94783b = true;
            c(e10);
        }
    }

    @Override // okio.x, okio.a1, java.io.Flushable
    public void flush() throws IOException {
        if (this.f94783b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f94783b = true;
            c(e10);
        }
    }

    @Override // okio.x, okio.a1
    public void m3(l lVar, long j10) throws IOException {
        if (this.f94783b) {
            lVar.skip(j10);
            return;
        }
        try {
            super.m3(lVar, j10);
        } catch (IOException e10) {
            this.f94783b = true;
            c(e10);
        }
    }
}