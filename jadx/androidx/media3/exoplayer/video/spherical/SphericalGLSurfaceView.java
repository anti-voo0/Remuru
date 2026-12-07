package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.l1;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.video.spherical.d;
import androidx.media3.exoplayer.video.spherical.l;
import androidx.media3.exoplayer.video.u;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f54853m = 90;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f54854n = 0.1f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f54855o = 100.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f54856p = 25.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final float f54857q = 3.1415927f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f54858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f54859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final Sensor f54860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f54861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f54862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f54863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f54864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private SurfaceTexture f54865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private Surface f54866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f54867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f54869l;

    @m1
    final class a implements GLSurfaceView.Renderer, l.a, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f54870a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f54873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f54874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f54875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f54876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f54877h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f54871b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f54872c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float[] f54878i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f54879j = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f54873d = fArr;
            float[] fArr2 = new float[16];
            this.f54874e = fArr2;
            float[] fArr3 = new float[16];
            this.f54875f = fArr3;
            this.f54870a = iVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f54877h = SphericalGLSurfaceView.f54857q;
        }

        private float c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        @androidx.annotation.d
        private void d() {
            Matrix.setRotateM(this.f54874e, 0, -this.f54876g, (float) Math.cos(this.f54877h), (float) Math.sin(this.f54877h), 0.0f);
        }

        @Override // androidx.media3.exoplayer.video.spherical.d.a
        @androidx.annotation.g
        public synchronized void a(float[] fArr, float f10) {
            float[] fArr2 = this.f54873d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f54877h = -f10;
            d();
        }

        @Override // androidx.media3.exoplayer.video.spherical.l.a
        @l1
        public synchronized void b(PointF pointF) {
            this.f54876g = pointF.y;
            d();
            Matrix.setRotateM(this.f54875f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f54879j, 0, this.f54873d, 0, this.f54875f, 0);
                Matrix.multiplyMM(this.f54878i, 0, this.f54874e, 0, this.f54879j, 0);
            }
            Matrix.multiplyMM(this.f54872c, 0, this.f54871b, 0, this.f54878i, 0);
            this.f54870a.d(this.f54872c, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.l.a
        @l1
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f54871b, 0, c(f10), f10, 0.1f, SphericalGLSurfaceView.f54855o);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.h(this.f54870a.e());
        }
    }

    public interface b {
        void H(Surface surface);

        void I(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(SphericalGLSurfaceView sphericalGLSurfaceView) {
        Surface surface = sphericalGLSurfaceView.f54866i;
        if (surface != null) {
            Iterator<b> it = sphericalGLSurfaceView.f54858a.iterator();
            while (it.hasNext()) {
                it.next().H(surface);
            }
        }
        i(sphericalGLSurfaceView.f54865h, surface);
        sphericalGLSurfaceView.f54865h = null;
        sphericalGLSurfaceView.f54866i = null;
    }

    public static /* synthetic */ void b(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.f54865h;
        Surface surface = sphericalGLSurfaceView.f54866i;
        Surface surface2 = new Surface(surfaceTexture);
        sphericalGLSurfaceView.f54865h = surfaceTexture;
        sphericalGLSurfaceView.f54866i = surface2;
        Iterator<b> it = sphericalGLSurfaceView.f54858a.iterator();
        while (it.hasNext()) {
            it.next().I(surface2);
        }
        i(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(final SurfaceTexture surfaceTexture) {
        this.f54862e.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.k
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.b(this.f54959a, surfaceTexture);
            }
        });
    }

    private static void i(@q0 SurfaceTexture surfaceTexture, @q0 Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void m() {
        boolean z10 = this.f54867j && this.f54868k;
        Sensor sensor = this.f54860c;
        if (sensor == null || z10 == this.f54869l) {
            return;
        }
        if (z10) {
            this.f54859b.registerListener(this.f54861d, sensor, 0);
        } else {
            this.f54859b.unregisterListener(this.f54861d);
        }
        this.f54869l = z10;
    }

    public void d(b bVar) {
        this.f54858a.add(bVar);
    }

    public androidx.media3.exoplayer.video.spherical.a e() {
        return this.f54864g;
    }

    public u f() {
        return this.f54864g;
    }

    @q0
    public Surface g() {
        return this.f54866i;
    }

    public void j(b bVar) {
        this.f54858a.remove(bVar);
    }

    public void k(int i10) {
        this.f54864g.f(i10);
    }

    public void l(boolean z10) {
        this.f54867j = z10;
        m();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f54862e.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.j
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.a(this.f54958a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f54868k = false;
        m();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f54868k = true;
        m();
    }

    public SphericalGLSurfaceView(Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f54858a = new CopyOnWriteArrayList<>();
        this.f54862e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f54859b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f54860c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f54864g = iVar;
        a aVar = new a(iVar);
        l lVar = new l(context, aVar, f54856p);
        this.f54863f = lVar;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f54861d = new d(windowManager.getDefaultDisplay(), lVar, aVar);
        this.f54867j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(lVar);
    }
}