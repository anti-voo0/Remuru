package com.qiniu.android.http.request.httpclient;

import java.io.IOException;
import java.util.Arrays;
import okhttp3.e0;
import okhttp3.x;
import okio.m;

/* JADX INFO: compiled from: ByteBody.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f93927d = 16384;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f93928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f93929c;

    public a(x xVar, byte[] bArr) {
        this.f93928b = xVar;
        this.f93929c = bArr;
    }

    private e0 s(int i10, int i11) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f93929c, i10, i11 + i10);
        return e0.f114707a.f(b(), bArrCopyOfRange);
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        return this.f93929c.length;
    }

    @Override // okhttp3.e0
    public x b() {
        return this.f93928b;
    }

    @Override // okhttp3.e0
    public void r(m mVar) throws IOException {
        int i10 = 0;
        int iMin = 16384;
        while (true) {
            byte[] bArr = this.f93929c;
            if (i10 >= bArr.length) {
                return;
            }
            iMin = Math.min(iMin, bArr.length - i10);
            s(i10, iMin).r(mVar);
            mVar.flush();
            i10 += iMin;
        }
    }
}