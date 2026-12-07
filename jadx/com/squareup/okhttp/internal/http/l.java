package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.b0;
import com.squareup.okhttp.r;
import com.squareup.okhttp.u;

/* JADX INFO: compiled from: RealResponseBody.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f95129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okio.n f95130c;

    public l(r rVar, okio.n nVar) {
        this.f95129b = rVar;
        this.f95130c = nVar;
    }

    @Override // com.squareup.okhttp.b0
    public long e() {
        return k.c(this.f95129b);
    }

    @Override // com.squareup.okhttp.b0
    public u f() {
        String strA = this.f95129b.a("Content-Type");
        if (strA != null) {
            return u.c(strA);
        }
        return null;
    }

    @Override // com.squareup.okhttp.b0
    public okio.n source() {
        return this.f95130c;
    }
}