package androidx.media3.common.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.media3.common.util.GlUtil;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: EGLSurfaceTexture.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class t implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f49016h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f49017i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f49018j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f49019k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f49020l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f49021m = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f49022n = 12992;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f49023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f49024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final b f49025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private EGLDisplay f49026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private EGLContext f49027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private EGLSurface f49028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private SurfaceTexture f49029g;

    /* JADX INFO: compiled from: EGLSurfaceTexture.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: EGLSurfaceTexture.java */
    public interface b {
        void a();
    }

    public t(Handler handler) {
        this(handler, null);
    }

    private static EGLConfig a(EGLDisplay eGLDisplay) throws GlUtil.GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f49021m, 0, eGLConfigArr, 0, 1, iArr, 0);
        GlUtil.g(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, r1.V("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    private static EGLContext b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) throws GlUtil.GlException {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, f49022n, 1, 12344}, 0);
        GlUtil.g(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    private static EGLSurface c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) throws GlUtil.GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, f49022n, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            GlUtil.g(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        GlUtil.g(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    private void d() {
        b bVar = this.f49025c;
        if (bVar != null) {
            bVar.a();
        }
    }

    private static void e(int[] iArr) throws GlUtil.GlException {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.f();
    }

    private static EGLDisplay f() throws GlUtil.GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        GlUtil.g(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        GlUtil.g(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    public SurfaceTexture g() {
        SurfaceTexture surfaceTexture = this.f49029g;
        surfaceTexture.getClass();
        return surfaceTexture;
    }

    public void h(int i10) throws GlUtil.GlException {
        EGLDisplay eGLDisplayF = f();
        this.f49026d = eGLDisplayF;
        EGLConfig eGLConfigA = a(eGLDisplayF);
        EGLContext eGLContextB = b(this.f49026d, eGLConfigA, i10);
        this.f49027e = eGLContextB;
        this.f49028f = c(this.f49026d, eGLConfigA, eGLContextB, i10);
        e(this.f49024b);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f49024b[0]);
        this.f49029g = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        this.f49023a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f49029g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f49024b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f49026d;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f49026d;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f49028f;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f49026d, this.f49028f);
            }
            EGLContext eGLContext = this.f49027e;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f49026d, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f49026d;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f49026d);
            }
            this.f49026d = null;
            this.f49027e = null;
            this.f49028f = null;
            this.f49029g = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f49023a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        d();
        SurfaceTexture surfaceTexture = this.f49029g;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public t(Handler handler, @androidx.annotation.q0 b bVar) {
        this.f49023a = handler;
        this.f49025c = bVar;
        this.f49024b = new int[1];
    }
}