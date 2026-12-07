package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.c1;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface g3 extends Closeable, AutoCloseable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @r5.c
    public static abstract class a {
        @androidx.annotation.o0
        public static a f(@androidx.annotation.o0 Size size, @androidx.annotation.o0 Rect rect, @androidx.annotation.q0 androidx.camera.core.impl.i0 i0Var, int i10, boolean z10) {
            return new l(size, rect, i0Var, i10, z10);
        }

        @androidx.annotation.q0
        public abstract androidx.camera.core.impl.i0 a();

        @androidx.annotation.o0
        public abstract Rect b();

        @androidx.annotation.o0
        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    @r5.c
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f4198a = 0;

        /* JADX INFO: compiled from: SurfaceOutput.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        b() {
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static b c(int i10, @androidx.annotation.o0 g3 g3Var) {
            return new m(i10, g3Var);
        }

        public abstract int a();

        @androidx.annotation.o0
        public abstract g3 b();
    }

    @androidx.annotation.o0
    default Matrix C2() {
        return new Matrix();
    }

    void G1(@androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 float[] fArr2);

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default void K2(@androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 float[] fArr2, boolean z10) {
    }

    @androidx.annotation.o0
    Surface V3(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.core.util.e<b> eVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default int getFormat() {
        return 34;
    }

    @androidx.annotation.o0
    Size m();

    int o2();
}