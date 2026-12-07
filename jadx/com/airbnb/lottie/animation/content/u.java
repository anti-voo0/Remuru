package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.q0;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class u extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.b f69889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f69890s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f69891t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f69892u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f69893v;

    public u(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.r rVar) {
        super(w0Var, bVar, rVar.b().b(), rVar.e().b(), rVar.g(), rVar.i(), rVar.j(), rVar.f(), rVar.d());
        this.f69889r = bVar;
        this.f69890s = rVar.h();
        this.f69891t = rVar.k();
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA = rVar.c().a();
        this.f69892u = aVarA;
        aVarA.a(this);
        bVar.i(aVarA);
    }

    @Override // com.airbnb.lottie.animation.content.a, com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f69891t) {
            return;
        }
        this.f69754i.setColor(((com.airbnb.lottie.animation.keyframe.b) this.f69892u).p());
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69893v;
        if (aVar != null) {
            this.f69754i.setColorFilter(aVar.h());
        }
        super.c(canvas, matrix, i10);
    }

    @Override // com.airbnb.lottie.animation.content.a, com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        super.g(t10, jVar);
        if (t10 == b1.f69968b) {
            this.f69892u.n(jVar);
            return;
        }
        if (t10 == b1.K) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69893v;
            if (aVar != null) {
                this.f69889r.F(aVar);
            }
            if (jVar == null) {
                this.f69893v = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69893v = qVar;
            qVar.a(this);
            this.f69889r.i(this.f69892u);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69890s;
    }
}