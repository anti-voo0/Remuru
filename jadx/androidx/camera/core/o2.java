package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import androidx.annotation.c1;

/* JADX INFO: compiled from: MeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private Rational f5198a;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public o2() {
        this(null);
    }

    public static float d() {
        return 0.15f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected abstract PointF a(float f10, float f11);

    @androidx.annotation.o0
    public final n2 b(float f10, float f11) {
        return c(f10, f11, 0.15f);
    }

    @androidx.annotation.o0
    public final n2 c(float f10, float f11, float f12) {
        PointF pointFA = a(f10, f11);
        return new n2(pointFA.x, pointFA.y, f12, this.f5198a);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected void e(@androidx.annotation.o0 Rational rational) {
        this.f5198a = rational;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public o2(@androidx.annotation.q0 Rational rational) {
        this.f5198a = rational;
    }
}