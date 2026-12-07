package com.loc;

import android.content.Context;

/* JADX INFO: compiled from: OfflineLocEntity.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f91831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x f91832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91833c;

    public bz(Context context, x xVar, String str) {
        this.f91831a = context.getApplicationContext();
        this.f91832b = xVar;
        this.f91833c = str;
    }

    private static String a(Context context, x xVar, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append("\"sdkversion\":\"");
            sb2.append(xVar.c());
            sb2.append("\",\"product\":\"");
            sb2.append(xVar.a());
            sb2.append("\",\"nt\":\"");
            sb2.append(p.c(context));
            sb2.append("\",\"details\":");
            sb2.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb2.toString();
    }

    final byte[] a() {
        return y.a(a(this.f91831a, this.f91832b, this.f91833c));
    }
}