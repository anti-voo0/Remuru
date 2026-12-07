package com.amap.api.services.nearby;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NearbySearchResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f72086a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72087b = 0;

    public List<a> a() {
        return this.f72086a;
    }

    public int b() {
        return this.f72087b;
    }

    public void c(List<a> list) {
        this.f72086a = list;
        this.f72087b = list.size();
    }
}