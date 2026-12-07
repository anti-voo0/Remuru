package com.loc;

import android.content.Context;

/* JADX INFO: compiled from: WiFiUplateStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cr extends cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f91888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f91889b = false;

    public cr(Context context) {
        this.f91888a = context;
    }

    @Override // com.loc.cq
    protected final boolean a() {
        return p.j(this.f91888a) == 1 || this.f91889b;
    }
}