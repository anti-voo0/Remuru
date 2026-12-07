package androidx.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.h1;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f54612b = "VideoDecoderGLSV";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f54613a;

    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f54621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f54622b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f54623c = new int[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f54624d = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f54625e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicReference<androidx.media3.decoder.i> f54626f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final FloatBuffer[] f54627g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.media3.common.util.v f54628h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f54629i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private androidx.media3.decoder.i f54630j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f54619p = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f54617n = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final float[] f54614k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f54615l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final float[] f54616m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String[] f54618o = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final FloatBuffer f54620q = GlUtil.k(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        public a(GLSurfaceView gLSurfaceView) {
            this.f54621a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f54624d;
                this.f54625e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        @xc.m({"program"})
        private void b() {
            try {
                GLES20.glGenTextures(3, this.f54622b, 0);
                for (int i10 = 0; i10 < 3; i10++) {
                    GLES20.glUniform1i(this.f54628h.l(f54618o[i10]), i10);
                    GLES20.glActiveTexture(33984 + i10);
                    GlUtil.c(3553, this.f54622b[i10], 9729);
                }
                GlUtil.f();
            } catch (GlUtil.GlException e10) {
                androidx.media3.common.util.c0.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
            }
        }

        public void a(androidx.media3.decoder.i iVar) {
            androidx.media3.decoder.i andSet = this.f54626f.getAndSet(iVar);
            if (andSet != null) {
                andSet.p();
            }
            this.f54621a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            androidx.media3.decoder.i andSet = this.f54626f.getAndSet(null);
            if (andSet == null && this.f54630j == null) {
                return;
            }
            if (andSet != null) {
                androidx.media3.decoder.i iVar = this.f54630j;
                if (iVar != null) {
                    iVar.p();
                }
                this.f54630j = andSet;
            }
            androidx.media3.decoder.i iVar2 = this.f54630j;
            iVar2.getClass();
            float[] fArr = f54615l;
            int i10 = iVar2.f50265m;
            if (i10 == 1) {
                fArr = f54614k;
            } else if (i10 == 3) {
                fArr = f54616m;
            }
            GLES20.glUniformMatrix3fv(this.f54629i, 1, false, fArr, 0);
            int[] iArr = iVar2.f50264l;
            iArr.getClass();
            ByteBuffer[] byteBufferArr = iVar2.f50263k;
            byteBufferArr.getClass();
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iVar2.f50261i;
                if (i11 != 0) {
                    i12 = (i12 + 1) / 2;
                }
                int i13 = i12;
                GLES20.glActiveTexture(33984 + i11);
                GLES20.glBindTexture(3553, this.f54622b[i11]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i11], i13, 0, 6409, 5121, byteBufferArr[i11]);
            }
            int i14 = iVar2.f50260h;
            int i15 = (i14 + 1) / 2;
            int[] iArr2 = {i14, i15, i15};
            for (int i16 = 0; i16 < 3; i16++) {
                if (this.f54624d[i16] != iArr2[i16] || this.f54625e[i16] != iArr[i16]) {
                    com.google.common.base.j0.g0(iArr[i16] != 0);
                    float f10 = iArr2[i16] / iArr[i16];
                    this.f54627g[i16] = GlUtil.k(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f10, 0.0f, f10, 1.0f});
                    GLES20.glVertexAttribPointer(this.f54623c[i16], 2, 5126, false, 0, (Buffer) this.f54627g[i16]);
                    this.f54624d[i16] = iArr2[i16];
                    this.f54625e[i16] = iArr[i16];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.f();
            } catch (GlUtil.GlException e10) {
                androidx.media3.common.util.c0.e("VideoDecoderGLSV", "Failed to draw a frame", e10);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                androidx.media3.common.util.v vVar = new androidx.media3.common.util.v("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f54628h = vVar;
                GLES20.glVertexAttribPointer(vVar.g("in_pos"), 2, 5126, false, 0, (Buffer) f54620q);
                this.f54623c[0] = this.f54628h.g("in_tc_y");
                this.f54623c[1] = this.f54628h.g("in_tc_u");
                this.f54623c[2] = this.f54628h.g("in_tc_v");
                this.f54629i = this.f54628h.l("mColorConversion");
                GlUtil.f();
                b();
                GlUtil.f();
            } catch (GlUtil.GlException e10) {
                androidx.media3.common.util.c0.e("VideoDecoderGLSV", "Failed to set up the textures and program", e10);
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Override // androidx.media3.exoplayer.video.t
    public void a(androidx.media3.decoder.i iVar) {
        this.f54613a.a(iVar);
    }

    @Deprecated
    public t b() {
        return this;
    }

    public VideoDecoderGLSurfaceView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f54613a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }
}