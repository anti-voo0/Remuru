package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.annotation.x;
import androidx.camera.core.impl.r3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.a> f70488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f70489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70490c;

    public n(PointF pointF, boolean z10, List<com.airbnb.lottie.model.a> list) {
        this.f70489b = pointF;
        this.f70490c = z10;
        this.f70488a = new ArrayList(list);
    }

    public List<com.airbnb.lottie.model.a> a() {
        return this.f70488a;
    }

    public PointF b() {
        return this.f70489b;
    }

    public void c(n nVar, n nVar2, @x(from = 0.0d, to = 1.0d) float f10) {
        if (this.f70489b == null) {
            this.f70489b = new PointF();
        }
        this.f70490c = nVar.d() || nVar2.d();
        if (nVar.a().size() != nVar2.a().size()) {
            com.airbnb.lottie.utils.d.e("Curves must have the same number of control points. Shape 1: " + nVar.a().size() + "\tShape 2: " + nVar2.a().size());
        }
        int iMin = Math.min(nVar.a().size(), nVar2.a().size());
        if (this.f70488a.size() < iMin) {
            for (int size = this.f70488a.size(); size < iMin; size++) {
                this.f70488a.add(new com.airbnb.lottie.model.a());
            }
        } else if (this.f70488a.size() > iMin) {
            for (int size2 = this.f70488a.size() - 1; size2 >= iMin; size2--) {
                List<com.airbnb.lottie.model.a> list = this.f70488a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = nVar.b();
        PointF pointFB2 = nVar2.b();
        f(com.airbnb.lottie.utils.i.k(pointFB.x, pointFB2.x, f10), com.airbnb.lottie.utils.i.k(pointFB.y, pointFB2.y, f10));
        for (int size3 = this.f70488a.size() - 1; size3 >= 0; size3--) {
            com.airbnb.lottie.model.a aVar = nVar.a().get(size3);
            com.airbnb.lottie.model.a aVar2 = nVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f70488a.get(size3).d(com.airbnb.lottie.utils.i.k(pointFA.x, pointFA2.x, f10), com.airbnb.lottie.utils.i.k(pointFA.y, pointFA2.y, f10));
            this.f70488a.get(size3).e(com.airbnb.lottie.utils.i.k(pointFB3.x, pointFB4.x, f10), com.airbnb.lottie.utils.i.k(pointFB3.y, pointFB4.y, f10));
            this.f70488a.get(size3).g(com.airbnb.lottie.utils.i.k(pointFC.x, pointFC2.x, f10), com.airbnb.lottie.utils.i.k(pointFC.y, pointFC2.y, f10));
        }
    }

    public boolean d() {
        return this.f70490c;
    }

    public void e(boolean z10) {
        this.f70490c = z10;
    }

    public void f(float f10, float f11) {
        if (this.f70489b == null) {
            this.f70489b = new PointF();
        }
        this.f70489b.set(f10, f11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f70488a.size());
        sb2.append("closed=");
        return r3.a(sb2, this.f70490c, '}');
    }

    public n() {
        this.f70488a = new ArrayList();
    }
}