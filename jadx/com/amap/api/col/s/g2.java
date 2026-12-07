package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: OfflineLocEntity.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t0 f71080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71081c;

    private static String a(Context context, t0 t0Var, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append("\"sdkversion\":\"");
            sb2.append(t0Var.f());
            sb2.append("\",\"product\":\"");
            sb2.append(t0Var.d());
            sb2.append("\",\"nt\":\"");
            sb2.append(o0.B(context));
            sb2.append("\",\"details\":");
            sb2.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb2.toString();
    }

    final byte[] b() {
        return u0.p(a(this.f71079a, this.f71080b, this.f71081c));
    }
}