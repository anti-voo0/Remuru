package com.loc;

import android.content.Context;

/* JADX INFO: compiled from: AdiuManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ai f91530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f91531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f91532c = ap.a(y.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    private ai(Context context) {
        this.f91531b = context.getApplicationContext();
    }

    public static ai a(Context context) {
        if (f91530a == null) {
            synchronized (ai.class) {
                try {
                    if (f91530a == null) {
                        f91530a = new ai(context);
                    }
                } finally {
                }
            }
        }
        return f91530a;
    }

    public final synchronized void a() {
        try {
            if (p.c() == null) {
                p.a(am.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        aj.a(this.f91531b).a(this.f91532c);
        aj.a(this.f91531b).b(str);
    }
}