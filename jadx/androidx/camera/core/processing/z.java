package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.n1;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.j2;
import androidx.camera.core.processing.util.f;
import androidx.camera.core.processing.util.g;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.EglBase;

/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
@n1
public class z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f5458n = "OpenGlRenderer";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    protected Thread f5461c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    protected EGLConfig f5465g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    protected Surface f5467i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f5459a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<Surface, androidx.camera.core.processing.util.i> f5460b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    protected EGLDisplay f5462d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    protected EGLContext f5463e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    protected int[] f5464f = androidx.camera.core.processing.util.f.f5413h;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    protected EGLSurface f5466h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    protected Map<f.e, f.AbstractC0021f> f5468j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    protected f.AbstractC0021f f5469k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    protected f.e f5470l = f.e.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5471m = -1;

    private void a(int i10) {
        GLES20.glActiveTexture(33984);
        androidx.camera.core.processing.util.f.g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        androidx.camera.core.processing.util.f.g("glBindTexture");
    }

    private void b(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.q0 g.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f5462d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f5462d, iArr, 0, iArr, 1)) {
            this.f5462d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.c(iArr[0] + "." + iArr[1]);
        }
        int i10 = m0Var.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f5462d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, m0Var.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, m0Var.d() ? 64 : 4, EglBase.EGL_RECORDABLE_ANDROID, m0Var.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f5462d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, m0Var.d() ? 3 : 2, 12344}, 0);
        androidx.camera.core.processing.util.f.f("eglCreateContext");
        this.f5465g = eGLConfig;
        this.f5463e = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.f5462d, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f5462d;
        EGLConfig eGLConfig = this.f5465g;
        Objects.requireNonNull(eGLConfig);
        this.f5466h = androidx.camera.core.processing.util.f.n(eGLDisplay, eGLConfig, 1, 1);
    }

    @androidx.annotation.o0
    private androidx.core.util.p<String, String> e(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
        androidx.camera.core.processing.util.f.i(this.f5459a, false);
        try {
            b(m0Var, null);
            d();
            j(this.f5466h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f5462d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new androidx.core.util.p<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            j2.r("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new androidx.core.util.p<>("", "");
        } finally {
            m();
        }
    }

    private void m() {
        Iterator<f.AbstractC0021f> it = this.f5468j.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f5468j = Collections.EMPTY_MAP;
        this.f5469k = null;
        if (!Objects.equals(this.f5462d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f5462d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (androidx.camera.core.processing.util.i iVar : this.f5460b.values()) {
                if (!Objects.equals(iVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f5462d, iVar.a())) {
                    androidx.camera.core.processing.util.f.e("eglDestroySurface");
                }
            }
            this.f5460b.clear();
            if (!Objects.equals(this.f5466h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f5462d, this.f5466h);
                this.f5466h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f5463e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f5462d, this.f5463e);
                this.f5463e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f5462d);
            this.f5462d = EGL14.EGL_NO_DISPLAY;
        }
        this.f5465g = null;
        this.f5471m = -1;
        this.f5470l = f.e.UNKNOWN;
        this.f5467i = null;
        this.f5461c = null;
    }

    private void r(@androidx.annotation.o0 ByteBuffer byteBuffer, @androidx.annotation.o0 Size size, @androidx.annotation.o0 float[] fArr) {
        androidx.core.util.t.b(byteBuffer.capacity() == (size.getHeight() * size.getWidth()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        androidx.core.util.t.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iU = androidx.camera.core.processing.util.f.u();
        GLES20.glActiveTexture(33985);
        androidx.camera.core.processing.util.f.g("glActiveTexture");
        GLES20.glBindTexture(3553, iU);
        androidx.camera.core.processing.util.f.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        androidx.camera.core.processing.util.f.g("glTexImage2D");
        GLES20.glTexParameteri(3553, androidx.work.g.f65004d, androidx.media3.common.z.Q3);
        GLES20.glTexParameteri(3553, 10241, androidx.media3.common.z.Q3);
        int iT = androidx.camera.core.processing.util.f.t();
        GLES20.glBindFramebuffer(36160, iT);
        androidx.camera.core.processing.util.f.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iU, 0);
        androidx.camera.core.processing.util.f.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        androidx.camera.core.processing.util.f.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f5471m);
        androidx.camera.core.processing.util.f.g("glBindTexture");
        this.f5467i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        f.AbstractC0021f abstractC0021f = this.f5469k;
        abstractC0021f.getClass();
        if (abstractC0021f instanceof f.g) {
            ((f.g) abstractC0021f).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        androidx.camera.core.processing.util.f.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        androidx.camera.core.processing.util.f.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        androidx.camera.core.processing.util.f.s(iU);
        androidx.camera.core.processing.util.f.r(iT);
        a(this.f5471m);
    }

    @androidx.annotation.q0
    protected androidx.camera.core.processing.util.i c(@androidx.annotation.o0 Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f5462d;
            EGLConfig eGLConfig = this.f5465g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = androidx.camera.core.processing.util.f.q(eGLDisplay, eGLConfig, surface, this.f5464f);
            Size sizeX = androidx.camera.core.processing.util.f.x(this.f5462d, eGLSurfaceQ);
            return androidx.camera.core.processing.util.i.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            j2.r("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    @androidx.annotation.o0
    protected androidx.camera.core.processing.util.i f(@androidx.annotation.o0 Surface surface) {
        androidx.core.util.t.o(this.f5460b.containsKey(surface), "The surface is not registered.");
        androidx.camera.core.processing.util.i iVar = this.f5460b.get(surface);
        Objects.requireNonNull(iVar);
        return iVar;
    }

    public int g() {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        return this.f5471m;
    }

    @androidx.annotation.o0
    public androidx.camera.core.processing.util.g h(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
        return i(m0Var, Collections.EMPTY_MAP);
    }

    @androidx.annotation.o0
    public androidx.camera.core.processing.util.g i(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 Map<f.e, c0> map) {
        androidx.camera.core.processing.util.f.i(this.f5459a, false);
        g.a aVarA = androidx.camera.core.processing.util.g.a();
        try {
            if (m0Var.d()) {
                androidx.core.util.p<String, String> pVarE = e(m0Var);
                String str = pVarE.f43661a;
                str.getClass();
                String str2 = pVarE.f43662b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    j2.q("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    m0Var = androidx.camera.core.m0.f5149n;
                }
                this.f5464f = androidx.camera.core.processing.util.f.k(str2, m0Var);
                aVarA.d(str);
                aVarA.b(str2);
            }
            b(m0Var, aVarA);
            d();
            j(this.f5466h);
            aVarA.e(androidx.camera.core.processing.util.f.w());
            this.f5468j = androidx.camera.core.processing.util.f.o(m0Var, map);
            int iP = androidx.camera.core.processing.util.f.p();
            this.f5471m = iP;
            t(iP);
            this.f5461c = Thread.currentThread();
            this.f5459a.set(true);
            return aVarA.a();
        } catch (IllegalArgumentException e10) {
            e = e10;
            m();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            m();
            throw e;
        }
    }

    protected void j(@androidx.annotation.o0 EGLSurface eGLSurface) {
        this.f5462d.getClass();
        this.f5463e.getClass();
        if (!EGL14.eglMakeCurrent(this.f5462d, eGLSurface, eGLSurface, this.f5463e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void k(@androidx.annotation.o0 Surface surface) {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        if (this.f5460b.containsKey(surface)) {
            return;
        }
        this.f5460b.put(surface, androidx.camera.core.processing.util.f.f5427v);
    }

    public void l() {
        if (this.f5459a.getAndSet(false)) {
            androidx.camera.core.processing.util.f.h(this.f5461c);
            m();
        }
    }

    protected void n(@androidx.annotation.o0 Surface surface, boolean z10) {
        if (this.f5467i == surface) {
            this.f5467i = null;
            j(this.f5466h);
        }
        androidx.camera.core.processing.util.i iVarRemove = z10 ? this.f5460b.remove(surface) : this.f5460b.put(surface, androidx.camera.core.processing.util.f.f5427v);
        if (iVarRemove == null || iVarRemove == androidx.camera.core.processing.util.f.f5427v) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f5462d, iVarRemove.a());
        } catch (RuntimeException e10) {
            j2.r("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public void o(long j10, @androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 Surface surface) {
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
        if (surface != this.f5467i) {
            j(iVarF.a());
            this.f5467i = surface;
            GLES20.glViewport(0, 0, iVarF.c(), iVarF.b());
            GLES20.glScissor(0, 0, iVarF.c(), iVarF.b());
        }
        f.AbstractC0021f abstractC0021f = this.f5469k;
        abstractC0021f.getClass();
        if (abstractC0021f instanceof f.g) {
            ((f.g) abstractC0021f).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        androidx.camera.core.processing.util.f.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f5462d, iVarF.a(), j10);
        if (EGL14.eglSwapBuffers(this.f5462d, iVarF.a())) {
            return;
        }
        j2.q("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        n(surface, false);
    }

    public void p(@androidx.annotation.o0 f.e eVar) {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        if (this.f5470l != eVar) {
            this.f5470l = eVar;
            t(this.f5471m);
        }
    }

    @androidx.annotation.o0
    public Bitmap q(@androidx.annotation.o0 Size size, @androidx.annotation.o0 float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getHeight() * size.getWidth() * 4);
        r(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.l(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public void s(@androidx.annotation.o0 Surface surface) {
        androidx.camera.core.processing.util.f.i(this.f5459a, true);
        androidx.camera.core.processing.util.f.h(this.f5461c);
        n(surface, true);
    }

    protected void t(int i10) {
        f.AbstractC0021f abstractC0021f = this.f5468j.get(this.f5470l);
        if (abstractC0021f == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f5470l);
        }
        if (this.f5469k != abstractC0021f) {
            this.f5469k = abstractC0021f;
            abstractC0021f.f();
            Objects.toString(this.f5470l);
            Objects.toString(this.f5469k);
        }
        a(i10);
    }
}