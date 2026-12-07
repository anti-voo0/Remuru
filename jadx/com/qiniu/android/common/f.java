package com.qiniu.android.common;

import com.qiniu.android.storage.t;

/* JADX INFO: compiled from: Zone.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: compiled from: Zone.java */
    public interface a {
        void a(int i10, com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar);
    }

    /* JADX INFO: compiled from: Zone.java */
    public interface b {
        void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, h hVar);
    }

    protected f() {
    }

    public abstract h a(t tVar);

    @Deprecated
    public abstract void b(t tVar, a aVar);

    public abstract void c(com.qiniu.android.storage.c cVar, t tVar, b bVar);
}