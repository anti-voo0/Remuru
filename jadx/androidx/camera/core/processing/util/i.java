package androidx.camera.core.processing.util;

import android.opengl.EGLSurface;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
@r5.c
public abstract class i {
    @o0
    public static i d(@o0 EGLSurface eGLSurface, int i10, int i11) {
        return new c(eGLSurface, i10, i11);
    }

    @o0
    public abstract EGLSurface a();

    public abstract int b();

    public abstract int c();
}