package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: AdiuManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static v0 f71495c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f71497b = s0.a(u0.u("RYW1hcF9kZXZpY2VfYWRpdQ"));

    private v0(Context context) {
        this.f71496a = context.getApplicationContext();
    }

    public static v0 a(Context context) {
        if (f71495c == null) {
            synchronized (v0.class) {
                try {
                    if (f71495c == null) {
                        f71495c = new v0(context);
                    }
                } finally {
                }
            }
        }
        return f71495c;
    }

    public final void b(String str) {
        w0.b(this.f71496a).d(this.f71497b);
        w0.b(this.f71496a).g(str);
    }
}