package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.t3;
import java.util.List;

/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class a {
    a() {
    }

    @androidx.annotation.o0
    public static a a(@androidx.annotation.o0 h3 h3Var, int i10, @androidx.annotation.o0 Size size, @androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 List<t3.b> list, @androidx.annotation.q0 w0 w0Var, @androidx.annotation.q0 Range<Integer> range) {
        return new b(h3Var, i10, size, m0Var, list, w0Var, range);
    }

    @androidx.annotation.o0
    public abstract List<t3.b> b();

    @androidx.annotation.o0
    public abstract androidx.camera.core.m0 c();

    public abstract int d();

    @androidx.annotation.q0
    public abstract w0 e();

    @androidx.annotation.o0
    public abstract Size f();

    @androidx.annotation.o0
    public abstract h3 g();

    @androidx.annotation.q0
    public abstract Range<Integer> h();

    @androidx.annotation.o0
    public f3 i(@androidx.annotation.o0 w0 w0Var) {
        f3.a aVarA = f3.a(f());
        aVarA.b(c());
        aVarA.d(w0Var);
        if (h() != null) {
            aVarA.c(h());
        }
        return aVarA.a();
    }
}