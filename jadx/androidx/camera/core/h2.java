package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.c1;
import androidx.camera.core.impl.utils.l;

/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@r5.c
public abstract class h2 implements y1 {
    @androidx.annotation.o0
    public static y1 f(@androidx.annotation.o0 androidx.camera.core.impl.j3 j3Var, long j10, int i10, @androidx.annotation.o0 Matrix matrix) {
        return new i(j3Var, j10, i10, matrix);
    }

    @Override // androidx.camera.core.y1
    @androidx.annotation.o0
    public abstract androidx.camera.core.impl.j3 a();

    @Override // androidx.camera.core.y1
    public void b(@androidx.annotation.o0 l.b bVar) {
        bVar.n(c());
    }

    @Override // androidx.camera.core.y1
    public abstract int c();

    @Override // androidx.camera.core.y1
    public abstract long d();

    @Override // androidx.camera.core.y1
    @androidx.annotation.o0
    public abstract Matrix e();
}