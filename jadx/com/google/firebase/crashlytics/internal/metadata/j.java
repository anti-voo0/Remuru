package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.model.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: RolloutAssignmentList.java */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f88727c = "rolloutsState";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i> f88728a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88729b;

    public j(int i10) {
        this.f88729b = i10;
    }

    public List<g0.f.d.e> a() {
        List<i> listB = b();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listB.size(); i10++) {
            arrayList.add(listB.get(i10).h());
        }
        return arrayList;
    }

    public synchronized List<i> b() {
        return Collections.unmodifiableList(new ArrayList(this.f88728a));
    }

    @y5.a
    public synchronized boolean c(List<i> list) {
        this.f88728a.clear();
        if (list.size() <= this.f88729b) {
            return this.f88728a.addAll(list);
        }
        com.google.firebase.crashlytics.internal.g.f().m("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f88729b);
        return this.f88728a.addAll(list.subList(0, this.f88729b));
    }
}