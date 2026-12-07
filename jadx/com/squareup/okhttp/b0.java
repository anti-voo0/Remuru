package com.squareup.okhttp;

import androidx.collection.n3;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ResponseBody.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Reader f94644a;

    /* JADX INFO: compiled from: ResponseBody.java */
    static class a extends b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f94645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f94646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ okio.n f94647d;

        a(u uVar, long j10, okio.n nVar) {
            this.f94645b = uVar;
            this.f94646c = j10;
            this.f94647d = nVar;
        }

        @Override // com.squareup.okhttp.b0
        public long e() {
            return this.f94646c;
        }

        @Override // com.squareup.okhttp.b0
        public u f() {
            return this.f94645b;
        }

        @Override // com.squareup.okhttp.b0
        public okio.n source() {
            return this.f94647d;
        }
    }

    private Charset d() {
        u uVarF = f();
        return uVarF != null ? uVarF.b(com.squareup.okhttp.internal.j.f95172c) : com.squareup.okhttp.internal.j.f95172c;
    }

    public static b0 g(u uVar, long j10, okio.n nVar) {
        if (nVar != null) {
            return new a(uVar, j10, nVar);
        }
        throw new NullPointerException("source == null");
    }

    public static b0 h(u uVar, String str) {
        Charset charset = com.squareup.okhttp.internal.j.f95172c;
        if (uVar != null) {
            Charset charsetA = uVar.a();
            if (charsetA == null) {
                uVar = u.c(uVar + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        okio.l lVar = new okio.l();
        lVar.S0(str, charset);
        return g(uVar, lVar.size(), lVar);
    }

    public static b0 i(u uVar, byte[] bArr) {
        okio.l lVar = new okio.l();
        lVar.n0(bArr);
        return g(uVar, bArr.length, lVar);
    }

    public final InputStream a() throws IOException {
        return source().r0();
    }

    public final byte[] b() throws IOException {
        long jE = e();
        if (jE > n3.f6103c) {
            throw new IOException(androidx.camera.camera2.internal.u.a("Cannot buffer entire body for content length: ", jE));
        }
        okio.n nVarSource = source();
        try {
            byte[] bArrL1 = nVarSource.L1();
            com.squareup.okhttp.internal.j.c(nVarSource);
            if (jE == -1 || jE == bArrL1.length) {
                return bArrL1;
            }
            throw new IOException("Content-Length and stream length disagree");
        } catch (Throwable th) {
            com.squareup.okhttp.internal.j.c(nVarSource);
            throw th;
        }
    }

    public final Reader c() throws IOException {
        Reader reader = this.f94644a;
        if (reader != null) {
            return reader;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(a(), d());
        this.f94644a = inputStreamReader;
        return inputStreamReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        source().close();
    }

    public abstract long e() throws IOException;

    public abstract u f();

    public final String k() throws IOException {
        return new String(b(), d().name());
    }

    public abstract okio.n source() throws IOException;
}