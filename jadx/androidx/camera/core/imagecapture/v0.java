package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.u1;

/* JADX INFO: compiled from: TakePictureCallback.java */
/* JADX INFO: loaded from: classes.dex */
interface v0 {
    void a(int i10);

    void b();

    void c(@androidx.annotation.o0 Bitmap bitmap);

    @androidx.annotation.l0
    void d(@androidx.annotation.o0 ImageCaptureException imageCaptureException);

    @androidx.annotation.l0
    void e(@androidx.annotation.o0 c2 c2Var);

    @androidx.annotation.l0
    void f();

    @androidx.annotation.l0
    void g(@androidx.annotation.o0 u1.m mVar);

    @androidx.annotation.l0
    void h(@androidx.annotation.o0 ImageCaptureException imageCaptureException);

    boolean isAborted();
}