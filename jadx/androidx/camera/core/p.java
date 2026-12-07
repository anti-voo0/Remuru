package androidx.camera.core;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Camera.java */
/* JADX INFO: loaded from: classes.dex */
public interface p {
    @androidx.annotation.o0
    CameraControl a();

    @androidx.annotation.o0
    v b();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    androidx.camera.core.impl.x d();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default boolean g(boolean z10, @androidx.annotation.o0 t3... t3VarArr) {
        return true;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default boolean l(@androidx.annotation.o0 t3... t3VarArr) {
        return g(false, t3VarArr);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default boolean r(@androidx.annotation.o0 t3... t3VarArr) {
        return g(true, t3VarArr);
    }
}