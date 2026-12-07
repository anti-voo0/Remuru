package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.m<PointF, PointF> f70477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.m<PointF, PointF> f70478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f70480e;

    public k(String str, com.airbnb.lottie.model.animatable.m<PointF, PointF> mVar, com.airbnb.lottie.model.animatable.m<PointF, PointF> mVar2, com.airbnb.lottie.model.animatable.b bVar, boolean z10) {
        this.f70476a = str;
        this.f70477b = mVar;
        this.f70478c = mVar2;
        this.f70479d = bVar;
        this.f70480e = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.p(w0Var, bVar, this);
    }

    public com.airbnb.lottie.model.animatable.b b() {
        return this.f70479d;
    }

    public String c() {
        return this.f70476a;
    }

    public com.airbnb.lottie.model.animatable.m<PointF, PointF> d() {
        return this.f70477b;
    }

    public com.airbnb.lottie.model.animatable.m<PointF, PointF> e() {
        return this.f70478c;
    }

    public boolean f() {
        return this.f70480e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f70477b + ", size=" + this.f70478c + '}';
    }
}