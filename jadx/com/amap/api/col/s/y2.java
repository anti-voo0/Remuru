package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: WiFiUplateStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class y2 extends x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f71626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f71627c = false;

    public y2(Context context) {
        this.f71626b = context;
    }

    @Override // com.amap.api.col.s.x2
    protected final boolean c() {
        return o0.R(this.f71626b) == 1 || this.f71627c;
    }
}