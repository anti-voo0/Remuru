package androidx.camera.core.internal;

import androidx.annotation.o0;
import androidx.camera.core.w3;

/* JADX INFO: compiled from: ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class g implements w3 {
    @o0
    public static w3 d(float f10, float f11, float f12, float f13) {
        return new b(f10, f11, f12, f13);
    }

    @o0
    public static w3 e(@o0 w3 w3Var) {
        return new b(w3Var.getZoomRatio(), w3Var.a(), w3Var.c(), w3Var.b());
    }

    @Override // androidx.camera.core.w3
    public abstract float a();

    @Override // androidx.camera.core.w3
    public abstract float b();

    @Override // androidx.camera.core.w3
    public abstract float c();

    @Override // androidx.camera.core.w3
    public abstract float getZoomRatio();
}