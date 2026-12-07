package androidx.media3.exoplayer.video.spherical;

import android.opengl.GLES20;
import androidx.annotation.q0;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.v;
import androidx.media3.exoplayer.video.spherical.e;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: ProjectionRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f54922j = "ProjectionRenderer";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f54923k = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f54924l = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f54925m = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f54926n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f54927o = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float[] f54928p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float[] f54929q = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private a f54931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private a f54932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f54933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54938i;

    /* JADX INFO: compiled from: ProjectionRenderer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f54940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f54941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f54942d;

        public a(e.c cVar) {
            this.f54939a = cVar.a();
            this.f54940b = GlUtil.k(cVar.f54911c);
            this.f54941c = GlUtil.k(cVar.f54912d);
            int i10 = cVar.f54910b;
            if (i10 == 1) {
                this.f54942d = 5;
            } else if (i10 != 2) {
                this.f54942d = 4;
            } else {
                this.f54942d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.b bVar = eVar.f54903a;
        e.b bVar2 = eVar.f54904b;
        return bVar.b() == 1 && bVar.a(0).f54909a == 0 && bVar2.b() == 1 && bVar2.a(0).f54909a == 0;
    }

    public void a(int i10, float[] fArr, boolean z10) {
        a aVar = z10 ? this.f54932c : this.f54931b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f54930a;
        GLES20.glUniformMatrix3fv(this.f54935f, 1, false, i11 == 1 ? z10 ? f54927o : f54926n : i11 == 2 ? z10 ? f54929q : f54928p : f54925m, 0);
        GLES20.glUniformMatrix4fv(this.f54934e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f54938i, 0);
        try {
            GlUtil.f();
        } catch (GlUtil.GlException e10) {
            c0.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f54936g, 3, 5126, false, 12, (Buffer) aVar.f54940b);
        try {
            GlUtil.f();
        } catch (GlUtil.GlException e11) {
            c0.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f54937h, 2, 5126, false, 8, (Buffer) aVar.f54941c);
        try {
            GlUtil.f();
        } catch (GlUtil.GlException e12) {
            c0.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f54942d, 0, aVar.f54939a);
        try {
            GlUtil.f();
        } catch (GlUtil.GlException e13) {
            c0.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void b() {
        try {
            v vVar = new v("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f54933d = vVar;
            this.f54934e = vVar.l("uMvpMatrix");
            this.f54935f = this.f54933d.l("uTexMatrix");
            this.f54936g = this.f54933d.g("aPosition");
            this.f54937h = this.f54933d.g("aTexCoords");
            this.f54938i = this.f54933d.l("uTexture");
        } catch (GlUtil.GlException e10) {
            c0.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f54930a = eVar.f54905c;
            a aVar = new a(eVar.f54903a.a(0));
            this.f54931b = aVar;
            if (!eVar.f54906d) {
                aVar = new a(eVar.f54904b.a(0));
            }
            this.f54932c = aVar;
        }
    }

    public void e() {
        v vVar = this.f54933d;
        if (vVar != null) {
            try {
                vVar.f();
            } catch (GlUtil.GlException e10) {
                c0.e("ProjectionRenderer", "Failed to delete the shader program", e10);
            }
        }
    }
}