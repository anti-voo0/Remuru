package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;
import androidx.annotation.c1;

/* JADX INFO: compiled from: DisplayOrientedMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends o2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f5127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final Display f5128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final v f5129e;

    public l0(@androidx.annotation.o0 Display display, @androidx.annotation.o0 v vVar, float f10, float f11) {
        super(null);
        this.f5126b = f10;
        this.f5127c = f11;
        this.f5128d = display;
        this.f5129e = vVar;
    }

    private int f(boolean z10) {
        try {
            int iP = this.f5129e.p(this.f5128d.getRotation());
            return z10 ? (360 - iP) % 360 : iP;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.camera.core.o2
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected PointF a(float f10, float f11) {
        float f12 = this.f5126b;
        float f13 = this.f5127c;
        boolean z10 = this.f5129e.l() == 0;
        int iF = f(z10);
        if (iF != 90 && iF != 270) {
            f11 = f10;
            f10 = f11;
            f13 = f12;
            f12 = f13;
        }
        if (iF == 90) {
            f10 = f12 - f10;
        } else if (iF == 180) {
            f11 = f13 - f11;
            f10 = f12 - f10;
        } else if (iF == 270) {
            f11 = f13 - f11;
        }
        if (z10) {
            f11 = f13 - f11;
        }
        return new PointF(f11 / f13, f10 / f12);
    }
}