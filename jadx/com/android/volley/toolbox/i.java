package com.android.volley.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.android.volley.n;

/* JADX INFO: compiled from: ClearCacheRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.android.volley.n<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.android.volley.e f72681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f72682b;

    public i(com.android.volley.e eVar, Runnable runnable) {
        super(0, null, null);
        this.f72681a = eVar;
        this.f72682b = runnable;
    }

    @Override // com.android.volley.n
    protected void deliverResponse(Object obj) {
    }

    @Override // com.android.volley.n
    public n.d getPriority() {
        return n.d.IMMEDIATE;
    }

    @Override // com.android.volley.n
    public boolean isCanceled() {
        this.f72681a.clear();
        if (this.f72682b == null) {
            return true;
        }
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(this.f72682b);
        return true;
    }

    @Override // com.android.volley.n
    protected com.android.volley.q<Object> parseNetworkResponse(com.android.volley.l lVar) {
        return null;
    }
}