package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: AnimatableTransform.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements com.airbnb.lottie.animation.content.m, com.airbnb.lottie.model.content.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final e f70399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final m<PointF, PointF> f70400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final g f70401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final b f70402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final d f70403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private final b f70404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final b f70405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private final b f70406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private final b f70407i;

    public l() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // com.airbnb.lottie.model.content.c
    @q0
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return null;
    }

    public p b() {
        return new p(this);
    }

    @q0
    public e c() {
        return this.f70399a;
    }

    @q0
    public b d() {
        return this.f70407i;
    }

    @q0
    public d e() {
        return this.f70403e;
    }

    @q0
    public m<PointF, PointF> f() {
        return this.f70400b;
    }

    @q0
    public b g() {
        return this.f70402d;
    }

    @q0
    public g h() {
        return this.f70401c;
    }

    @q0
    public b i() {
        return this.f70404f;
    }

    @q0
    public b j() {
        return this.f70405g;
    }

    @q0
    public b k() {
        return this.f70406h;
    }

    public l(@q0 e eVar, @q0 m<PointF, PointF> mVar, @q0 g gVar, @q0 b bVar, @q0 d dVar, @q0 b bVar2, @q0 b bVar3, @q0 b bVar4, @q0 b bVar5) {
        this.f70399a = eVar;
        this.f70400b = mVar;
        this.f70401c = gVar;
        this.f70402d = bVar;
        this.f70403e = dVar;
        this.f70406h = bVar2;
        this.f70407i = bVar3;
        this.f70404f = bVar4;
        this.f70405g = bVar5;
    }
}