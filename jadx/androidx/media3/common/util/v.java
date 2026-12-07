package androidx.media3.common.util;

import android.content.Context;
import android.opengl.GLES20;
import android.os.Build;
import androidx.media3.common.util.GlUtil;
import java.io.IOException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlProgram.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f49045g = 35815;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f49046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f49047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f49048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, a> f49049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, b> f49050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f49051f;

    /* JADX INFO: compiled from: GlProgram.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f49053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private Buffer f49054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f49055d;

        private a(String str, int i10) {
            this.f49052a = str;
            this.f49053b = i10;
        }

        public static a b(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, v.j(bArr));
            return new a(str, GLES20.glGetAttribLocation(i10, str));
        }

        public void a() throws GlUtil.GlException {
            Buffer buffer = this.f49054c;
            com.google.common.base.j0.F(buffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.f49053b, this.f49055d, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.f49053b);
            GlUtil.f();
        }

        public void c(float[] fArr, int i10) {
            this.f49054c = GlUtil.k(fArr);
            this.f49055d = i10;
        }
    }

    /* JADX INFO: compiled from: GlProgram.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f49057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f49058c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f49061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f49062g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f49059d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f49060e = new int[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f49063h = androidx.media3.common.z.Q3;

        private b(String str, int i10, int i11) {
            this.f49056a = str;
            this.f49057b = i10;
            this.f49058c = i11;
        }

        public static b b(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, v.j(bArr));
            return new b(str, GLES20.glGetUniformLocation(i10, str), iArr2[0]);
        }

        public void a(boolean z10) throws GlUtil.GlException {
            int i10 = this.f49058c;
            if (i10 == 5124) {
                GLES20.glUniform1iv(this.f49057b, 1, this.f49060e, 0);
                GlUtil.f();
                return;
            }
            if (i10 == 5126) {
                GLES20.glUniform1fv(this.f49057b, 1, this.f49059d, 0);
                GlUtil.f();
                return;
            }
            if (i10 == 35678 || i10 == v.f49045g || i10 == 36198) {
                if (this.f49061f == 0) {
                    throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                }
                GLES20.glActiveTexture(this.f49062g + 33984);
                GlUtil.f();
                int i11 = this.f49058c;
                GlUtil.c(i11 == 35678 ? 3553 : 36197, this.f49061f, (i11 == 35678 || !z10) ? androidx.media3.common.z.Q3 : 9728);
                if (this.f49058c == 35678) {
                    if (this.f49063h == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        GlUtil.f();
                    }
                    GLES20.glTexParameteri(3553, 10241, this.f49063h);
                    GlUtil.f();
                }
                GLES20.glUniform1i(this.f49057b, this.f49062g);
                GlUtil.f();
                return;
            }
            switch (i10) {
                case 35664:
                    GLES20.glUniform2fv(this.f49057b, 1, this.f49059d, 0);
                    GlUtil.f();
                    return;
                case 35665:
                    GLES20.glUniform3fv(this.f49057b, 1, this.f49059d, 0);
                    GlUtil.f();
                    return;
                case 35666:
                    GLES20.glUniform4fv(this.f49057b, 1, this.f49059d, 0);
                    GlUtil.f();
                    return;
                case 35667:
                    GLES20.glUniform2iv(this.f49057b, 1, this.f49060e, 0);
                    GlUtil.f();
                    return;
                case 35668:
                    GLES20.glUniform3iv(this.f49057b, 1, this.f49060e, 0);
                    GlUtil.f();
                    return;
                case 35669:
                    GLES20.glUniform4iv(this.f49057b, 1, this.f49060e, 0);
                    GlUtil.f();
                    return;
                default:
                    switch (i10) {
                        case 35675:
                            GLES20.glUniformMatrix3fv(this.f49057b, 1, false, this.f49059d, 0);
                            GlUtil.f();
                            return;
                        case 35676:
                            GLES20.glUniformMatrix4fv(this.f49057b, 1, false, this.f49059d, 0);
                            GlUtil.f();
                            return;
                        default:
                            throw new IllegalStateException("Unexpected uniform type: " + this.f49058c);
                    }
            }
        }

        public void c(float f10) {
            this.f49059d[0] = f10;
        }

        public void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f49059d, 0, fArr.length);
        }

        public void e(int i10) {
            this.f49060e[0] = i10;
        }

        public void f(int[] iArr) {
            System.arraycopy(iArr, 0, this.f49060e, 0, iArr.length);
        }

        public void g(int i10, int i11) {
            this.f49061f = i10;
            this.f49062g = i11;
        }

        public void h(int i10) {
            this.f49063h = i10;
        }
    }

    public v(Context context, int i10, int i11) throws IOException, GlUtil.GlException {
        this(r1.D1(context, i10), r1.D1(context, i11));
    }

    static int b(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    static int c(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    private static void d(int i10, int i11, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.g(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.f();
    }

    private static int h(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int i(String str) {
        return GLES20.glGetAttribLocation(this.f49046a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    private static int k(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public void e() throws GlUtil.GlException {
        for (a aVar : this.f49047b) {
            aVar.a();
        }
        for (b bVar : this.f49048c) {
            bVar.a(this.f49051f);
        }
    }

    public void f() throws GlUtil.GlException {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.f49046a);
        GlUtil.f();
    }

    public int g(String str) throws GlUtil.GlException {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f49046a, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GlUtil.f();
        return iGlGetAttribLocation;
    }

    public int l(String str) {
        return GLES20.glGetUniformLocation(this.f49046a, str);
    }

    public void m(String str, float[] fArr, int i10) {
        a aVar = this.f49049d.get(str);
        aVar.getClass();
        aVar.c(fArr, i10);
    }

    public void n(boolean z10) {
        this.f49051f = z10;
    }

    public void o(String str, float f10) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.c(f10);
    }

    public void p(String str, float[] fArr) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.d(fArr);
    }

    public void q(String str, float[] fArr) {
        b bVar = this.f49050e.get(str);
        if (bVar == null) {
            return;
        }
        bVar.d(fArr);
    }

    public void r(String str, int i10) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.e(i10);
    }

    public void s(String str, int[] iArr) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.f(iArr);
    }

    public void t(String str, int i10, int i11) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.g(i10, i11);
    }

    public void u(String str, int i10, int i11, int i12) {
        b bVar = this.f49050e.get(str);
        bVar.getClass();
        bVar.g(i10, i11);
        bVar.h(i12);
    }

    public void v() throws GlUtil.GlException {
        GLES20.glUseProgram(this.f49046a);
        GlUtil.f();
    }

    public v(Context context, String str, String str2) throws IOException, GlUtil.GlException {
        this(r1.C1(context, str), r1.C1(context, str2));
    }

    public v(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f49046a = iGlCreateProgram;
        GlUtil.f();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.g(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f49049d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f49047b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarB = a.b(this.f49046a, i10);
            this.f49047b[i10] = aVarB;
            this.f49049d.put(aVarB.f49052a, aVarB);
        }
        this.f49050e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f49046a, 35718, iArr3, 0);
        this.f49048c = new b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            b bVarB = b.b(this.f49046a, i11);
            this.f49048c[i11] = bVarB;
            this.f49050e.put(bVarB.f49056a, bVarB);
        }
        GlUtil.f();
    }
}