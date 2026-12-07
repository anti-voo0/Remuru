package com.airbnb.lottie.model.content;

import com.airbnb.lottie.w0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class p implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f70498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f70499c;

    public p(String str, List<c> list, boolean z10) {
        this.f70497a = str;
        this.f70498b = list;
        this.f70499c = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.d(w0Var, bVar, this, kVar);
    }

    public List<c> b() {
        return this.f70498b;
    }

    public String c() {
        return this.f70497a;
    }

    public boolean d() {
        return this.f70499c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f70497a + "' Shapes: " + Arrays.toString(this.f70498b.toArray()) + '}';
    }
}