package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PreFillQueue.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<d, Integer> f75434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f75435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75437d;

    public c(Map<d, Integer> map) {
        this.f75434a = map;
        this.f75435b = new ArrayList(map.keySet());
        for (Integer num : map.values()) {
            this.f75436c = num.intValue() + this.f75436c;
        }
    }

    public int a() {
        return this.f75436c;
    }

    public boolean b() {
        return this.f75436c == 0;
    }

    public d c() {
        d dVar = this.f75435b.get(this.f75437d);
        Integer num = this.f75434a.get(dVar);
        if (num.intValue() == 1) {
            this.f75434a.remove(dVar);
            this.f75435b.remove(this.f75437d);
        } else {
            this.f75434a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f75436c--;
        this.f75437d = this.f75435b.isEmpty() ? 0 : (this.f75437d + 1) % this.f75435b.size();
        return dVar;
    }
}