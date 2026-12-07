package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.annotation.q0;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f70435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f70436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.c f70437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f70438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.f f70439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.f f70440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f70441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.b f70442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.b f70443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f70444j;

    public e(String str, g gVar, Path.FillType fillType, com.airbnb.lottie.model.animatable.c cVar, com.airbnb.lottie.model.animatable.d dVar, com.airbnb.lottie.model.animatable.f fVar, com.airbnb.lottie.model.animatable.f fVar2, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.b bVar2, boolean z10) {
        this.f70435a = gVar;
        this.f70436b = fillType;
        this.f70437c = cVar;
        this.f70438d = dVar;
        this.f70439e = fVar;
        this.f70440f = fVar2;
        this.f70441g = str;
        this.f70442h = bVar;
        this.f70443i = bVar2;
        this.f70444j = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.h(w0Var, kVar, bVar, this);
    }

    public com.airbnb.lottie.model.animatable.f b() {
        return this.f70440f;
    }

    public Path.FillType c() {
        return this.f70436b;
    }

    public com.airbnb.lottie.model.animatable.c d() {
        return this.f70437c;
    }

    public g e() {
        return this.f70435a;
    }

    public String f() {
        return this.f70441g;
    }

    public com.airbnb.lottie.model.animatable.d g() {
        return this.f70438d;
    }

    public com.airbnb.lottie.model.animatable.f h() {
        return this.f70439e;
    }

    public boolean i() {
        return this.f70444j;
    }
}