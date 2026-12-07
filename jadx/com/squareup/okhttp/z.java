package com.squareup.okhttp;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import okio.c1;
import okio.m0;

/* JADX INFO: compiled from: RequestBody.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class z {

    /* JADX INFO: compiled from: RequestBody.java */
    static class a extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f95315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ okio.o f95316b;

        a(u uVar, okio.o oVar) {
            this.f95315a = uVar;
            this.f95316b = oVar;
        }

        @Override // com.squareup.okhttp.z
        public long a() throws IOException {
            return this.f95316b.s();
        }

        @Override // com.squareup.okhttp.z
        public u b() {
            return this.f95315a;
        }

        @Override // com.squareup.okhttp.z
        public void h(okio.m mVar) throws IOException {
            mVar.v2(this.f95316b);
        }
    }

    /* JADX INFO: compiled from: RequestBody.java */
    static class b extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f95317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f95318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f95319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f95320d;

        b(u uVar, int i10, byte[] bArr, int i11) {
            this.f95317a = uVar;
            this.f95318b = i10;
            this.f95319c = bArr;
            this.f95320d = i11;
        }

        @Override // com.squareup.okhttp.z
        public long a() {
            return this.f95318b;
        }

        @Override // com.squareup.okhttp.z
        public u b() {
            return this.f95317a;
        }

        @Override // com.squareup.okhttp.z
        public void h(okio.m mVar) throws IOException {
            mVar.write(this.f95319c, this.f95320d, this.f95318b);
        }
    }

    /* JADX INFO: compiled from: RequestBody.java */
    static class c extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f95321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f95322b;

        c(u uVar, File file) {
            this.f95321a = uVar;
            this.f95322b = file;
        }

        @Override // com.squareup.okhttp.z
        public long a() {
            return this.f95322b.length();
        }

        @Override // com.squareup.okhttp.z
        public u b() {
            return this.f95321a;
        }

        @Override // com.squareup.okhttp.z
        public void h(okio.m mVar) throws IOException {
            c1 c1VarT = null;
            try {
                c1VarT = m0.t(this.f95322b);
                mVar.o3(c1VarT);
            } finally {
                com.squareup.okhttp.internal.j.c(c1VarT);
            }
        }
    }

    public static z c(u uVar, File file) {
        if (file != null) {
            return new c(uVar, file);
        }
        throw new NullPointerException("content == null");
    }

    public static z d(u uVar, String str) {
        Charset charset = com.squareup.okhttp.internal.j.f95172c;
        if (uVar != null) {
            Charset charsetA = uVar.a();
            if (charsetA == null) {
                uVar = u.c(uVar + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        return g(uVar, bytes, 0, bytes.length);
    }

    public static z e(u uVar, okio.o oVar) {
        return new a(uVar, oVar);
    }

    public static z f(u uVar, byte[] bArr) {
        return g(uVar, bArr, 0, bArr.length);
    }

    public static z g(u uVar, byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        com.squareup.okhttp.internal.j.a(bArr.length, i10, i11);
        return new b(uVar, i11, bArr, i10);
    }

    public long a() throws IOException {
        return -1L;
    }

    public abstract u b();

    public abstract void h(okio.m mVar) throws IOException;
}