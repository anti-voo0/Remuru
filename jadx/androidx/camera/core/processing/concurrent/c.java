package androidx.camera.core.processing.concurrent;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.camera.core.g3;
import androidx.camera.core.i2;
import androidx.camera.core.j2;
import androidx.camera.core.m0;
import androidx.camera.core.processing.c0;
import androidx.camera.core.processing.util.f;
import androidx.camera.core.processing.z;
import java.util.Map;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
@n1
public final class c extends z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f5226s = "DualOpenGlRenderer";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5227o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5228p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private final i2 f5229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final i2 f5230r;

    public c(@o0 i2 i2Var, @o0 i2 i2Var2) {
        this.f5229q = i2Var;
        this.f5230r = i2Var2;
    }

    @o0
    private static float[] v(@o0 Size size, @o0 Size size2, @o0 i2 i2Var) {
        float[] fArrL = androidx.camera.core.processing.util.f.l();
        float[] fArrL2 = androidx.camera.core.processing.util.f.l();
        float[] fArrL3 = androidx.camera.core.processing.util.f.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArrL2, 0, i2Var.c() / i2Var.e(), i2Var.d() / i2Var.b(), 0.0f);
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    private void x(@o0 androidx.camera.core.processing.util.i iVar, @o0 g3 g3Var, @o0 SurfaceTexture surfaceTexture, @o0 i2 i2Var, int i10, boolean z10) {
        t(i10);
        GLES20.glViewport(0, 0, iVar.c(), iVar.b());
        GLES20.glScissor(0, 0, iVar.c(), iVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        g3Var.K2(fArr2, fArr, z10);
        f.AbstractC0021f abstractC0021f = this.f5469k;
        abstractC0021f.getClass();
        if (abstractC0021f instanceof f.g) {
            ((f.g) abstractC0021f).h(fArr2);
        }
        abstractC0021f.e(v(new Size((int) (i2Var.e() * iVar.c()), (int) (i2Var.b() * iVar.b())), new Size(iVar.c(), iVar.b()), i2Var));
        abstractC0021f.d(i2Var.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        androidx.camera.core.processing.util.f.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // androidx.camera.core.processing.z
    @o0
    public androidx.camera.core.processing.util.g i(@o0 m0 m0Var, @o0 Map<f.e, c0> map) {
        androidx.camera.core.processing.util.g gVarI = super.i(m0Var, map);
        this.f5227o = androidx.camera.core.processing.util.f.p();
        this.f5228p = androidx.camera.core.processing.util.f.p();
        return gVarI;
    }

    @Override // androidx.camera.core.processing.z
    public void l() {
        super.l();
        this.f5227o = -1;
        this.f5228p = -1;
    }

    public int u(boolean z10) {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        return z10 ? this.f5227o : this.f5228p;
    }

    public void w(long j10, @o0 Surface surface, @o0 g3 g3Var, @o0 SurfaceTexture surfaceTexture, @o0 SurfaceTexture surfaceTexture2) {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        androidx.camera.core.processing.util.i iVarF = f(surface);
        if (iVarF == androidx.camera.core.processing.util.f.f5427v) {
            iVarF = c(surface);
            if (iVarF == null) {
                return;
            } else {
                this.f5460b.put(surface, iVarF);
            }
        }
        androidx.camera.core.processing.util.i iVar = iVarF;
        if (surface != this.f5467i) {
            j(iVar.a());
            this.f5467i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        x(iVar, g3Var, surfaceTexture, this.f5229q, this.f5227o, true);
        x(iVar, g3Var, surfaceTexture2, this.f5230r, this.f5228p, true);
        EGLExt.eglPresentationTimeANDROID(this.f5462d, iVar.a(), j10);
        if (EGL14.eglSwapBuffers(this.f5462d, iVar.a())) {
            return;
        }
        j2.q("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        n(surface, false);
    }
}