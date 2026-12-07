package androidx.camera.core.processing.util;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.o3;
import androidx.camera.core.j2;
import androidx.camera.core.m0;
import androidx.camera.core.processing.c0;
import androidx.core.util.t;
import androidx.media3.common.z;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GLUtils.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5412g = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f5416k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final c0 f5419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final c0 f5420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final c0 f5421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final float[] f5422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FloatBuffer f5423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float[] f5424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final FloatBuffer f5425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f5426u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i f5427v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5406a = "0.0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5407b = "GLUtils";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5410e = "vTextureCoord";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f5411f = "sTexture";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f5417l = "uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f5418m = "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f5413h = {12344};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5408c = 12445;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5409d = 13632;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f5414i = {f5408c, f5409d, 12344};

    /* JADX INFO: compiled from: GLUtils.java */
    class a implements c0 {
        a() {
        }

        @Override // androidx.camera.core.processing.c0
        @o0
        public String a(@o0 String str, @o0 String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* JADX INFO: compiled from: GLUtils.java */
    class b implements c0 {
        b() {
        }

        @Override // androidx.camera.core.processing.c0
        @o0
        public String a(@o0 String str, @o0 String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: compiled from: GLUtils.java */
    class c implements c0 {
        c() {
        }

        @Override // androidx.camera.core.processing.c0
        @o0
        public String a(@o0 String str, @o0 String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: compiled from: GLUtils.java */
    public static class d extends AbstractC0021f {
        public d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* JADX INFO: compiled from: GLUtils.java */
    public enum e {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* JADX INFO: renamed from: androidx.camera.core.processing.util.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GLUtils.java */
    public static abstract class AbstractC0021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f5428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f5429b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f5430c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f5431d = -1;

        /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected AbstractC0021f(@o0 String str, @o0 String str2) throws Throwable {
            int iY;
            int iY2;
            int iGlCreateProgram;
            try {
                iY = f.y(35633, str);
            } catch (IllegalArgumentException | IllegalStateException e10) {
                e = e10;
                iY = -1;
                iY2 = -1;
            }
            try {
                iY2 = f.y(35632, str2);
                try {
                    iGlCreateProgram = GLES20.glCreateProgram();
                } catch (IllegalArgumentException | IllegalStateException e11) {
                    e = e11;
                    iGlCreateProgram = -1;
                }
                try {
                    f.g("glCreateProgram");
                    GLES20.glAttachShader(iGlCreateProgram, iY);
                    f.g("glAttachShader");
                    GLES20.glAttachShader(iGlCreateProgram, iY2);
                    f.g("glAttachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    int[] iArr = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                    if (iArr[0] == 1) {
                        this.f5428a = iGlCreateProgram;
                        c();
                    } else {
                        throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                    }
                } catch (IllegalArgumentException e12) {
                    e = e12;
                    if (iY != -1) {
                        GLES20.glDeleteShader(iY);
                    }
                    if (iY2 != -1) {
                        GLES20.glDeleteShader(iY2);
                    }
                    if (iGlCreateProgram != -1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                    }
                    throw e;
                } catch (IllegalStateException e13) {
                    e = e13;
                    if (iY != -1) {
                    }
                    if (iY2 != -1) {
                    }
                    if (iGlCreateProgram != -1) {
                    }
                    throw e;
                }
            } catch (IllegalArgumentException | IllegalStateException e14) {
                e = e14;
                iY2 = -1;
                iGlCreateProgram = iY2;
                if (iY != -1) {
                }
                if (iY2 != -1) {
                }
                if (iGlCreateProgram != -1) {
                }
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f5428a, "aPosition");
            this.f5431d = iGlGetAttribLocation;
            f.j(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f5428a, "uTransMatrix");
            this.f5429b = iGlGetUniformLocation;
            f.j(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f5428a, "uAlphaScale");
            this.f5430c = iGlGetUniformLocation2;
            f.j(iGlGetUniformLocation2, "uAlphaScale");
        }

        public void b() {
            GLES20.glDeleteProgram(this.f5428a);
        }

        public void d(float f10) {
            GLES20.glUniform1f(this.f5430c, f10);
            f.g("glUniform1f");
        }

        public void e(@o0 float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f5429b, 1, false, fArr, 0);
            f.g("glUniformMatrix4fv");
        }

        public void f() {
            GLES20.glUseProgram(this.f5428a);
            f.g("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f5431d);
            f.g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f5431d, 2, 5126, false, 0, (Buffer) f.f5423r);
            f.g("glVertexAttribPointer");
            e(f.l());
            d(1.0f);
        }
    }

    /* JADX INFO: compiled from: GLUtils.java */
    public static class g extends AbstractC0021f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5434g;

        public g(@o0 m0 m0Var, @o0 e eVar) {
            this(m0Var, g(m0Var, eVar));
        }

        private void c() {
            c();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f5428a, "sTexture");
            this.f5432e = iGlGetUniformLocation;
            f.j(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f5428a, "aTextureCoord");
            this.f5434g = iGlGetAttribLocation;
            f.j(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f5428a, "uTexMatrix");
            this.f5433f = iGlGetUniformLocation2;
            f.j(iGlGetUniformLocation2, "uTexMatrix");
        }

        private static c0 g(@o0 m0 m0Var, @q0 e eVar) {
            if (!m0Var.d()) {
                return f.f5419n;
            }
            t.b(eVar != e.UNKNOWN, "No default sampler shader available for" + eVar);
            return eVar == e.YUV ? f.f5421p : f.f5420o;
        }

        @Override // androidx.camera.core.processing.util.f.AbstractC0021f
        public void f() {
            super.f();
            GLES20.glUniform1i(this.f5432e, 0);
            GLES20.glEnableVertexAttribArray(this.f5434g);
            f.g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f5434g, 2, 5126, false, 0, (Buffer) f.f5425t);
            f.g("glVertexAttribPointer");
        }

        public void h(@o0 float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f5433f, 1, false, fArr, 0);
            f.g("glUniformMatrix4fv");
        }

        public g(@o0 m0 m0Var, @o0 c0 c0Var) {
            super(m0Var.d() ? f.f5416k : f.f5415j, f.v(c0Var));
            this.f5432e = -1;
            this.f5433f = -1;
            this.f5434g = -1;
            c();
        }
    }

    static {
        Locale locale = Locale.US;
        f5415j = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f5416k = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f5419n = new a();
        f5420o = new b();
        f5421p = new c();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f5422q = fArr;
        f5423r = m(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f5424s = fArr2;
        f5425t = m(fArr2);
        f5427v = new androidx.camera.core.processing.util.c(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    private f() {
    }

    public static void e(@o0 String str) {
        try {
            f(str);
        } catch (IllegalStateException e10) {
            j2.d("GLUtils", e10.toString(), e10);
        }
    }

    public static void f(@o0 String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            throw new IllegalStateException(androidx.camera.core.processing.util.d.a(iEglGetError, androidx.camera.core.processing.util.e.a(str, ": EGL error: 0x")));
        }
    }

    public static void g(@o0 String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            throw new IllegalStateException(androidx.camera.core.processing.util.d.a(iGlGetError, androidx.camera.core.processing.util.e.a(str, ": GL error 0x")));
        }
    }

    public static void h(@q0 Thread thread) {
        t.o(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    public static void i(@o0 AtomicBoolean atomicBoolean, boolean z10) {
        t.o(z10 == atomicBoolean.get(), z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    public static void j(int i10, @o0 String str) {
        if (i10 < 0) {
            throw new IllegalStateException(android.support.v4.media.d.a("Unable to locate '", str, "' in program"));
        }
    }

    @o0
    public static int[] k(@o0 String str, @o0 m0 m0Var) {
        int[] iArr = f5413h;
        if (m0Var.b() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f5414i;
            }
            j2.q("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    @o0
    public static float[] l() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    @o0
    public static FloatBuffer m(@o0 float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    @o0
    public static EGLSurface n(@o0 EGLDisplay eGLDisplay, @o0 EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        f("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    @o0
    public static Map<e, AbstractC0021f> o(@o0 m0 m0Var, @o0 Map<e, c0> map) {
        Object gVar;
        e eVar;
        HashMap map2 = new HashMap();
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            e eVar2 = eVarArrValues[i10];
            c0 c0Var = map.get(eVar2);
            if (c0Var != null) {
                gVar = new g(m0Var, c0Var);
            } else if (eVar2 == e.YUV || eVar2 == (eVar = e.DEFAULT)) {
                gVar = new g(m0Var, eVar2);
            } else {
                t.o(eVar2 == e.UNKNOWN, "Unhandled input format: " + eVar2);
                if (m0Var.d()) {
                    gVar = new d();
                } else {
                    c0 c0Var2 = map.get(eVar);
                    gVar = c0Var2 != null ? new g(m0Var, c0Var2) : new g(m0Var, eVar);
                }
            }
            Objects.toString(eVar2);
            gVar.toString();
            map2.put(eVar2, gVar);
        }
        return map2;
    }

    public static int p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        g("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        g("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, androidx.work.g.f65004d, z.Q3);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        g("glTexParameter");
        return i10;
    }

    @o0
    public static EGLSurface q(@o0 EGLDisplay eGLDisplay, @o0 EGLConfig eGLConfig, @o0 Surface surface, @o0 int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        f("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static void r(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        g("glDeleteFramebuffers");
    }

    public static void s(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        g("glDeleteTextures");
    }

    public static int t() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        g("glGenFramebuffers");
        return iArr[0];
    }

    public static int u() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        g("glGenTextures");
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(@o0 c0 c0Var) {
        try {
            String strA = c0Var.a("sTexture", "vTextureCoord");
            if (strA != null && strA.contains("vTextureCoord") && strA.contains("sTexture")) {
                return strA;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th);
        }
    }

    @o0
    public static String w() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return "0.0";
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        return androidx.camera.core.impl.utils.i.a(strGroup, ".", strGroup2);
    }

    @o0
    public static Size x(@o0 EGLDisplay eGLDisplay, @o0 EGLSurface eGLSurface) {
        return new Size(z(eGLDisplay, eGLSurface, 12375), z(eGLDisplay, eGLSurface, 12374));
    }

    public static int y(int i10, @o0 String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        g("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        j2.q("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(iGlCreateShader);
        StringBuilder sbA = o3.a("Could not compile shader type ", i10, ":");
        sbA.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        throw new IllegalStateException(sbA.toString());
    }

    public static int z(@o0 EGLDisplay eGLDisplay, @o0 EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }
}