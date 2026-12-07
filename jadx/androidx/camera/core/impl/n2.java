package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class n2 {
    @androidx.annotation.o0
    public static n2 a(@androidx.annotation.o0 Surface surface, @androidx.annotation.o0 Size size, int i10) {
        return new k(surface, size, i10);
    }

    public abstract int b();

    @androidx.annotation.o0
    public abstract Size c();

    @androidx.annotation.o0
    public abstract Surface d();
}