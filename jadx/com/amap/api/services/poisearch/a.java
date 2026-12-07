package com.amap.api.services.poisearch;

import androidx.compose.foundation.layout.o9;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.c;
import com.amap.api.services.poisearch.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PoiResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<PoiItem> f72106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b.C0719b f72107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.c f72108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f72109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<c> f72110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72111g;

    private a(b.C0719b c0719b, b.c cVar, List<String> list, List<c> list2, int i10, int i11, ArrayList<PoiItem> arrayList) {
        this.f72106b = new ArrayList<>();
        this.f72107c = c0719b;
        this.f72108d = cVar;
        this.f72109e = list;
        this.f72110f = list2;
        this.f72111g = i10;
        this.f72105a = o9.a(i11, i10, 1, i10);
        this.f72106b = arrayList;
    }

    public static a a(b.C0719b c0719b, b.c cVar, List<String> list, List<c> list2, int i10, int i11, ArrayList<PoiItem> arrayList) {
        return new a(c0719b, cVar, list, list2, i10, i11, arrayList);
    }

    public final b.c b() {
        return this.f72108d;
    }

    public final int c() {
        return this.f72105a;
    }

    public final ArrayList<PoiItem> d() {
        return this.f72106b;
    }

    public final b.C0719b e() {
        return this.f72107c;
    }

    public final List<c> f() {
        return this.f72110f;
    }

    public final List<String> g() {
        return this.f72109e;
    }
}