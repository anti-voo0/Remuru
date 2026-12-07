package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.b1;
import androidx.media3.common.util.c0;
import androidx.media3.exoplayer.video.u;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SceneRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
final class i implements u, a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f54944n = "SceneRenderer";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f54954j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private byte[] f54957m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f54945a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f54946b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f54947c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f54948d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b1<Long> f54949e = new b1<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b1<e> f54950f = new b1<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f54951g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f54952h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f54955k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54956l = -1;

    private void g(@q0 byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f54957m;
        int i11 = this.f54956l;
        this.f54957m = bArr;
        if (i10 == -1) {
            i10 = this.f54955k;
        }
        this.f54956l = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f54957m)) {
            return;
        }
        byte[] bArr3 = this.f54957m;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f54956l) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f54956l);
        }
        this.f54950f.a(j10, eVarA);
    }

    @Override // androidx.media3.exoplayer.video.spherical.a
    public void a(long j10, float[] fArr) {
        this.f54948d.e(j10, fArr);
    }

    @Override // androidx.media3.exoplayer.video.spherical.a
    public void c() {
        this.f54949e.c();
        this.f54948d.d();
        this.f54946b.set(true);
    }

    public void d(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            GlUtil.f();
        } catch (GlUtil.GlException e10) {
            c0.e("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f54945a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f54954j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                GlUtil.f();
            } catch (GlUtil.GlException e11) {
                c0.e("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f54946b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f54951g, 0);
            }
            long timestamp = this.f54954j.getTimestamp();
            Long l10 = (Long) this.f54949e.g(timestamp);
            if (l10 != null) {
                this.f54948d.c(this.f54951g, l10.longValue());
            }
            e eVar = (e) this.f54950f.j(timestamp);
            if (eVar != null) {
                this.f54947c.d(eVar);
            }
        }
        Matrix.multiplyMM(this.f54952h, 0, fArr, 0, this.f54951g, 0);
        this.f54947c.a(this.f54953i, this.f54952h, z10);
    }

    public SurfaceTexture e() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.f();
            this.f54947c.b();
            GlUtil.f();
            this.f54953i = GlUtil.o();
        } catch (GlUtil.GlException e10) {
            c0.e("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f54953i);
        this.f54954j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f54943a.f54945a.set(true);
            }
        });
        return this.f54954j;
    }

    public void f(int i10) {
        this.f54955k = i10;
    }

    public void h() {
        this.f54947c.e();
    }

    @Override // androidx.media3.exoplayer.video.u
    public void j(long j10, long j11, m0 m0Var, @q0 MediaFormat mediaFormat) {
        this.f54949e.a(j11, Long.valueOf(j10));
        g(m0Var.D, m0Var.E, j11);
    }
}