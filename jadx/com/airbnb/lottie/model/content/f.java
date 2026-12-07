package com.airbnb.lottie.model.content;

import androidx.annotation.q0;
import com.airbnb.lottie.model.content.r;
import com.airbnb.lottie.w0;
import java.util.List;

/* JADX INFO: compiled from: GradientStroke.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f70446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.c f70447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f70448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.f f70449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.f f70450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r.b f70452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r.c f70453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f70454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.animatable.b> f70455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.b f70456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f70457m;

    public f(String str, g gVar, com.airbnb.lottie.model.animatable.c cVar, com.airbnb.lottie.model.animatable.d dVar, com.airbnb.lottie.model.animatable.f fVar, com.airbnb.lottie.model.animatable.f fVar2, com.airbnb.lottie.model.animatable.b bVar, r.b bVar2, r.c cVar2, float f10, List<com.airbnb.lottie.model.animatable.b> list, @q0 com.airbnb.lottie.model.animatable.b bVar3, boolean z10) {
        this.f70445a = str;
        this.f70446b = gVar;
        this.f70447c = cVar;
        this.f70448d = dVar;
        this.f70449e = fVar;
        this.f70450f = fVar2;
        this.f70451g = bVar;
        this.f70452h = bVar2;
        this.f70453i = cVar2;
        this.f70454j = f10;
        this.f70455k = list;
        this.f70456l = bVar3;
        this.f70457m = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.i(w0Var, bVar, this);
    }

    public r.b b() {
        return this.f70452h;
    }

    @q0
    public com.airbnb.lottie.model.animatable.b c() {
        return this.f70456l;
    }

    public com.airbnb.lottie.model.animatable.f d() {
        return this.f70450f;
    }

    public com.airbnb.lottie.model.animatable.c e() {
        return this.f70447c;
    }

    public g f() {
        return this.f70446b;
    }

    public r.c g() {
        return this.f70453i;
    }

    public List<com.airbnb.lottie.model.animatable.b> h() {
        return this.f70455k;
    }

    public float i() {
        return this.f70454j;
    }

    public String j() {
        return this.f70445a;
    }

    public com.airbnb.lottie.model.animatable.d k() {
        return this.f70448d;
    }

    public com.airbnb.lottie.model.animatable.f l() {
        return this.f70449e;
    }

    public com.airbnb.lottie.model.animatable.b m() {
        return this.f70451g;
    }

    public boolean n() {
        return this.f70457m;
    }
}