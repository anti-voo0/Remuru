package androidx.camera.core;

import java.util.List;

/* JADX INFO: compiled from: CameraProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface w {
    boolean d(@androidx.annotation.o0 x xVar) throws CameraInfoUnavailableException;

    @n0
    @androidx.annotation.o0
    default v e(@androidx.annotation.o0 x xVar) {
        throw new UnsupportedOperationException("The camera provider is not implemented properly.");
    }

    @androidx.annotation.o0
    List<v> f();
}