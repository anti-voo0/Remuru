package androidx.camera.camera2.internal.compat.workaround;

import android.graphics.PointF;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.impl.t2;
import androidx.camera.core.n2;

/* JADX INFO: compiled from: MeteringRegionCorrection.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2 f3417a;

    public l(@o0 t2 t2Var) {
        this.f3417a = t2Var;
    }

    @o0
    public PointF a(@o0 n2 n2Var, int i10) {
        return (i10 == 1 && this.f3417a.b(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - n2Var.c(), n2Var.d()) : new PointF(n2Var.c(), n2Var.d());
    }
}