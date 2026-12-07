package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.content.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class v implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f69896c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a f69897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69900g;

    public v(com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.s sVar) {
        this.f69894a = sVar.c();
        this.f69895b = sVar.g();
        this.f69897d = sVar.f();
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = sVar.e().a();
        this.f69898e = aVarA;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA2 = sVar.b().a();
        this.f69899f = aVarA2;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA3 = sVar.d().a();
        this.f69900g = aVarA3;
        bVar.i(aVarA);
        bVar.i(aVarA2);
        bVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    void b(a.b bVar) {
        this.f69896c.add(bVar);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        for (int i10 = 0; i10 < this.f69896c.size(); i10++) {
            this.f69896c.get(i10).d();
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
    }

    public com.airbnb.lottie.animation.keyframe.a<?, Float> g() {
        return this.f69899f;
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69894a;
    }

    public com.airbnb.lottie.animation.keyframe.a<?, Float> h() {
        return this.f69900g;
    }

    public com.airbnb.lottie.animation.keyframe.a<?, Float> i() {
        return this.f69898e;
    }

    s.a j() {
        return this.f69897d;
    }

    public boolean k() {
        return this.f69895b;
    }
}