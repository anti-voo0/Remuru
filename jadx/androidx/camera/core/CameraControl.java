package androidx.camera.core;

import androidx.annotation.c1;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public OperationCanceledException(@androidx.annotation.o0 String str) {
            super(str);
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public OperationCanceledException(@androidx.annotation.o0 String str, @androidx.annotation.o0 Throwable th) {
            super(str, th);
        }
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> d(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> e(boolean z10);

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<y0> i(@androidx.annotation.o0 x0 x0Var);

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Integer> m(int i10);

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> o();

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> setZoomRatio(float f10);
}