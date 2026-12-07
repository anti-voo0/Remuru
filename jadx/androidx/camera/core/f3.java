package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.c1;

/* JADX INFO: compiled from: SurfaceOrientedMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class f3 extends o2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4194c;

    public f3(float f10, float f11) {
        super(null);
        this.f4193b = f10;
        this.f4194c = f11;
    }

    @androidx.annotation.q0
    private static Rational f(@androidx.annotation.q0 t3 t3Var) {
        if (t3Var == null) {
            return null;
        }
        Size sizeF = t3Var.f();
        if (sizeF != null) {
            return new Rational(sizeF.getWidth(), sizeF.getHeight());
        }
        throw new IllegalStateException("UseCase " + t3Var + " is not bound.");
    }

    @Override // androidx.camera.core.o2
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected PointF a(float f10, float f11) {
        return new PointF(f10 / this.f4193b, f11 / this.f4194c);
    }

    public f3(float f10, float f11, @androidx.annotation.o0 t3 t3Var) {
        super(f(t3Var));
        this.f4193b = f10;
        this.f4194c = f11;
    }
}