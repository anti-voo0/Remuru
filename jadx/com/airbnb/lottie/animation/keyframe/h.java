package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<com.airbnb.lottie.model.content.n, Path>> f69926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f69927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.content.h> f69928c;

    public h(List<com.airbnb.lottie.model.content.h> list) {
        this.f69928c = list;
        this.f69926a = new ArrayList(list.size());
        this.f69927b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f69926a.add(list.get(i10).b().a());
            this.f69927b.add(list.get(i10).c().a());
        }
    }

    public List<a<com.airbnb.lottie.model.content.n, Path>> a() {
        return this.f69926a;
    }

    public List<com.airbnb.lottie.model.content.h> b() {
        return this.f69928c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f69927b;
    }
}