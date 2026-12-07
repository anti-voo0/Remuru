package com.qiniu.utils;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: RetryRet.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends com.qiniu.auth.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.qiniu.auth.a f94610a;

    public h(com.qiniu.auth.a aVar) {
        this.f94610a = aVar;
    }

    public static boolean f(QiniuException qiniuException) {
        int i10 = qiniuException.f94579a;
        if ((i10 / 100 == 5 && i10 != 579) || i10 == 996) {
            return false;
        }
        Exception exc = qiniuException.f94581c;
        return !(exc instanceof IOException) || (exc instanceof FileNotFoundException);
    }

    @Override // com.qiniu.auth.a, com.qiniu.utils.e
    public void a(long j10, long j11) {
        this.f94610a.a(j10, j11);
    }

    @Override // com.qiniu.auth.a, com.qiniu.utils.e
    public abstract void b(QiniuException qiniuException);

    @Override // com.qiniu.auth.a
    public void c(int i10) {
        this.f94610a.c(i10);
    }

    @Override // com.qiniu.auth.a
    public void d(Object obj) {
        this.f94610a.d(obj);
    }

    @Override // com.qiniu.auth.a
    public void e(byte[] bArr) {
        this.f94610a.e(bArr);
    }
}