package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.c1;
import androidx.camera.core.impl.utils.l;

/* JADX INFO: compiled from: ImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface y1 {
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    androidx.camera.core.impl.j3 a();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    void b(@androidx.annotation.o0 l.b bVar);

    int c();

    long d();

    @androidx.annotation.o0
    default Matrix e() {
        return new Matrix();
    }
}