package androidx.media3.common;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: GlObjectsProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface v0 {
    EGLSurface a(EGLDisplay eGLDisplay, Object obj, int i10, boolean z10) throws GlUtil.GlException;

    w0 b(int i10, int i11, int i12) throws GlUtil.GlException;

    EGLSurface c(EGLContext eGLContext, EGLDisplay eGLDisplay) throws GlUtil.GlException;

    EGLContext d(EGLDisplay eGLDisplay, @androidx.annotation.g0(from = 2, to = 3) int i10, int[] iArr) throws GlUtil.GlException;

    void e(EGLDisplay eGLDisplay) throws GlUtil.GlException;
}