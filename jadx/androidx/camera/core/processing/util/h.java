package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.core.impl.utils.y;
import androidx.camera.core.processing.n0;
import java.util.UUID;

/* JADX INFO: compiled from: OutConfig.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class h {
    @o0
    public static h h(int i10, int i11, @o0 Rect rect, @o0 Size size, int i12, boolean z10) {
        return i(i10, i11, rect, size, i12, z10, false);
    }

    @o0
    public static h i(int i10, int i11, @o0 Rect rect, @o0 Size size, int i12, boolean z10, boolean z11) {
        return new b(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }

    @o0
    public static h j(@o0 n0 n0Var) {
        return i(n0Var.u(), n0Var.q(), n0Var.n(), y.g(n0Var.n(), n0Var.r()), n0Var.r(), n0Var.z(), false);
    }

    @o0
    public abstract Rect a();

    public abstract int b();

    public abstract int c();

    @o0
    public abstract Size d();

    public abstract int e();

    @o0
    abstract UUID f();

    public abstract boolean g();

    public abstract boolean k();
}