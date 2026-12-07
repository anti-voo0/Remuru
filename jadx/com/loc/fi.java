package com.loc;

import android.net.wifi.WifiInfo;
import android.text.TextUtils;

/* JADX INFO: compiled from: WifiInfoWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WifiInfo f92315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f92316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f92317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92318d = -1;

    public fi(WifiInfo wifiInfo) {
        this.f92315a = wifiInfo;
    }

    public final String a() {
        if (this.f92317c == null) {
            this.f92317c = fg.a(this.f92315a);
        }
        return this.f92317c;
    }

    public final String b() {
        if (this.f92316b == null) {
            this.f92316b = fg.b(this.f92315a);
        }
        return this.f92316b;
    }

    public final int c() {
        if (this.f92318d == -1) {
            this.f92318d = fg.c(this.f92315a);
        }
        return this.f92318d;
    }

    public final boolean d() {
        return (this.f92315a == null || TextUtils.isEmpty(b()) || !gd.a(a())) ? false : true;
    }
}