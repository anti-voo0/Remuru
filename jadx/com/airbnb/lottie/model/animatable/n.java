package com.airbnb.lottie.model.animatable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class n<V, O> implements m<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<com.airbnb.lottie.value.a<V>> f70408a;

    n(V v10) {
        this(Collections.singletonList(new com.airbnb.lottie.value.a(v10)));
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public List<com.airbnb.lottie.value.a<V>> b() {
        return this.f70408a;
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public boolean c() {
        return this.f70408a.isEmpty() || (this.f70408a.size() == 1 && this.f70408a.get(0).i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f70408a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f70408a.toArray()));
        }
        return sb2.toString();
    }

    n(List<com.airbnb.lottie.value.a<V>> list) {
        this.f70408a = list;
    }
}