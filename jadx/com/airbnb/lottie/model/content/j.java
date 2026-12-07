package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f70466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.m<PointF, PointF> f70468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f70474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f70475k;

    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i10) {
            this.value = i10;
        }

        public static a b(int i10) {
            for (a aVar : values()) {
                if (aVar.value == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public j(String str, a aVar, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.m<PointF, PointF> mVar, com.airbnb.lottie.model.animatable.b bVar2, com.airbnb.lottie.model.animatable.b bVar3, com.airbnb.lottie.model.animatable.b bVar4, com.airbnb.lottie.model.animatable.b bVar5, com.airbnb.lottie.model.animatable.b bVar6, boolean z10, boolean z11) {
        this.f70465a = str;
        this.f70466b = aVar;
        this.f70467c = bVar;
        this.f70468d = mVar;
        this.f70469e = bVar2;
        this.f70470f = bVar3;
        this.f70471g = bVar4;
        this.f70472h = bVar5;
        this.f70473i = bVar6;
        this.f70474j = z10;
        this.f70475k = z11;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.o(w0Var, bVar, this);
    }

    public com.airbnb.lottie.model.animatable.b b() {
        return this.f70470f;
    }

    public com.airbnb.lottie.model.animatable.b c() {
        return this.f70472h;
    }

    public String d() {
        return this.f70465a;
    }

    public com.airbnb.lottie.model.animatable.b e() {
        return this.f70471g;
    }

    public com.airbnb.lottie.model.animatable.b f() {
        return this.f70473i;
    }

    public com.airbnb.lottie.model.animatable.b g() {
        return this.f70467c;
    }

    public com.airbnb.lottie.model.animatable.m<PointF, PointF> h() {
        return this.f70468d;
    }

    public com.airbnb.lottie.model.animatable.b i() {
        return this.f70469e;
    }

    public a j() {
        return this.f70466b;
    }

    public boolean k() {
        return this.f70474j;
    }

    public boolean l() {
        return this.f70475k;
    }
}