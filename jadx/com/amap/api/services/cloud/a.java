package com.amap.api.services.cloud;

import androidx.compose.foundation.layout.o9;
import com.amap.api.services.cloud.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: CloudResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<CloudItem> f71833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.C0715b f71836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.c f71837f;

    private a(b.C0715b c0715b, int i10, b.c cVar, int i11, ArrayList<CloudItem> arrayList) {
        this.f71836e = c0715b;
        this.f71834c = i10;
        this.f71835d = i11;
        this.f71832a = o9.a(i10, i11, 1, i11);
        this.f71833b = arrayList;
        this.f71837f = cVar;
    }

    public static a a(b.C0715b c0715b, int i10, b.c cVar, int i11, ArrayList<CloudItem> arrayList) {
        return new a(c0715b, i10, cVar, i11, arrayList);
    }

    public final b.c b() {
        return this.f71837f;
    }

    public final ArrayList<CloudItem> c() {
        return this.f71833b;
    }

    public final int d() {
        return this.f71832a;
    }

    public final b.C0715b e() {
        return this.f71836e;
    }

    public final int f() {
        return this.f71834c;
    }
}