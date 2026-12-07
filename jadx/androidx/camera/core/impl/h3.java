package androidx.camera.core.impl;

import android.util.Size;

/* JADX INFO: compiled from: SurfaceConfig.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f4529a = 0;

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum a {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);

        final int mId;

        a(int i10) {
            this.mId = i10;
        }

        int b() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum b {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    h3() {
    }

    @androidx.annotation.o0
    public static h3 a(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 a aVar) {
        return new p(bVar, aVar, 0L);
    }

    @androidx.annotation.o0
    public static h3 b(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 a aVar, long j10) {
        return new p(bVar, aVar, j10);
    }

    @androidx.annotation.o0
    public static b e(int i10) {
        return i10 == 35 ? b.YUV : i10 == 256 ? b.JPEG : i10 == 4101 ? b.JPEG_R : i10 == 32 ? b.RAW : b.PRIV;
    }

    @androidx.annotation.o0
    public static h3 h(int i10, int i11, @androidx.annotation.o0 Size size, @androidx.annotation.o0 i3 i3Var) {
        b bVarE = e(i11);
        a aVar = a.NOT_SUPPORT;
        int iC = androidx.camera.core.internal.utils.c.c(size);
        if (i10 == 1) {
            if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.i(i11))) {
                aVar = a.s720p;
            } else if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.g(i11))) {
                aVar = a.s1440p;
            }
        } else if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.b())) {
            aVar = a.VGA;
        } else if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.e())) {
            aVar = a.PREVIEW;
        } else if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.f())) {
            aVar = a.RECORD;
        } else if (iC <= androidx.camera.core.internal.utils.c.c(i3Var.c(i11))) {
            aVar = a.MAXIMUM;
        } else {
            Size sizeK = i3Var.k(i11);
            if (sizeK != null) {
                if (iC <= sizeK.getHeight() * sizeK.getWidth()) {
                    aVar = a.ULTRA_MAXIMUM;
                }
            }
        }
        return a(bVarE, aVar);
    }

    @androidx.annotation.o0
    public abstract a c();

    @androidx.annotation.o0
    public abstract b d();

    public abstract long f();

    public final boolean g(@androidx.annotation.o0 h3 h3Var) {
        return h3Var.c().mId <= c().mId && h3Var.d() == d();
    }
}